package com.papernotes.ui

import androidx.lifecycle.ViewModel
import com.papernotes.data.settings.AppFont
import com.papernotes.data.settings.AppLanguage
import com.papernotes.data.settings.AppSettings
import com.papernotes.data.settings.AppTextScale
import com.papernotes.data.settings.AppTheme
import com.papernotes.data.settings.SettingsRepository
import com.papernotes.data.settings.ThemeMode
import kotlinx.coroutines.flow.StateFlow

/** Exposes the persisted appearance and language settings to Compose. */
class SettingsViewModel(private val repository: SettingsRepository) : ViewModel() {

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

    fun setTextScale(scale: AppTextScale) {
        repository.setTextScale(scale)
    }

    fun setLanguage(language: AppLanguage) {
        repository.setLanguage(language)
    }
}
