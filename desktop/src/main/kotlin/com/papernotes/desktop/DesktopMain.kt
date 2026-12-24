package com.papernotes.desktop

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.toComposeImageBitmap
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
import com.papernotes.ui.SettingsViewModel
import com.papernotes.ui.export.LocalNoteSharing
import com.papernotes.ui.export.saveExportedNote
import com.papernotes.ui.isBackNavigation
import com.papernotes.ui.i18n.LocalStrings
import com.papernotes.ui.i18n.stringsFor
import com.papernotes.ui.theme.PaperNotesTheme
import java.awt.Frame
import java.io.File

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

fun main() = application {
    val dataDir = remember { appDataDir() }
    val appIcon = remember { loadAppIcon() }
    val backDispatcher = remember { BackDispatcher() }
    val notesRepository = remember { NotesRepository(NotesStore(dataDir)) }
    val settingsRepository = remember { SettingsRepository(DesktopSettingsStorage(dataDir)) }
    val notesViewModel = remember { NotesViewModel(notesRepository) }
    val settingsViewModel = remember { SettingsViewModel(settingsRepository) }
    val settings by settingsViewModel.settings.collectAsState()

    Window(
        onCloseRequest = ::exitApplication,
        title = "Paper Notes",
        icon = appIcon,
        state = rememberWindowState(width = 1180.dp, height = 800.dp),
        onPreviewKeyEvent = { event ->
            event.isBackNavigation() && backDispatcher.dispatch()
        },
    ) {
        val frame = window as? Frame
        PaperNotesTheme(
            themeMode = settings.themeMode,
            theme = settings.theme,
            font = settings.font,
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
            ) {
                PaperNotesApp(
                    viewModel = notesViewModel,
                    settings = settings,
                    onThemeModeChange = settingsViewModel::setThemeMode,
                    onThemeChange = settingsViewModel::setTheme,
                    onFontChange = settingsViewModel::setFont,
                    onLanguageChange = settingsViewModel::setLanguage,
                )
            }
        }
    }
}
