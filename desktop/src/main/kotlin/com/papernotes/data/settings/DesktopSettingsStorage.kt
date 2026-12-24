package com.papernotes.data.settings

import java.io.File
import java.util.Properties

/**
 * Settings live in their own properties file, completely separate from the
 * notebook store, so changing appearance or language can never touch notes.
 */
class DesktopSettingsStorage(private val dataDir: File) : SettingsStorage {

    private val file = File(dataDir, "settings.properties")
    private val props = Properties().apply {
        if (file.isFile) {
            runCatching { file.inputStream().use { load(it) } }
        }
    }

    override fun getString(key: String): String? = props.getProperty(key)

    override fun putString(key: String, value: String) {
        props.setProperty(key, value)
        runCatching {
            dataDir.mkdirs()
            file.outputStream().use { props.store(it, "Paper Notes settings") }
        }
    }
}
