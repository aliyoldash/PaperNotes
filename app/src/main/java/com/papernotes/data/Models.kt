package com.papernotes.data

import kotlinx.serialization.Serializable

@Serializable
data class ChecklistItem(
    val id: String,
    val text: String,
    val isDone: Boolean = false,
)

/** An image stored inline in a note as a compressed base64 payload. Keeping
 * the bytes inside the note means images travel with JSON backups and exports
 * without requiring storage permissions or network access on any platform. */
@Serializable
data class NoteImage(
    val id: String,
    val dataBase64: String,
    val mime: String = "image/jpeg",
    val caption: String = "",
    val createdAt: Long = 0L,
)

/** A file-backed extra kept beside a note: image, document or voice recording. */
@Serializable
data class NoteAttachment(
    val id: String,
    val kind: String = AttachmentKind.FILE,
    val fileName: String = "",
    val mime: String = "application/octet-stream",
    val sizeBytes: Long = 0L,
    val durationMs: Long = 0L,
    val caption: String = "",
    val createdAt: Long = 0L,
)

object AttachmentKind {
    const val IMAGE = "image"
    const val FILE = "file"
    const val AUDIO = "audio"
}

/** A single entry in a bulleted or numbered list. */
@Serializable
data class TextItem(
    val id: String,
    val text: String = "",
)

/** A row in an in-app table; the first row is styled as the header row. */
@Serializable
data class TableRow(
    val id: String,
    val cells: List<String> = emptyList(),
)

/** The editable text content of a note, used for saving and sharing drafts. */
data class NoteContent(
    val title: String = "",
    val body: String = "",
    val checklist: List<ChecklistItem> = emptyList(),
    val bullets: List<TextItem> = emptyList(),
    val numbered: List<TextItem> = emptyList(),
    val tableRows: List<TableRow> = emptyList(),
    val images: List<NoteImage> = emptyList(),
    val attachments: List<NoteAttachment> = emptyList(),
    val tags: List<String> = emptyList(),
    val annotation: String = "",
    val annotationColor: String = "yellow",
) {
    val hasContent: Boolean
        get() = title.isNotBlank() ||
            body.isNotBlank() ||
            checklist.any { it.text.isNotBlank() } ||
            bullets.any { it.text.isNotBlank() } ||
            numbered.any { it.text.isNotBlank() } ||
            tableRows.any { row -> row.cells.any { it.isNotBlank() } } ||
            images.isNotEmpty() ||
            attachments.isNotEmpty() ||
            annotation.isNotBlank() ||
            tags.isNotEmpty()

    fun cleaned(): NoteContent = copy(
        checklist = checklist.filter { it.text.isNotBlank() },
        bullets = bullets.filter { it.text.isNotBlank() },
        numbered = numbered.filter { it.text.isNotBlank() },
        tableRows = tableRows.filter { row -> row.cells.any { it.isNotBlank() } },
        tags = tags.map { it.trim() }.filter { it.isNotEmpty() }.distinctBy { it.lowercase() },
    )
}

@Serializable
data class Note(
    val id: String,
    val title: String = "",
    val body: String = "",
    val checklist: List<ChecklistItem> = emptyList(),
    val bullets: List<TextItem> = emptyList(),
    val numbered: List<TextItem> = emptyList(),
    val tableRows: List<TableRow> = emptyList(),
    val images: List<NoteImage> = emptyList(),
    val attachments: List<NoteAttachment> = emptyList(),
    val tags: List<String> = emptyList(),
    val annotation: String = "",
    val annotationColor: String = "yellow",
    val reminderAt: Long? = null,
    val sortOrder: Long = 0L,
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
        get() = !toContent().hasContent

    val checklistDone: Int
        get() = checklist.count { it.isDone }

    val checklistTotal: Int
        get() = checklist.size

    val preview: String
        get() {
            val bodyLine = body.lineSequence()
                .map { it.trim() }
                .filter { it.isNotEmpty() }
                .map { com.papernotes.ui.util.Markdown.stripInline(it) }
                .firstOrNull { it.isNotBlank() }
            if (bodyLine != null) return bodyLine
            return checklist.firstOrNull { it.text.isNotBlank() }?.text
                ?: bullets.firstOrNull { it.text.isNotBlank() }?.text
                ?: numbered.firstOrNull { it.text.isNotBlank() }?.text
                ?: tableRows.asSequence()
                    .flatMap { it.cells.asSequence() }
                    .firstOrNull { it.isNotBlank() }
                    ?: attachments.firstOrNull()?.fileName?.takeIf { it.isNotBlank() }
                    .orEmpty()
        }

    fun toContent(): NoteContent = NoteContent(
        title = title,
        body = body,
        checklist = checklist,
        bullets = bullets,
        numbered = numbered,
        tableRows = tableRows,
        images = images,
        attachments = attachments,
        tags = tags,
        annotation = annotation,
        annotationColor = annotationColor,
    )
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
    Manual,
}
