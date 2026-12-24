package com.papernotes.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class NoteTemplatesTest {

    @Test
    fun `blank template creates an empty note in the requested folder with sort order`() {
        val note = NoteTemplates.create(
            template = NoteTemplate.Blank,
            folderId = "folder-1",
            sortOrder = 12L,
            now = 5_000L,
            id = "fixed-id",
        )

        assertEquals("fixed-id", note.id)
        assertEquals("folder-1", note.folderId)
        assertEquals(12L, note.sortOrder)
        assertEquals(5_000L, note.createdAt)
        assertEquals(5_000L, note.updatedAt)
        assertTrue(note.isEmpty)
        assertEquals(0, note.checklistTotal)
    }

    @Test
    fun `starter templates provide useful localized-content structures`() {
        val meeting = NoteTemplates.create(NoteTemplate.Meeting, null, 1L, id = "meeting")
        assertTrue(meeting.title.isNotBlank())
        assertTrue(meeting.body.contains("## Agenda"))
        assertEquals(1, meeting.checklist.size)
        assertEquals(1, meeting.sortOrder)

        val shopping = NoteTemplates.create(NoteTemplate.Shopping, null, 2L)
        assertTrue(shopping.title.isNotBlank())
        assertTrue(shopping.checklist.size >= 3)
        assertTrue(shopping.checklist.all { it.text.isNotBlank() && !it.isDone })

        val journal = NoteTemplates.create(NoteTemplate.Journal, null, 3L)
        assertTrue(journal.body.contains("## "))
        assertTrue(journal.checklist.isEmpty())

        val project = NoteTemplates.create(NoteTemplate.Project, null, 4L)
        assertTrue(project.checklist.size >= 3)
        assertTrue(project.tableRows.size >= 2)
        assertTrue(project.tableRows.all { row -> row.cells.size == 3 })
        assertTrue(project.tableRows.first().cells.all { it.isNotBlank() })
        assertFalse(project.isEmpty)

        val templates = listOf(meeting, shopping, journal, project)
        assertEquals(templates.size, templates.map { it.id }.toSet().size)
    }

    @Test
    fun `backup encode and decode round trips full notebook state`() {
        val data = NotesData(
            notes = listOf(
                Note(
                    id = "n1",
                    title = "Backup me",
                    body = "Body",
                    checklist = listOf(ChecklistItem("c1", "Item", isDone = true)),
                    bullets = listOf(TextItem("b1", "Bullet")),
                    numbered = listOf(TextItem("n1", "Step")),
                    tableRows = listOf(TableRow("r1", listOf("A", "B"))),
                    images = listOf(NoteImage("i1", "aGVsbG8=", "image/png", "Caption", 42L)),
                    tags = listOf("backup", "test"),
                    reminderAt = 123_456L,
                    sortOrder = 3L,
                    createdAt = 10L,
                    updatedAt = 20L,
                ),
            ),
            folders = listOf(Folder("f1", "Saved", 5L)),
            onboardingSeen = true,
        )

        val raw = NotesBackup.encode(data)
        val decoded = NotesBackup.decode(raw)

        assertEquals(data, decoded)
        assertNull(NotesBackup.decode("not json"))
        assertNull(NotesBackup.decode(""))
    }
}
