package com.papernotes.ui.i18n

import com.papernotes.data.NoteCollection
import com.papernotes.data.NotesLogic
import com.papernotes.data.settings.ThemeMode
import com.papernotes.ui.NotesUiState

fun NotesUiState.collectionTitle(strings: Strings): String = when (val current = collection) {
    NoteCollection.All -> strings.allNotes
    NoteCollection.Archive -> strings.archive
    NoteCollection.Trash -> strings.trash
    is NoteCollection.InFolder ->
        data.folderName(current.folderId) ?: strings.folderFallbackTitle
}

fun NotesUiState.collectionSubtitle(strings: Strings): String = when (collection) {
    NoteCollection.All -> strings.allNotesSubtitle
    NoteCollection.Archive -> strings.archiveSubtitle
    NoteCollection.Trash -> strings.trashSubtitle
    is NoteCollection.InFolder -> strings.folderSubtitle(NotesLogic.count(data, collection))
}

fun Strings.themeModeLabel(mode: ThemeMode): String = when (mode) {
    ThemeMode.System -> themeSystem
    ThemeMode.Light -> themeLight
    ThemeMode.Dark -> themeDark
}
