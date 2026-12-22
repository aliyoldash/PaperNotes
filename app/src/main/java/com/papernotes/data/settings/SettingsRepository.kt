package com.papernotes.data.settings

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Owns the observable appearance/language settings.
 *
 * Missing, unknown, or corrupted stored values fall back to defaults instead of
 * failing, and only the key that actually changed is written back.
 */
class SettingsRepository(private val storage: SettingsStorage) {

    private val _settings = MutableStateFlow(read())
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()

    fun setThemeMode(mode: ThemeMode) {
        update(_settings.value.copy(themeMode = mode))
    }

    fun setLanguage(language: AppLanguage) {
        update(_settings.value.copy(language = language))
    }

    private fun read(): AppSettings = AppSettings(
        themeMode = ThemeMode.fromStorage(storage.getString(KEY_THEME)),
        language = AppLanguage.fromTag(storage.getString(KEY_LANGUAGE)),
    )

    private fun update(next: AppSettings) {
        val current = _settings.value
        if (next == current) return
        if (next.themeMode != current.themeMode) {
            storage.putString(KEY_THEME, next.themeMode.storageKey)
        }
        if (next.language != current.language) {
            storage.putString(KEY_LANGUAGE, next.language.tag)
        }
        _settings.value = next
    }

    companion object {
        const val KEY_THEME = "theme_mode"
        const val KEY_LANGUAGE = "language"
    }
}
