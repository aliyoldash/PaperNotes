package com.papernotes.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.papernotes.PaperNotesApplication
import com.papernotes.data.settings.AppFont
import com.papernotes.data.settings.AppLanguage
import com.papernotes.data.settings.AppSettings
import com.papernotes.data.settings.AppTheme
import com.papernotes.data.settings.ThemeMode
import kotlinx.coroutines.flow.StateFlow

/** Exposes the persisted appearance and language settings to Compose. */
class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as PaperNotesApplication).settingsRepository

    val settings: StateFlow<AppSettings> = repository.settings

    fun setThemeMode(mode: ThemeMode) {
        repository.setThemeMode(mode)
    }

    fun setTheme(theme: AppTheme) {
        repository.setTheme(theme)
    }

    fun setFont(font: AppFont) {
        repository.setFont(font)
    }

    fun setLanguage(language: AppLanguage) {
        repository.setLanguage(language)
    }
}
