package com.papernotes

import android.app.Application
import com.papernotes.data.NotesRepository
import com.papernotes.data.NotesStore
import com.papernotes.data.settings.SettingsRepository
import com.papernotes.data.settings.SharedPreferencesSettingsStorage

class PaperNotesApplication : Application() {
    val repository: NotesRepository by lazy {
        NotesRepository(NotesStore(this))
    }

    val settingsRepository: SettingsRepository by lazy {
        SettingsRepository(SharedPreferencesSettingsStorage(this))
    }
}
