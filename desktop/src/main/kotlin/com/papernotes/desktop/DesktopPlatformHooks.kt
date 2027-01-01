package com.papernotes.desktop

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import com.papernotes.ui.backup.BackupSupport
import com.papernotes.data.AttachmentKind
import com.papernotes.ui.media.AttachmentSupport
import com.papernotes.ui.media.ImageSupport
import com.papernotes.ui.media.PickedAttachment
import com.papernotes.ui.media.PickedImage
import com.papernotes.ui.reminders.ReminderScheduler
import java.awt.Color
import java.awt.Desktop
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
import java.util.UUID
import javax.imageio.IIOImage
import javax.imageio.ImageIO
import javax.imageio.ImageWriteParam
import javax.sound.sampled.AudioFormat
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.DataLine
import javax.sound.sampled.TargetDataLine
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

/** File-backed attachments on desktop: images, documents and WAV voice notes. */
class DesktopAttachmentSupport(
    private val owner: () -> Frame?,
    private val dir: File,
) : AttachmentSupport {
    init {
        runCatching { dir.mkdirs() }
    }

    private var line: TargetDataLine? = null
    private var recordingThread: Thread? = null
    private val pcm = ByteArrayOutputStream()
    private var recId: String? = null
    private var recFile: File? = null
    private var recStartedAt: Long = 0L

    private fun mimeFor(name: String): String = when (name.substringAfterLast('.', "").lowercase()) {
        "png" -> "image/png"
        "jpg", "jpeg" -> "image/jpeg"
        "webp" -> "image/webp"
        "gif" -> "image/gif"
        "bmp" -> "image/bmp"
        "pdf" -> "application/pdf"
        "txt", "md" -> "text/plain"
        "mp3" -> "audio/mpeg"
        "wav" -> "audio/wav"
        "m4a" -> "audio/mp4"
        "ogg" -> "audio/ogg"
        "zip" -> "application/zip"
        else -> "application/octet-stream"
    }

    override fun pickImage(onResult: (PickedAttachment?) -> Unit) {
        val result = runCatching {
            val dialog = FileDialog(owner(), "Choose image", FileDialog.LOAD).apply {
                setFilenameFilter { _, name ->
                    val lower = name.lowercase()
                    lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg") ||
                        lower.endsWith(".webp") || lower.endsWith(".gif") || lower.endsWith(".bmp")
                }
                isVisible = true
            }
            val fileName = dialog.file ?: return@runCatching null
            val source = File(dialog.directory, fileName)
            val id = UUID.randomUUID().toString()
            val ext = fileName.substringAfterLast('.', "jpg").lowercase()
            val target = File(dir, "$id.$ext")
            source.copyTo(target, overwrite = true)
            PickedAttachment(
                id = target.name,
                kind = AttachmentKind.IMAGE,
                fileName = fileName,
                mime = mimeFor(fileName),
                sizeBytes = target.length(),
            )
        }.getOrNull()
        onResult(result)
    }

    override fun pickFile(onResult: (PickedAttachment?) -> Unit) {
        val result = runCatching {
            val dialog = FileDialog(owner(), "Choose file", FileDialog.LOAD).apply {
                isVisible = true
            }
            val fileName = dialog.file ?: return@runCatching null
            val source = File(dialog.directory, fileName)
            if (!source.isFile) return@runCatching null
            val id = UUID.randomUUID().toString()
            val target = File(dir, id)
            source.copyTo(target, overwrite = true)
            val mime = mimeFor(fileName)
            PickedAttachment(
                id = id,
                kind = if (mime.startsWith("image/")) AttachmentKind.IMAGE else AttachmentKind.FILE,
                fileName = fileName,
                mime = mime,
                sizeBytes = target.length(),
            )
        }.getOrNull()
        onResult(result)
    }

    override fun startRecording(onStarted: (Boolean) -> Unit) {
        if (line != null) {
            onStarted(false)
            return
        }
        val started = runCatching {
            val format = AudioFormat(16000f, 16, 1, true, false)
            val info = DataLine.Info(TargetDataLine::class.java, format)
            val target = AudioSystem.getLine(info) as TargetDataLine
            target.open(format)
            target.start()
            val id = UUID.randomUUID().toString()
            pcm.reset()
            line = target
            recId = id
            recFile = File(dir, "$id.wav")
            recStartedAt = System.currentTimeMillis()
            recordingThread = Thread {
                val chunk = ByteArray(4096)
                runCatching {
                    while (target.isOpen) {
                        val read = target.read(chunk, 0, chunk.size)
                        if (read <= 0) break
                        synchronized(pcm) { pcm.write(chunk, 0, read) }
                    }
                }
            }.apply {
                isDaemon = true
                name = "zirek-recorder"
                start()
            }
            true
        }.getOrElse { false }
        if (!started) {
            runCatching { line?.close() }
            line = null
        }
        onStarted(started)
    }

    override fun stopRecording(onResult: (PickedAttachment?) -> Unit) {
        val target = line
        if (target == null) {
            onResult(null)
            return
        }
        runCatching { target.stop() }
        runCatching { target.close() }
        line = null
        runCatching { recordingThread?.join(800) }
        recordingThread = null
        val id = recId
        val file = recFile
        val duration = System.currentTimeMillis() - recStartedAt
        val data = synchronized(pcm) { pcm.toByteArray() }
        recId = null
        recFile = null
        if (id != null && file != null && data.isNotEmpty()) {
            val wav = pcmToWav(data)
            file.writeBytes(wav)
            onResult(
                PickedAttachment(
                    id = file.name,
                    kind = AttachmentKind.AUDIO,
                    fileName = "voice-note.wav",
                    mime = "audio/wav",
                    sizeBytes = file.length(),
                    durationMs = duration,
                ),
            )
        } else {
            file?.delete()
            onResult(null)
        }
    }

    private fun pcmToWav(data: ByteArray, sampleRate: Int = 16000, channels: Int = 1, bits: Int = 16): ByteArray {
        val out = ByteArrayOutputStream()
        fun le16(value: Int) {
            out.write(value and 0xff)
            out.write((value shr 8) and 0xff)
        }
        fun le32(value: Int) {
            out.write(value and 0xff)
            out.write((value shr 8) and 0xff)
            out.write((value shr 16) and 0xff)
            out.write((value shr 24) and 0xff)
        }
        out.write("RIFF".toByteArray(Charsets.US_ASCII))
        le32(36 + data.size)
        out.write("WAVE".toByteArray(Charsets.US_ASCII))
        out.write("fmt ".toByteArray(Charsets.US_ASCII))
        le32(16)
        le16(1)
        le16(channels)
        le32(sampleRate)
        le32(sampleRate * channels * bits / 8)
        le16(channels * bits / 8)
        le16(bits)
        out.write("data".toByteArray(Charsets.US_ASCII))
        le32(data.size)
        out.write(data)
        return out.toByteArray()
    }

    override fun openAttachment(id: String, mime: String): Boolean = runCatching {
        val file = File(dir, id)
        if (!file.isFile) return@runCatching false
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {
            Desktop.getDesktop().open(file)
            true
        } else {
            false
        }
    }.getOrDefault(false)

    override fun loadImage(id: String): ImageBitmap? = runCatching {
        val file = File(dir, id)
        if (!file.isFile) return@runCatching null
        org.jetbrains.skia.Image.makeFromEncoded(file.readBytes()).toComposeImageBitmap()
    }.getOrNull()

    override fun deleteAttachment(id: String) {
        runCatching { File(dir, id).delete() }
    }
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
                    TrayIcon(image, "Zirek").also {
                        it.isImageAutoSize = true
                        tray.add(it)
                        trayIcon = it
                    }
                }
                icon.displayMessage(
                    title.ifBlank { "Zirek" },
                    "Note reminder",
                    TrayIcon.MessageType.INFO,
                )
                true
            }.getOrDefault(false)
            if (!shown) runCatching { Toolkit.getDefaultToolkit().beep() }
        }
    }
}
