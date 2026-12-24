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
                } ||
                note.tags.any { it.contains(term, ignoreCase = true) }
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
            NoteSort.Manual -> notes.sortedWith(
                compareBy<Note> { it.sortOrder }.thenBy { it.createdAt },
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
        sortOrder: Long = 0L,
    ): Note = Note(
        id = id,
        folderId = folderId,
        createdAt = now,
        updatedAt = now,
        sortOrder = sortOrder,
    )

    fun nextSortOrder(notes: List<Note>): Long =
        (notes.maxOfOrNull { it.sortOrder } ?: 0L) + 1L

    /**
     * Reindexes one ordered subset (for example the notes of the current
     * collection) without disturbing notes outside it. Every note gets a unique
     * global sort order, so moving notes between folders cannot collide.
     */
    fun reindexManualOrder(notes: List<Note>, orderedIds: List<String>): List<Note> {
        val global = notes.sortedWith(
            compareBy<Note> { it.sortOrder }.thenBy { it.createdAt }.thenBy { it.id },
        )
        val byId = global.associateBy { it.id }
        val ordered = orderedIds.mapNotNull { byId[it] }.distinctBy { it.id }
        val orderedSet = ordered.map { it.id }.toSet()
        val slots = global.indices.filter { global[it].id in orderedSet }
        if (ordered.size != slots.size) return notes
        val merged = global.toMutableList()
        slots.forEachIndexed { index, slot -> merged[slot] = ordered[index] }
        val orders = merged.withIndex().associate { (index, note) -> note.id to index.toLong() }
        return notes.map { note -> note.copy(sortOrder = orders.getValue(note.id)) }
    }

    fun allTags(notes: List<Note>): List<Pair<String, Int>> {
        val counts = linkedMapOf<String, Int>()
        val displayNames = mutableMapOf<String, String>()
        notes.filter { !it.isTrashed && !it.isArchived }.forEach { note ->
            note.tags.forEach { raw ->
                val tag = raw.trim()
                if (tag.isNotEmpty()) {
                    val key = tag.lowercase()
                    displayNames.putIfAbsent(key, tag)
                    counts[key] = (counts[key] ?: 0) + 1
                }
            }
        }
        return counts.map { (key, count) -> displayNames.getValue(key) to count }
    }

    /** Merge notes/folders from a JSON backup into the existing notebook. */
    fun mergeBackup(existing: NotesData, imported: NotesData): NotesData {
        val folders = existing.folders.toMutableList()
        val folderMap = mutableMapOf<String, String>()
        imported.folders.forEach { folder ->
            val match = folders.firstOrNull { it.name.equals(folder.name, ignoreCase = true) }
            if (match != null) {
                folderMap[folder.id] = match.id
            } else {
                folders += folder
                folderMap[folder.id] = folder.id
            }
        }
        val existingIds = existing.notes.map { it.id }.toMutableSet()
        val newNotes = imported.notes.map { note ->
            val mappedId = if (note.id in existingIds) {
                UUID.randomUUID().toString()
            } else {
                note.id
            }
            existingIds += mappedId
            note.copy(
                id = mappedId,
                folderId = note.folderId?.let { folderMap[it] ?: it },
            )
        }
        return existing.copy(
            notes = existing.notes + newNotes,
            folders = folders,
        )
    }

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
