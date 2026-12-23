package com.papernotes.data.settings

import java.util.Locale

/** User-selectable appearance mode. The stored value is stable across releases. */
enum class ThemeMode(val storageKey: String) {
    System("system"),
    Light("light"),
    Dark("dark"),
    ;

    companion object {
        val Default = System

        fun fromStorage(value: String?): ThemeMode =
            entries.firstOrNull { it.storageKey.equals(value, ignoreCase = true) } ?: Default
    }
}

/** Languages bundled with the app. Names are autonyms so they read the same in every locale. */
enum class AppLanguage(val tag: String, val displayName: String) {
    English("en", "English"),
    Turkish("tr", "Türkçe"),
    Arabic("ar", "العربية"),
    Uyghur("ug", "ئۇيغۇرچە"),
    Japanese("ja", "日本語"),
    Russian("ru", "Русский"),
    French("fr", "Français"),
    Spanish("es", "Español"),
    ;

    val locale: Locale
        get() = Locale.forLanguageTag(tag)

    val isRtl: Boolean
        get() = tag == "ar" || tag == "ug"

    companion object {
        val Default = English

        fun fromTag(tag: String?): AppLanguage =
            entries.firstOrNull { it.tag.equals(tag, ignoreCase = true) } ?: Default
    }
}

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.Default,
    val language: AppLanguage = AppLanguage.Default,
)
