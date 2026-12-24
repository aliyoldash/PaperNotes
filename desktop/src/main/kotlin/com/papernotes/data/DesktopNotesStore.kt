package com.papernotes.data

import java.io.File

/**
 * File-backed notebook store for desktop platforms. It mirrors the Android
 * SharedPreferences store: every write keeps the previous payload as a backup so
 * a crash mid-write or a malformed payload cannot erase the notebook.
 */
class NotesStore(private val dataDir: File) {

    private val storeFile = File(dataDir, "notes.json")
    private val backupFile = File(dataDir, "notes.backup.json")

    val hasSavedData: Boolean
        get() = storeFile.exists() || backupFile.exists()

    fun load(): NotesData? = read(storeFile) ?: read(backupFile)

    fun save(data: NotesData) {
        val encoded = NotesCodec.encode(data)
        dataDir.mkdirs()
        if (storeFile.isFile) {
            runCatching {
                backupFile.writeText(storeFile.readText(Charsets.UTF_8), Charsets.UTF_8)
            }
        }
        storeFile.writeText(encoded, Charsets.UTF_8)
    }

    private fun read(file: File): NotesData? {
        if (!file.isFile) return null
        val raw = runCatching { file.readText(Charsets.UTF_8) }.getOrNull() ?: return null
        return NotesCodec.decode(raw)
    }
}
