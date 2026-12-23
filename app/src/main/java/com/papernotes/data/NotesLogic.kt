package com.papernotes.data

import java.util.UUID

/**
 * Pure note filtering and ordering, kept free of Android classes so it can be
 * covered by fast JVM tests.
 */
object NotesLogic {

    fun notesFor(
        data: NotesData,
        collection: NoteCollection,
    ): List<Note> = when (collection) {
        NoteCollection.All -> data.notes.filter { !it.isArchived && !it.isTrashed }
        NoteCollection.Archive -> data.notes.filter { it.isArchived && !it.isTrashed }
        NoteCollection.Trash -> data.notes.filter { it.isTrashed }
        is NoteCollection.InFolder -> data.notes.filter {
            it.folderId == collection.folderId && !it.isArchived && !it.isTrashed
        }
    }

    fun search(notes: List<Note>, query: String): List<Note> {
        val term = query.trim()
        if (term.isEmpty()) return notes
        return notes.filter { note ->
            note.title.contains(term, ignoreCase = true) ||
                note.body.contains(term, ignoreCase = true) ||
                note.checklist.any { it.text.contains(term, ignoreCase = true) } ||
                note.bullets.any { it.text.contains(term, ignoreCase = true) } ||
                note.numbered.any { it.text.contains(term, ignoreCase = true) } ||
                note.tableRows.any { row ->
                    row.cells.any { it.contains(term, ignoreCase = true) }
                }
        }
    }

    fun sort(
        notes: List<Note>,
        sort: NoteSort,
        pinnedFirst: Boolean,
    ): List<Note> {
        val base = when (sort) {
            NoteSort.Updated -> notes.sortedByDescending { it.updatedAt }
            NoteSort.Created -> notes.sortedByDescending { it.createdAt }
            NoteSort.Title -> notes.sortedWith(
                compareBy(String.CASE_INSENSITIVE_ORDER) { it.displayTitle },
            )
        }
        return if (pinnedFirst) {
            base.sortedByDescending { it.isPinned }
        } else {
            base
        }
    }

    fun visibleNotes(
        data: NotesData,
        collection: NoteCollection,
        query: String,
        sort: NoteSort,
    ): List<Note> {
        val scoped = notesFor(data, collection)
        val matches = search(scoped, query)
        val pinnedFirst = collection == NoteCollection.All || collection is NoteCollection.InFolder
        return sort(matches, sort, pinnedFirst)
    }

    fun count(data: NotesData, collection: NoteCollection): Int =
        notesFor(data, collection).size

    fun createNote(
        folderId: String?,
        now: Long = System.currentTimeMillis(),
        id: String = UUID.randomUUID().toString(),
    ): Note = Note(
        id = id,
        folderId = folderId,
        createdAt = now,
        updatedAt = now,
    )

    fun createFolder(
        name: String,
        now: Long = System.currentTimeMillis(),
        id: String = UUID.randomUUID().toString(),
    ): Folder = Folder(id = id, name = name.trim(), createdAt = now)

    fun toggleChecklistItem(note: Note, itemId: String, now: Long): Note = note.copy(
        checklist = note.checklist.map { item ->
            if (item.id == itemId) item.copy(isDone = !item.isDone) else item
        },
        updatedAt = now,
    )
}
