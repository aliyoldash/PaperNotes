package com.papernotes.data

import android.content.Context
import com.papernotes.NotesWidgetProvider

/**
 * Small local store backed by SharedPreferences. Every write keeps the previous
 * payload as a backup, so a crash mid-write or a malformed payload cannot erase
 * the notebook.
 */
class NotesStore(context: Context) {
    private val applicationContext = context.applicationContext
    private val prefs = applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    val hasSavedData: Boolean
        get() = prefs.contains(KEY_DATA) || prefs.contains(KEY_BACKUP)

    fun load(): NotesData? {
        val primary = prefs.getString(KEY_DATA, null)
        val backup = prefs.getString(KEY_BACKUP, null)
        return primary?.let(NotesCodec::decode)
            ?: backup?.let(NotesCodec::decode)
    }

    fun save(data: NotesData) {
        val encoded = NotesCodec.encode(data)
        val previous = prefs.getString(KEY_DATA, null)
        val editor = prefs.edit()
        if (previous != null) editor.putString(KEY_BACKUP, previous)
        editor.putString(KEY_DATA, encoded)
        editor.commit()
        runCatching { NotesWidgetProvider.update(applicationContext) }
    }

    companion object {
        const val PREFS_NAME = "paper_notes_store"
        private const val KEY_DATA = "notes_json"
        private const val KEY_BACKUP = "notes_json_backup"
    }
}
