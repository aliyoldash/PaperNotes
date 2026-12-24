package com.papernotes.data

import java.util.UUID

/** Starter layouts available when creating a new note. */
enum class NoteTemplate {
    Blank,
    Meeting,
    Shopping,
    Journal,
    Project,
}

object NoteTemplates {
    fun create(
        template: NoteTemplate,
        folderId: String?,
        sortOrder: Long,
        now: Long = System.currentTimeMillis(),
        id: String = UUID.randomUUID().toString(),
    ): Note {
        val base = NotesLogic.createNote(
            folderId = folderId,
            now = now,
            id = id,
            sortOrder = sortOrder,
        )
        return when (template) {
            NoteTemplate.Blank -> base
            NoteTemplate.Meeting -> base.copy(
                title = "Meeting notes",
                body = "## Agenda\n\n## Decisions\n\n## Follow-ups\n",
                checklist = listOf(
                    ChecklistItem(UUID.randomUUID().toString(), "Share notes with attendees"),
                ),
            )
            NoteTemplate.Shopping -> base.copy(
                title = "Shopping list",
                checklist = listOf(
                    ChecklistItem(UUID.randomUUID().toString(), "Bread"),
                    ChecklistItem(UUID.randomUUID().toString(), "Milk"),
                    ChecklistItem(UUID.randomUUID().toString(), "Coffee"),
                ),
            )
            NoteTemplate.Journal -> base.copy(
                title = "Journal",
                body = "## Today I noticed\n\n## One thing I am grateful for\n",
            )
            NoteTemplate.Project -> base.copy(
                title = "Project plan",
                body = "## Goal\n\n## Milestones\n",
                checklist = listOf(
                    ChecklistItem(UUID.randomUUID().toString(), "Define scope"),
                    ChecklistItem(UUID.randomUUID().toString(), "First draft"),
                    ChecklistItem(UUID.randomUUID().toString(), "Ship it"),
                ),
                tableRows = listOf(
                    TableRow(UUID.randomUUID().toString(), listOf("Task", "Owner", "Due")),
                    TableRow(UUID.randomUUID().toString(), listOf("", "", "")),
                    TableRow(UUID.randomUUID().toString(), listOf("", "", "")),
                ),
            )
        }
    }
}

object NotesBackup {
    fun encode(data: NotesData): String = NotesCodec.encode(data)

    fun decode(raw: String): NotesData? = NotesCodec.decode(raw)
}
