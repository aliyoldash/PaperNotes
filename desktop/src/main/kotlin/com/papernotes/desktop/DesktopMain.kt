package com.papernotes.desktop

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.papernotes.data.NotesRepository
import com.papernotes.data.NotesStore
import com.papernotes.data.settings.DesktopSettingsStorage
import com.papernotes.data.settings.SettingsRepository
import com.papernotes.ui.BackDispatcher
import com.papernotes.ui.LocalBackDispatcher
import com.papernotes.ui.NotesViewModel
import com.papernotes.ui.PaperNotesApp
import com.papernotes.ui.SearchFocusController
import com.papernotes.ui.SettingsViewModel
import com.papernotes.ui.backup.LocalBackupSupport
import com.papernotes.ui.export.LocalNoteSharing
import com.papernotes.ui.export.saveExportedNote
import com.papernotes.ui.isBackNavigation
import com.papernotes.ui.media.LocalAttachmentSupport
import com.papernotes.ui.media.LocalImageSupport
import com.papernotes.ui.reminders.LocalReminderScheduler
import com.papernotes.ui.i18n.LocalStrings
import com.papernotes.ui.i18n.stringsFor
import com.papernotes.ui.theme.PaperNotesTheme
import java.awt.Frame
import java.io.File
import java.io.RandomAccessFile
import java.nio.channels.FileLock

private fun appDataDir(): File {
    val os = System.getProperty("os.name").lowercase()
    val home = System.getProperty("user.home")
    return when {
        os.contains("win") ->
            File(System.getenv("APPDATA") ?: "$home\\AppData\\Roaming", "PaperNotes")
        os.contains("mac") ->
            File(home, "Library/Application Support/PaperNotes")
        else ->
            // Lowercase folder keeps the notebook clear of the signing-key
            // backup that lives in ~/.local/share/PaperNotes.
            File(System.getenv("XDG_DATA_HOME") ?: "$home/.local/share", "papernotes")
    }
}

private fun loadAppIcon(): BitmapPainter? = runCatching {
    val bytes = Thread.currentThread().contextClassLoader
        .getResourceAsStream("papernotes-icon.png")!!
        .use { it.readBytes() }
    BitmapPainter(org.jetbrains.skia.Image.makeFromEncoded(bytes).toComposeImageBitmap())
}.getOrNull()

/** Holds an exclusive lock for the lifetime of the process; null when another Zirek is running. */
private fun acquireInstanceLock(dataDir: File): FileLock? = runCatching {
    dataDir.mkdirs()
    val raf = RandomAccessFile(File(dataDir, "zirek.lock"), "rw")
    val channel = raf.channel
    val lock = channel.tryLock() ?: run {
        raf.close()
        return@runCatching null
    }
    lock
}.getOrNull()

fun main() {
    val dataDir = appDataDir()
    val instanceLock = acquireInstanceLock(dataDir)
    if (instanceLock == null) {
        println("Zirek is already running.")
        return
    }
    application {
    val appIcon = remember { loadAppIcon() }
    val backDispatcher = remember { BackDispatcher() }
    val notesRepository = remember { NotesRepository(NotesStore(dataDir)) }
    val settingsRepository = remember { SettingsRepository(DesktopSettingsStorage(dataDir)) }
    val notesViewModel = remember { NotesViewModel(notesRepository) }
    val settingsViewModel = remember { SettingsViewModel(settingsRepository) }
    val settings by settingsViewModel.settings.collectAsState()
    val searchFocusController = remember { SearchFocusController() }
    val reminderScheduler = remember { DesktopReminderScheduler() }
    val startNoteId = remember { System.getenv("ZIREK_START_NOTE") }

    Window(
        onCloseRequest = ::exitApplication,
        title = "Zirek",
        icon = appIcon,
        state = rememberWindowState(width = 1180.dp, height = 800.dp),
        onPreviewKeyEvent = { event ->
            when {
                event.isBackNavigation() && backDispatcher.dispatch() -> true
                event.type == KeyEventType.KeyDown && event.isCtrlPressed && event.key == Key.N -> {
                    notesViewModel.addNote()
                    true
                }
                event.type == KeyEventType.KeyDown && event.isCtrlPressed && event.key == Key.F -> {
                    searchFocusController.request()
                    true
                }
                else -> false
            }
        },
    ) {
        val frame = window as? Frame
        val imageSupport = remember(frame) { DesktopImageSupport { frame } }
        val attachmentSupport = remember(frame, dataDir) {
            DesktopAttachmentSupport({ frame }, File(dataDir, "attachments"))
        }
        val backupSupport = remember(frame) { DesktopBackupSupport { frame } }
        PaperNotesTheme(
            themeMode = settings.themeMode,
            theme = settings.theme,
            font = settings.font,
            textScale = settings.textScale,
        ) {
            CompositionLocalProvider(
                LocalBackDispatcher provides backDispatcher,
                LocalStrings provides stringsFor(settings.language),
                LocalLayoutDirection provides if (settings.language.isRtl) {
                    LayoutDirection.Rtl
                } else {
                    LayoutDirection.Ltr
                },
                LocalNoteSharing provides { exported -> saveExportedNote(exported, frame) },
                LocalImageSupport provides imageSupport,
                LocalAttachmentSupport provides attachmentSupport,
                LocalBackupSupport provides backupSupport,
                LocalReminderScheduler provides reminderScheduler,
            ) {
                LaunchedEffect(startNoteId) {
                    if (!startNoteId.isNullOrBlank()) notesViewModel.selectNote(startNoteId)
                }
                PaperNotesApp(
                    viewModel = notesViewModel,
                    settings = settings,
                    onThemeModeChange = settingsViewModel::setThemeMode,
                    onThemeChange = settingsViewModel::setTheme,
                    onFontChange = settingsViewModel::setFont,
                    onLanguageChange = settingsViewModel::setLanguage,
                    onTextScaleChange = settingsViewModel::setTextScale,
                    searchFocusController = searchFocusController,
                    autoOpenBlankNote = System.getenv("ZIREK_START_BLANK") != "0" && startNoteId.isNullOrBlank(),
                )
            }
        }
    }
}
}
