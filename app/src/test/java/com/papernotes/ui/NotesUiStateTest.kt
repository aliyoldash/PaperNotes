package com.papernotes.ui

import com.papernotes.data.Folder
import com.papernotes.data.Note
import com.papernotes.data.NoteCollection
import com.papernotes.data.NotesData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class NotesUiStateTest {

    private val data = NotesData(
        notes = listOf(
            Note(id = "a", title = "Alpha", tags = listOf("Home"), createdAt = 1, updatedAt = 3),
            Note(id = "b", title = "Beta", tags = listOf("Work"), createdAt = 2, updatedAt = 2),
            Note(id = "c", title = "Gamma", tags = listOf("home", "work"), createdAt = 3, updatedAt = 1),
        ),
        folders = listOf(Folder("f1", "Folder", 1)),
    )

    @Test
    fun `tag filter narrows visible notes case insensitively`() {
        val all = NotesUiState(data = data)
        assertEquals(listOf("a", "b", "c"), all.visibleNotes.map { it.id })

        val home = all.copy(tagFilter = "HOME")
        assertEquals(listOf("a", "c"), home.visibleNotes.map { it.id })

        val missing = all.copy(tagFilter = "missing")
        assertTrue(missing.visibleNotes.isEmpty())
    }

    @Test
    fun `selected note and onboarding flags derive from data`() {
        val state = NotesUiState(data = data, selectedNoteId = "b")
        assertEquals("Beta", state.selectedNote?.title)
        assertNull(state.copy(selectedNoteId = "missing").selectedNote)
        assertTrue(state.onboardingVisible)
        assertFalse(state.copy(data = data.copy(onboardingSeen = true)).onboardingVisible)
        assertTrue(state.isSearching.not())
        assertTrue(state.copy(query = "beta").isSearching)
        assertEquals(NoteCollection.All, state.collection)
    }
}
