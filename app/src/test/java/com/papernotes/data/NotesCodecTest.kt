package com.papernotes.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class NotesCodecTest {

    @Test
    fun `round trip preserves notes folders and flags`() {
        val original = NotesData(
            notes = listOf(
                Note(
                    id = "n1",
                    title = "Market list",
                    body = "Peaches\nOat milk",
                    checklist = listOf(
                        ChecklistItem("c1", "Peaches", isDone = true),
                        ChecklistItem("c2", "Bread", isDone = false),
                    ),
                    bullets = listOf(TextItem("b1", "First bullet")),
                    numbered = listOf(TextItem("o1", "First step")),
                    tableRows = listOf(
                        TableRow("r1", listOf("Name", "Qty")),
                        TableRow("r2", listOf("Peaches", "3")),
                    ),
                    images = listOf(
                        NoteImage(
                            id = "img1",
                            dataBase64 = "aGVsbG8=",
                            mime = "image/jpeg",
                            caption = "Peaches on the counter",
                            createdAt = 1_500L,
                        ),
                    ),
                    tags = listOf("shopping", "home"),
                    reminderAt = 9_000L,
                    sortOrder = 7L,
                    folderId = "f1",
                    isPinned = true,
                    isArchived = false,
                    isTrashed = false,
                    createdAt = 1_000L,
                    updatedAt = 2_000L,
                ),
            ),
            folders = listOf(Folder("f1", "Personal", 500L)),
            onboardingSeen = true,
        )

        val decoded = NotesCodec.decode(NotesCodec.encode(original))

        assertEquals(original, decoded)
    }

    @Test
    fun `decoding ignores unknown fields from newer builds`() {
        val raw = """
            {
              "version": 1,
              "notes": [],
              "folders": [],
              "onboardingSeen": true,
              "somethingFromTheFuture": {"nested": [1, 2, 3]}
            }
        """.trimIndent()

        val decoded = NotesCodec.decode(raw)

        assertNotNull(decoded)
        assertTrue(decoded!!.onboardingSeen)
    }

    @Test
    fun `decoding fills defaults for older or partial payloads`() {
        val decoded = NotesCodec.decode("""{"notes":[{"id":"a","createdAt":5,"updatedAt":6}]}""")

        assertNotNull(decoded)
        val note = decoded!!.notes.single()
        assertEquals("a", note.id)
        assertEquals("", note.title)
        assertEquals("", note.body)
        assertTrue(note.checklist.isEmpty())
        assertTrue(note.bullets.isEmpty())
        assertTrue(note.numbered.isEmpty())
        assertTrue(note.tableRows.isEmpty())
        assertTrue(note.images.isEmpty())
        assertTrue(note.tags.isEmpty())
        assertNull(note.reminderAt)
        assertEquals(0L, note.sortOrder)
        assertNull(note.folderId)
        assertEquals(NotesData.CURRENT_VERSION, decoded.version)
        assertEquals(false, decoded.onboardingSeen)
    }

    @Test
    fun `malformed or empty payloads decode to null instead of throwing`() {
        assertNull(NotesCodec.decode(""))
        assertNull(NotesCodec.decode("not json"))
        assertNull(NotesCodec.decode("""{"notes": "oops"}"""))
    }
}
