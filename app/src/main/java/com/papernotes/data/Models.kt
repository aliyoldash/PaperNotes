package com.papernotes.data

import kotlinx.serialization.Serializable

@Serializable
data class ChecklistItem(
    val id: String,
    val text: String,
    val isDone: Boolean = false,
)

@Serializable
data class Note(
    val id: String,
    val title: String = "",
    val body: String = "",
    val checklist: List<ChecklistItem> = emptyList(),
    val folderId: String? = null,
    val isPinned: Boolean = false,
    val isArchived: Boolean = false,
    val isTrashed: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long,
    val trashedAt: Long? = null,
) {
    val displayTitle: String
        get() = title.ifBlank { "New Note" }

    val isEmpty: Boolean
        get() = title.isBlank() && body.isBlank() && checklist.all { it.text.isBlank() }

    val checklistDone: Int
        get() = checklist.count { it.isDone }

    val checklistTotal: Int
        get() = checklist.size

    val preview: String
        get() {
            val bodyLine = body.lineSequence().map { it.trim() }.firstOrNull { it.isNotEmpty() }
            if (bodyLine != null) return bodyLine
            return checklist.firstOrNull { it.text.isNotBlank() }?.text.orEmpty()
        }
}

@Serializable
data class Folder(
    val id: String,
    val name: String,
    val createdAt: Long,
)

@Serializable
data class NotesData(
    val version: Int = CURRENT_VERSION,
    val notes: List<Note> = emptyList(),
    val folders: List<Folder> = emptyList(),
    val onboardingSeen: Boolean = false,
) {
    companion object {
        const val CURRENT_VERSION = 1
    }

    fun folderName(folderId: String?): String? =
        folderId?.let { id -> folders.firstOrNull { it.id == id }?.name }
}

sealed interface NoteCollection {
    data object All : NoteCollection
    data object Archive : NoteCollection
    data object Trash : NoteCollection
    data class InFolder(val folderId: String) : NoteCollection
}

enum class NoteSort {
    Updated,
    Created,
    Title,
}
