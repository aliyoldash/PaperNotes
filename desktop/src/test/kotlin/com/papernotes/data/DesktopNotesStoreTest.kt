package com.papernotes.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class DesktopNotesStoreTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun dataDir(): File = temp.newFolder("papernotes")

    @Test
    fun `fresh directory has no saved data`() {
        val store = NotesStore(dataDir())
        assertFalse(store.hasSavedData)
        assertNull(store.load())
    }

    @Test
    fun `save then load round trips the notebook`() {
        val dir = dataDir()
        val store = NotesStore(dir)
        val data = NotesData(
            notes = listOf(Note(id = "n1", title = "Desk note", createdAt = 1L, updatedAt = 1L)),
            onboardingSeen = true,
        )

        store.save(data)

        assertTrue(store.hasSavedData)
        val loaded = NotesStore(dir).load()
        assertNotNull(loaded)
        assertEquals("Desk note", loaded!!.notes.single().title)
        assertTrue(loaded.onboardingSeen)
    }

    @Test
    fun `previous payload survives as backup and rescues a corrupted store`() {
        val dir = dataDir()
        val store = NotesStore(dir)
        store.save(NotesData(notes = listOf(Note(id = "n1", title = "First", createdAt = 1L, updatedAt = 1L))))
        store.save(NotesData(notes = listOf(Note(id = "n1", title = "Second", createdAt = 1L, updatedAt = 2L))))

        File(dir, "notes.json").writeText("{not valid json", Charsets.UTF_8)

        val loaded = NotesStore(dir).load()
        assertNotNull(loaded)
        assertEquals("First", loaded!!.notes.single().title)
    }
}
