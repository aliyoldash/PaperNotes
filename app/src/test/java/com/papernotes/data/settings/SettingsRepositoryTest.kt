package com.papernotes.data.settings

import java.util.Locale
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SettingsRepositoryTest {

    private class FakeStorage(initial: Map<String, String> = emptyMap()) : SettingsStorage {
        val values = initial.toMutableMap()
        val writes = mutableListOf<Pair<String, String>>()

        override fun getString(key: String): String? = values[key]

        override fun putString(key: String, value: String) {
            values[key] = value
            writes += key to value
        }
    }

    @Test
    fun `defaults are system theme and English language`() {
        val defaults = AppSettings()

        assertEquals(ThemeMode.System, defaults.themeMode)
        assertEquals(AppTheme.Paper, defaults.theme)
        assertEquals(AppFont.Default, defaults.font)
        assertEquals(AppTextScale.Default, defaults.textScale)
        assertEquals(AppLanguage.English, defaults.language)
        assertEquals(ThemeMode.System, ThemeMode.Default)
        assertEquals(AppTheme.Paper, AppTheme.Default)
        assertEquals(AppFont.Default, AppFont.Default)
        assertEquals(AppLanguage.English, AppLanguage.Default)
    }

    @Test
    fun `theme mode parses stored keys and falls back to system for unknown values`() {
        assertEquals(ThemeMode.Light, ThemeMode.fromStorage("light"))
        assertEquals(ThemeMode.Dark, ThemeMode.fromStorage("dark"))
        assertEquals(ThemeMode.System, ThemeMode.fromStorage("system"))
        assertEquals(ThemeMode.Dark, ThemeMode.fromStorage("DARK"))
        assertEquals(ThemeMode.System, ThemeMode.fromStorage(null))
        assertEquals(ThemeMode.System, ThemeMode.fromStorage(""))
        assertEquals(ThemeMode.System, ThemeMode.fromStorage("sepia"))
        assertTrue(ThemeMode.entries.map { it.storageKey }.toSet().size == ThemeMode.entries.size)
    }

    @Test
    fun `theme presets and fonts parse stored keys with safe fallbacks`() {
        assertEquals(AppTheme.Gruvbox, AppTheme.fromStorage("gruvbox"))
        assertEquals(AppTheme.Nord, AppTheme.fromStorage("NORD"))
        assertEquals(AppTheme.Dracula, AppTheme.fromStorage("dracula"))
        assertEquals(AppTheme.Solarized, AppTheme.fromStorage("solarized"))
        assertEquals(AppTheme.Everforest, AppTheme.fromStorage("everforest"))
        assertEquals(AppTheme.Everforest, AppTheme.fromStorage("EVERFOREST"))
        assertEquals(AppTheme.Paper, AppTheme.fromStorage("paper"))
        assertEquals(AppTheme.Paper, AppTheme.fromStorage(null))
        assertEquals(AppTheme.Paper, AppTheme.fromStorage("neon"))
        AppTheme.entries.forEach { theme ->
            assertEquals(theme, AppTheme.fromStorage(theme.storageKey))
        }
        assertEquals(AppFont.Inter, AppFont.fromStorage("inter"))
        assertEquals(AppFont.Lora, AppFont.fromStorage("lora"))
        assertEquals(AppFont.Poppins, AppFont.fromStorage("poppins"))
        assertEquals(AppFont.JetBrainsMono, AppFont.fromStorage("jetbrains_mono"))
        assertEquals(AppFont.Default, AppFont.fromStorage("default"))
        assertEquals(AppFont.Default, AppFont.fromStorage(null))
        assertEquals(AppFont.Default, AppFont.fromStorage("comic_sans"))
        AppFont.entries.forEach { font ->
            assertEquals(font, AppFont.fromStorage(font.storageKey))
        }
        assertEquals(AppTextScale.Small, AppTextScale.fromStorage("small"))
        assertEquals(AppTextScale.Large, AppTextScale.fromStorage("large"))
        assertEquals(AppTextScale.ExtraLarge, AppTextScale.fromStorage("extra_large"))
        assertEquals(AppTextScale.Default, AppTextScale.fromStorage("default"))
        assertEquals(AppTextScale.Default, AppTextScale.fromStorage(null))
        assertEquals(AppTextScale.Default, AppTextScale.fromStorage("giant"))
        AppTextScale.entries.forEach { scale ->
            assertEquals(scale, AppTextScale.fromStorage(scale.storageKey))
        }
        assertEquals(6, AppTheme.entries.size)
        assertEquals(AppTheme.entries.size, AppTheme.entries.map { it.storageKey }.toSet().size)
        assertEquals(AppFont.entries.size, AppFont.entries.map { it.storageKey }.toSet().size)
        assertEquals(AppTextScale.entries.size, AppTextScale.entries.map { it.storageKey }.toSet().size)
        assertTrue(AppTextScale.Small.scale < AppTextScale.Default.scale)
        assertTrue(AppTextScale.Large.scale > AppTextScale.Default.scale)
        assertTrue(AppTextScale.ExtraLarge.scale > AppTextScale.Large.scale)
    }

    @Test
    fun `changing text scale persists only its key and survives reopen`() {
        val storage = FakeStorage()
        val repository = SettingsRepository(storage)

        repository.setTextScale(AppTextScale.Large)

        assertEquals(AppTextScale.Large, repository.settings.value.textScale)
        assertEquals(listOf(SettingsRepository.KEY_TEXT_SCALE to "large"), storage.writes)
        assertFalse(storage.values.containsKey(SettingsRepository.KEY_THEME))
        assertEquals(
            AppSettings(textScale = AppTextScale.Large),
            SettingsRepository(storage).settings.value,
        )

        repository.setTextScale(AppTextScale.Large)
        assertEquals(1, storage.writes.size)
    }

    @Test
    fun `changing theme palette and font persists their own keys`() = runBlocking {
        val storage = FakeStorage()
        val repository = SettingsRepository(storage)

        repository.setTheme(AppTheme.Nord)
        repository.setFont(AppFont.Poppins)

        assertEquals(AppTheme.Nord, repository.settings.first().theme)
        assertEquals(AppFont.Poppins, repository.settings.first().font)
        assertEquals(
            listOf(
                SettingsRepository.KEY_THEME_PALETTE to "nord",
                SettingsRepository.KEY_FONT to "poppins",
            ),
            storage.writes,
        )
        assertFalse(storage.values.containsKey(SettingsRepository.KEY_THEME))
        assertFalse(storage.values.containsKey(SettingsRepository.KEY_LANGUAGE))
    }

    @Test
    fun `theme palette and font survive reopening storage`() {
        val storage = FakeStorage()
        val first = SettingsRepository(storage)

        first.setTheme(AppTheme.Dracula)
        first.setFont(AppFont.JetBrainsMono)

        val reopened = SettingsRepository(storage)
        assertEquals(
            AppSettings(theme = AppTheme.Dracula, font = AppFont.JetBrainsMono),
            reopened.settings.value,
        )
    }

    @Test
    fun `language parses tags and falls back to English for unknown values`() {
        assertEquals(AppLanguage.English, AppLanguage.fromTag("en"))
        assertEquals(AppLanguage.Turkish, AppLanguage.fromTag("tr"))
        assertEquals(AppLanguage.Turkish, AppLanguage.fromTag("TR"))
        assertEquals(AppLanguage.English, AppLanguage.fromTag(null))
        assertEquals(AppLanguage.English, AppLanguage.fromTag(""))
        assertEquals(AppLanguage.English, AppLanguage.fromTag("de"))
        assertEquals(Locale.forLanguageTag("en"), AppLanguage.English.locale)
        assertEquals(Locale.forLanguageTag("tr"), AppLanguage.Turkish.locale)
        AppLanguage.entries.forEach { language ->
            assertEquals(language, AppLanguage.fromTag(language.tag))
            assertEquals(language, AppLanguage.fromTag(language.tag.uppercase(Locale.ROOT)))
            assertEquals("8 languages should have unique tags", AppLanguage.entries.size, AppLanguage.entries.map { it.tag }.toSet().size)
        }
    }

    @Test
    fun `empty storage loads defaults without writing`() {
        val storage = FakeStorage()
        val repository = SettingsRepository(storage)

        assertEquals(AppSettings(), repository.settings.value)
        assertTrue(storage.writes.isEmpty())
    }

    @Test
    fun `persisted values are loaded on creation`() {
        val storage = FakeStorage(
            mapOf(
                SettingsRepository.KEY_THEME to "dark",
                SettingsRepository.KEY_LANGUAGE to "tr",
            ),
        )
        val repository = SettingsRepository(storage)

        assertEquals(AppSettings(themeMode = ThemeMode.Dark, language = AppLanguage.Turkish), repository.settings.value)
    }

    @Test
    fun `corrupt persisted values fall back to defaults instead of throwing`() {
        val storage = FakeStorage(
            mapOf(
                SettingsRepository.KEY_THEME to "neon",
                SettingsRepository.KEY_LANGUAGE to "xx",
            ),
        )
        val repository = SettingsRepository(storage)

        assertEquals(AppSettings(themeMode = ThemeMode.System, language = AppLanguage.English), repository.settings.value)
    }

    @Test
    fun `changing theme updates state and persists only the theme key`() = runBlocking {
        val storage = FakeStorage()
        val repository = SettingsRepository(storage)

        repository.setThemeMode(ThemeMode.Dark)

        assertEquals(ThemeMode.Dark, repository.settings.first().themeMode)
        assertEquals(listOf(SettingsRepository.KEY_THEME to "dark"), storage.writes)
        assertEquals("dark", storage.values[SettingsRepository.KEY_THEME])
        assertFalse(storage.values.containsKey(SettingsRepository.KEY_LANGUAGE))
    }

    @Test
    fun `changing language updates state and persists only the language key`() = runBlocking {
        val storage = FakeStorage()
        val repository = SettingsRepository(storage)

        repository.setLanguage(AppLanguage.Turkish)

        assertEquals(AppLanguage.Turkish, repository.settings.first().language)
        assertEquals(listOf(SettingsRepository.KEY_LANGUAGE to "tr"), storage.writes)
        assertEquals("tr", storage.values[SettingsRepository.KEY_LANGUAGE])
        assertFalse(storage.values.containsKey(SettingsRepository.KEY_THEME))
    }

    @Test
    fun `selecting the current value is a no-op`() {
        val storage = FakeStorage()
        val repository = SettingsRepository(storage)

        repository.setThemeMode(ThemeMode.System)
        repository.setLanguage(AppLanguage.English)

        assertTrue(storage.writes.isEmpty())
        assertEquals(AppSettings(), repository.settings.value)
    }

    @Test
    fun `settings survive creating a new repository over the same storage`() {
        val storage = FakeStorage()
        val first = SettingsRepository(storage)

        first.setThemeMode(ThemeMode.Light)
        first.setLanguage(AppLanguage.Turkish)

        val reopened = SettingsRepository(storage)
        assertEquals(AppSettings(themeMode = ThemeMode.Light, language = AppLanguage.Turkish), reopened.settings.value)
        // Both changes were written independently, so both keys are present.
        assertEquals("light", storage.values[SettingsRepository.KEY_THEME])
        assertEquals("tr", storage.values[SettingsRepository.KEY_LANGUAGE])
    }

    @Test
    fun `changing settings leaves note payload keys untouched`() {
        val notesJson = """{"version":1,"notes":[{"id":"n1"}],"folders":[]}"""
        val backupJson = """{"version":1,"notes":[{"id":"n0"}],"folders":[]}"""
        val storage = FakeStorage(
            mapOf(
                "notes_json" to notesJson,
                "notes_json_backup" to backupJson,
            ),
        )
        val repository = SettingsRepository(storage)

        repository.setThemeMode(ThemeMode.Dark)
        repository.setLanguage(AppLanguage.Turkish)
        repository.setThemeMode(ThemeMode.Light)
        repository.setLanguage(AppLanguage.English)

        assertEquals(notesJson, storage.values["notes_json"])
        assertEquals(backupJson, storage.values["notes_json_backup"])
        assertEquals(
            setOf(
                "notes_json",
                "notes_json_backup",
                SettingsRepository.KEY_THEME,
                SettingsRepository.KEY_LANGUAGE,
            ),
            storage.values.keys,
        )
        assertEquals(notesJson, repository.let { storage.values["notes_json"] })
    }
}
