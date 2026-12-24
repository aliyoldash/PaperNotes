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

    fun setTheme(theme: AppTheme) {
        update(_settings.value.copy(theme = theme))
    }

    fun setFont(font: AppFont) {
        update(_settings.value.copy(font = font))
    }

    fun setTextScale(scale: AppTextScale) {
        update(_settings.value.copy(textScale = scale))
    }

    fun setLanguage(language: AppLanguage) {
        update(_settings.value.copy(language = language))
    }

    private fun read(): AppSettings = AppSettings(
        themeMode = ThemeMode.fromStorage(storage.getString(KEY_THEME)),
        theme = AppTheme.fromStorage(storage.getString(KEY_THEME_PALETTE)),
        font = AppFont.fromStorage(storage.getString(KEY_FONT)),
        textScale = AppTextScale.fromStorage(storage.getString(KEY_TEXT_SCALE)),
        language = AppLanguage.fromTag(storage.getString(KEY_LANGUAGE)),
    )

    private fun update(next: AppSettings) {
        val current = _settings.value
        if (next == current) return
        if (next.themeMode != current.themeMode) {
            storage.putString(KEY_THEME, next.themeMode.storageKey)
        }
        if (next.theme != current.theme) {
            storage.putString(KEY_THEME_PALETTE, next.theme.storageKey)
        }
        if (next.font != current.font) {
            storage.putString(KEY_FONT, next.font.storageKey)
        }
        if (next.textScale != current.textScale) {
            storage.putString(KEY_TEXT_SCALE, next.textScale.storageKey)
        }
        if (next.language != current.language) {
            storage.putString(KEY_LANGUAGE, next.language.tag)
        }
        _settings.value = next
    }

    companion object {
        const val KEY_THEME = "theme_mode"
        const val KEY_THEME_PALETTE = "theme_palette"
        const val KEY_FONT = "font_family"
        const val KEY_TEXT_SCALE = "text_scale"
        const val KEY_LANGUAGE = "language"
    }
}
