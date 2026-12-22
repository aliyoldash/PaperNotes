package com.papernotes.data.settings

import android.content.Context

/**
 * Tiny key-value boundary so settings persistence can be exercised by plain JVM
 * tests without pulling in Android framework classes.
 */
interface SettingsStorage {
    fun getString(key: String): String?
    fun putString(key: String, value: String)
}

/**
 * Settings live in their own preferences file, completely separate from the
 * notebook store, so changing appearance or language can never touch notes.
 */
class SharedPreferencesSettingsStorage(context: Context) : SettingsStorage {
    private val prefs = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun getString(key: String): String? = prefs.getString(key, null)

    override fun putString(key: String, value: String) {
        prefs.edit().putString(key, value).commit()
    }

    companion object {
        const val PREFS_NAME = "paper_notes_settings"
    }
}
