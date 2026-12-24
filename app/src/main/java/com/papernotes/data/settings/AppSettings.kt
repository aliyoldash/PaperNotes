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

/** Bundled font choices; [Default] keeps the warm serif-heading/sans-body pairing. */
enum class AppFont(
    val storageKey: String,
    val displayName: String,
) {
    Default("default", "Default"),
    Inter("inter", "Inter"),
    Lora("lora", "Lora"),
    Poppins("poppins", "Poppins"),
    JetBrainsMono("jetbrains_mono", "JetBrains Mono"),
    ;

    companion object {
        val Default = AppFont.Default

        fun fromStorage(value: String?): AppFont =
            entries.firstOrNull { it.storageKey.equals(value, ignoreCase = true) } ?: Default
    }
}

/** Color themes layered on top of the light/dark appearance mode. */
enum class AppTheme(
    val storageKey: String,
    val displayName: String,
) {
    Paper("paper", "Paper"),
    Gruvbox("gruvbox", "Gruvbox"),
    Nord("nord", "Nord"),
    Dracula("dracula", "Dracula"),
    Solarized("solarized", "Solarized"),
    Everforest("everforest", "Everforest"),
    ;

    companion object {
        val Default = Paper

        fun fromStorage(value: String?): AppTheme =
            entries.firstOrNull { it.storageKey.equals(value, ignoreCase = true) } ?: Default
    }
}

/** User-selectable text scale applied to the whole interface. */
enum class AppTextScale(val storageKey: String, val scale: Float) {
    Small("small", 0.88f),
    Default("default", 1.0f),
    Large("large", 1.14f),
    ExtraLarge("extra_large", 1.28f),
    ;

    companion object {
        fun fromStorage(value: String?): AppTextScale =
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
    val theme: AppTheme = AppTheme.Default,
    val font: AppFont = AppFont.Default,
    val textScale: AppTextScale = AppTextScale.Default,
    val language: AppLanguage = AppLanguage.Default,
)
