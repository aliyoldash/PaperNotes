package com.papernotes.desktop

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import com.papernotes.ui.backup.BackupSupport
import com.papernotes.ui.media.ImageSupport
import com.papernotes.ui.media.PickedImage
import com.papernotes.ui.reminders.ReminderScheduler
import java.awt.Color
import java.awt.FileDialog
import java.awt.Frame
import java.awt.RenderingHints
import java.awt.SystemTray
import java.awt.Toolkit
import java.awt.TrayIcon
import java.awt.image.BufferedImage
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.Base64
import javax.imageio.IIOImage
import javax.imageio.ImageIO
import javax.imageio.ImageWriteParam
import kotlin.math.roundToInt
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledFuture
import java.util.concurrent.TimeUnit

/**
 * Resizes large images to 1600 px and re-encodes them as JPEG so inline notes
 * stay small. Formats ImageIO cannot read (for example WebP) are stored as-is
 * and still render through Skia.
 */
internal fun encodeImageForNote(bytes: ByteArray, fallbackMime: String): PickedImage? {
    val compressed = runCatching {
        val source = ImageIO.read(ByteArrayInputStream(bytes)) ?: return@runCatching null
        val maxDimension = maxOf(source.width, source.height)
        val scale = if (maxDimension > 1600) 1600.0 / maxDimension else 1.0
        val width = (source.width * scale).roundToInt().coerceAtLeast(1)
        val height = (source.height * scale).roundToInt().coerceAtLeast(1)
        val target = BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)
        val graphics = target.createGraphics()
        try {
            graphics.color = Color.WHITE
            graphics.fillRect(0, 0, width, height)
            graphics.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR,
            )
            graphics.drawImage(source, 0, 0, width, height, null)
        } finally {
            graphics.dispose()
        }
        val writer = ImageIO.getImageWritersByFormatName("jpg").next()
        val params = writer.defaultWriteParam.apply {
            compressionMode = ImageWriteParam.MODE_EXPLICIT
            compressionQuality = 0.84f
        }
        val output = ByteArrayOutputStream()
        try {
            ImageIO.createImageOutputStream(output).use { stream ->
                writer.output = stream
                writer.write(null, IIOImage(target, null, null), params)
            }
        } finally {
            writer.dispose()
        }
        PickedImage(Base64.getEncoder().encodeToString(output.toByteArray()), "image/jpeg")
    }.getOrNull()
    return compressed
        ?: PickedImage(Base64.getEncoder().encodeToString(bytes), fallbackMime)
}

/** Native file-dialog image picker and Skia decoder for the desktop build. */
class DesktopImageSupport(private val owner: () -> Frame?) : ImageSupport {
    override fun pickImage(onResult: (PickedImage?) -> Unit) {
        val result = runCatching {
            val dialog = FileDialog(owner(), "Choose image", FileDialog.LOAD).apply {
                setFilenameFilter { _, name ->
                    val lower = name.lowercase()
                    lower.endsWith(".png") || lower.endsWith(".jpg") ||
                        lower.endsWith(".jpeg") || lower.endsWith(".webp") ||
                        lower.endsWith(".gif") || lower.endsWith(".bmp")
                }
                isVisible = true
            }
            val fileName = dialog.file ?: return@runCatching null
            val file = File(dialog.directory, fileName)
            val lower = file.name.lowercase()
            val mime = when {
                lower.endsWith(".png") -> "image/png"
                lower.endsWith(".webp") -> "image/webp"
                lower.endsWith(".gif") -> "image/gif"
                lower.endsWith(".bmp") -> "image/bmp"
                else -> "image/jpeg"
            }
            encodeImageForNote(file.readBytes(), mime)
        }.getOrNull()
        onResult(result)
    }

    override fun decodeImage(base64: String): ImageBitmap? = runCatching {
        val bytes = Base64.getDecoder().decode(base64)
        org.jetbrains.skia.Image.makeFromEncoded(bytes).toComposeImageBitmap()
    }.getOrNull()
}

/** Native save/open dialogs for whole-notebook JSON backups. */
class DesktopBackupSupport(private val owner: () -> Frame?) : BackupSupport {
    override fun exportBackup(json: String, suggestedName: String, onError: () -> Unit) {
        val result = runCatching {
            val dialog = FileDialog(owner(), "Export backup", FileDialog.SAVE).apply {
                file = suggestedName
                isVisible = true
            }
            val fileName = dialog.file ?: return@runCatching true
            val directory = dialog.directory ?: return@runCatching true
            File(directory, fileName).writeText(json, Charsets.UTF_8)
            true
        }
        if (result.isFailure) onError()
    }

    override fun importBackup(onLoaded: (String?) -> Unit, onError: () -> Unit) {
        var cancelled = false
        val result = runCatching {
            val dialog = FileDialog(owner(), "Import backup", FileDialog.LOAD).apply {
                setFilenameFilter { _, name ->
                    val lower = name.lowercase()
                    lower.endsWith(".json") || lower.endsWith(".txt")
                }
                isVisible = true
            }
            val fileName = dialog.file
            val directory = dialog.directory
            if (fileName == null || directory == null) {
                cancelled = true
                return@runCatching null
            }
            File(directory, fileName).readText(Charsets.UTF_8)
        }
        result.onSuccess { raw ->
            if (raw != null) onLoaded(raw) else if (cancelled) onLoaded(null)
        }.onFailure { onError() }
    }
}

/** Local reminder scheduling on desktop using a timer and SystemTray notification. */
class DesktopReminderScheduler : ReminderScheduler {
    private val executor = Executors.newSingleThreadScheduledExecutor { runnable ->
        Thread(runnable, "papernotes-reminders").apply { isDaemon = true }
    }
    private val tasks = ConcurrentHashMap<String, ScheduledFuture<*>>()
    private var trayIcon: TrayIcon? = null

    override fun schedule(noteId: String, title: String, at: Long) {
        cancel(noteId)
        val delay = (at - System.currentTimeMillis()).coerceAtLeast(0L)
        val future = executor.schedule(
            { notify(title) },
            delay,
            TimeUnit.MILLISECONDS,
        )
        tasks[noteId] = future
    }

    override fun cancel(noteId: String) {
        tasks.remove(noteId)?.cancel(false)
    }

    private fun notify(title: String) {
        // AWT tray APIs are not thread-safe; marshal them onto the event-dispatch thread.
        javax.swing.SwingUtilities.invokeLater {
            val shown = runCatching {
                val tray = SystemTray.getSystemTray()
                val icon = trayIcon ?: run {
                    val stream = Thread.currentThread().contextClassLoader
                        .getResourceAsStream("papernotes-icon.png")
                        ?: return@runCatching false
                    val image = javax.imageio.ImageIO.read(stream) ?: return@runCatching false
                    TrayIcon(image, "Paper Notes").also {
                        it.isImageAutoSize = true
                        tray.add(it)
                        trayIcon = it
                    }
                }
                icon.displayMessage(
                    title.ifBlank { "Paper Notes" },
                    "Note reminder",
                    TrayIcon.MessageType.INFO,
                )
                true
            }.getOrDefault(false)
            if (!shown) runCatching { Toolkit.getDefaultToolkit().beep() }
        }
    }
}
