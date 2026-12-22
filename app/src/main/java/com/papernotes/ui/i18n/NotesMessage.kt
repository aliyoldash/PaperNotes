package com.papernotes.ui.i18n

/**
 * Presentation-level messages emitted by the view model. Keeping them as data
 * instead of pre-rendered English text lets the UI resolve them in whichever
 * language is selected at the moment they are shown.
 */
sealed interface NotesMessage {
    data object NoteArchived : NotesMessage
    data object Undo : NotesMessage
    data object NoteUnarchived : NotesMessage
    data object NoteTrashed : NotesMessage
    data object NoteRestored : NotesMessage
    data object NoteDeleted : NotesMessage
    data object TrashEmptied : NotesMessage
    data class MovedTo(val destination: String?) : NotesMessage
    data class FolderExists(val name: String) : NotesMessage
    data object FolderCreated : NotesMessage
    data class FolderDeleted(val name: String) : NotesMessage
}

fun NotesMessage.resolve(strings: Strings): String = when (this) {
    NotesMessage.NoteArchived -> strings.msgNoteArchived
    NotesMessage.Undo -> strings.undo
    NotesMessage.NoteUnarchived -> strings.msgNoteUnarchived
    NotesMessage.NoteTrashed -> strings.msgNoteTrashed
    NotesMessage.NoteRestored -> strings.msgNoteRestored
    NotesMessage.NoteDeleted -> strings.msgNoteDeleted
    NotesMessage.TrashEmptied -> strings.msgTrashEmptied
    is NotesMessage.MovedTo -> strings.msgMovedTo(destination ?: strings.allNotes)
    is NotesMessage.FolderExists -> strings.msgFolderExists(name)
    NotesMessage.FolderCreated -> strings.msgFolderCreated
    is NotesMessage.FolderDeleted -> strings.msgFolderDeleted(name)
}
