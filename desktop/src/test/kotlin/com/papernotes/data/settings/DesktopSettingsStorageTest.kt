package com.papernotes.data.settings

import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class DesktopSettingsStorageTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun `settings survive reopening the properties file`() {
        val dir = temp.newFolder("papernotes")
        val repo = SettingsRepository(DesktopSettingsStorage(dir))
        repo.setThemeMode(ThemeMode.Dark)
        repo.setTheme(AppTheme.Nord)
        repo.setFont(AppFont.Lora)
        repo.setLanguage(AppLanguage.Turkish)

        val reopened = SettingsRepository(DesktopSettingsStorage(dir)).settings.value
        assertEquals(ThemeMode.Dark, reopened.themeMode)
        assertEquals(AppTheme.Nord, reopened.theme)
        assertEquals(AppFont.Lora, reopened.font)
        assertEquals(AppLanguage.Turkish, reopened.language)
    }

    @Test
    fun `corrupt settings file falls back to defaults`() {
        val dir = temp.newFolder("papernotes")
        java.io.File(dir, "settings.properties").writeText("\\uZZZZ broken", Charsets.UTF_8)
        val settings = SettingsRepository(DesktopSettingsStorage(dir)).settings.value
        assertEquals(AppSettings(), settings)
    }
}
