package com.papernotes

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.LayoutDirection
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.papernotes.ui.NotesViewModel
import com.papernotes.ui.PaperNotesApp
import com.papernotes.ui.SettingsViewModel
import com.papernotes.ui.export.LocalNoteSharing
import com.papernotes.ui.export.shareExportedNote
import com.papernotes.ui.i18n.LocalStrings
import com.papernotes.ui.i18n.stringsFor
import com.papernotes.ui.theme.PaperNotesTheme
import com.papernotes.ui.theme.isDark

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val app = application as PaperNotesApplication
            val settingsViewModel: SettingsViewModel = viewModel {
                SettingsViewModel(app.settingsRepository)
            }
            val notesViewModel: NotesViewModel = viewModel {
                NotesViewModel(app.repository)
            }
            val settings by settingsViewModel.settings.collectAsState()
            val darkTheme = settings.themeMode.isDark()

            PaperNotesTheme(
                themeMode = settings.themeMode,
                theme = settings.theme,
                font = settings.font,
            ) {
                CompositionLocalProvider(
                    LocalStrings provides stringsFor(settings.language),
                    LocalLayoutDirection provides if (settings.language.isRtl) {
                        LayoutDirection.Rtl
                    } else {
                        LayoutDirection.Ltr
                    },
                    LocalNoteSharing provides { exported ->
                        shareExportedNote(this@MainActivity, exported)
                    },
                ) {
                    SystemBarAppearance(darkTheme = darkTheme)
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
}

/** Keeps status/navigation bar icons readable when the in-app theme differs from the system. */
@Composable
private fun SystemBarAppearance(darkTheme: Boolean) {
    val view = LocalView.current
    val context = LocalContext.current
    SideEffect {
        val window = context.findActivity()?.window ?: return@SideEffect
        WindowCompat.getInsetsController(window, view).apply {
            isAppearanceLightStatusBars = !darkTheme
            isAppearanceLightNavigationBars = !darkTheme
        }
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
