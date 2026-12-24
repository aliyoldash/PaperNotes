package com.papernotes.data.settings

/**
 * Tiny key-value boundary so settings persistence can be exercised by plain JVM
 * tests without pulling in Android framework classes.
 */
interface SettingsStorage {
    fun getString(key: String): String?
    fun putString(key: String, value: String)
}
