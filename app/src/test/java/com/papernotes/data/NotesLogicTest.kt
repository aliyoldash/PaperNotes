package com.papernotes.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NotesLogicTest {

    private fun note(
        id: String,
        title: String = "",
        body: String = "",
        checklist: List<ChecklistItem> = emptyList(),
        bullets: List<TextItem> = emptyList(),
        numbered: List<TextItem> = emptyList(),
        tableRows: List<TableRow> = emptyList(),
        images: List<NoteImage> = emptyList(),
        tags: List<String> = emptyList(),
        reminderAt: Long? = null,
        sortOrder: Long = 0L,
        folderId: String? = null,
        pinned: Boolean = false,
        archived: Boolean = false,
        trashed: Boolean = false,
        createdAt: Long = 1_000L,
        updatedAt: Long = 1_000L,
    ) = Note(
        id = id,
        title = title,
        body = body,
        checklist = checklist,
        bullets = bullets,
        numbered = numbered,
        tableRows = tableRows,
        images = images,
        tags = tags,
        reminderAt = reminderAt,
        sortOrder = sortOrder,
        folderId = folderId,
        isPinned = pinned,
        isArchived = archived,
        isTrashed = trashed,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

    private val data = NotesData(
        notes = listOf(
            note(
                id = "market",
                title = "Market list",
                checklist = listOf(ChecklistItem("c1", "Peaches")),
                folderId = "personal",
                updatedAt = 300L,
            ),
            note(
                id = "launch",
                title = "Launch week",
                body = "Send the announcement",
                folderId = "work",
                pinned = true,
                updatedAt = 200L,
            ),
            note(
                id = "morning",
                title = "A slower morning",
                body = "Coffee on the balcony",
                folderId = "journal",
                createdAt = 900L,
                updatedAt = 100L,
            ),
            note(
                id = "old",
                title = "Old plan",
                folderId = "work",
                archived = true,
                updatedAt = 400L,
            ),
            note(
                id = "gone",
                title = "Gone",
                folderId = "work",
                trashed = true,
                updatedAt = 500L,
            ),
        ),
        folders = listOf(
            Folder("personal", "Personal", 1L),
            Folder("work", "Work", 2L),
            Folder("journal", "Journal", 3L),
        ),
    )

    @Test
    fun `all notes excludes archived and trashed notes`() {
        val ids = NotesLogic.notesFor(data, NoteCollection.All).map { it.id }.toSet()

        assertEquals(setOf("market", "launch", "morning"), ids)
        assertEquals(3, NotesLogic.count(data, NoteCollection.All))
    }

    @Test
    fun `folder archive and trash collections are scoped correctly`() {
        assertEquals(
            setOf("launch"),
            NotesLogic.notesFor(data, NoteCollection.InFolder("work")).map { it.id }.toSet(),
        )
        assertEquals(
            listOf("old"),
            NotesLogic.notesFor(data, NoteCollection.Archive).map { it.id },
        )
        assertEquals(
            listOf("gone"),
            NotesLogic.notesFor(data, NoteCollection.Trash).map { it.id },
        )
    }

    @Test
    fun `pinned notes sort first when browsing all notes or a folder`() {
        val all = NotesLogic.visibleNotes(data, NoteCollection.All, "", NoteSort.Updated)
        assertEquals(listOf("launch", "market", "morning"), all.map { it.id })
    }

    @Test
    fun `archive and trash sort without pinning`() {
        val archive = NotesLogic.visibleNotes(data, NoteCollection.Archive, "", NoteSort.Updated)
        assertEquals(listOf("old"), archive.map { it.id })
    }

    @Test
    fun `sort by created date and title`() {
        val byCreated = NotesLogic.visibleNotes(data, NoteCollection.All, "", NoteSort.Created)
        assertEquals(listOf("launch", "market", "morning"), byCreated.map { it.id })

        val byTitle = NotesLogic.visibleNotes(data, NoteCollection.All, "", NoteSort.Title)
        assertEquals(listOf("launch", "morning", "market"), byTitle.map { it.id })
    }

    @Test
    fun `search matches title body and checklist text ignoring case and outer spaces`() {
        val dataWithBody = data.copy(
            notes = data.notes + note(id = "extra", title = "Extra", body = "Remember the PEACHES"),
        )
        val byTitle = NotesLogic.visibleNotes(dataWithBody, NoteCollection.All, "  market ", NoteSort.Updated)
        assertEquals(setOf("market"), byTitle.map { it.id }.toSet())

        val byBody = NotesLogic.visibleNotes(dataWithBody, NoteCollection.All, "balcony", NoteSort.Updated)
        assertEquals(setOf("morning"), byBody.map { it.id }.toSet())

        val byChecklist = NotesLogic.visibleNotes(dataWithBody, NoteCollection.All, "peaches", NoteSort.Updated)
        assertEquals(setOf("market", "extra"), byChecklist.map { it.id }.toSet())
    }

    @Test
    fun `search matches bulleted list numbered list and table cells`() {
        val structured = data.copy(
            notes = data.notes + note(
                id = "plan",
                title = "Weekly plan",
                bullets = listOf(TextItem("b1", "Buy CEDAR seeds")),
                numbered = listOf(TextItem("n1", "Simmer the stock")),
                tableRows = listOf(
                    TableRow("r1", listOf("Day", "Focus")),
                    TableRow("r2", listOf("Thursday", "Review")),
                ),
            ),
        )

        fun search(term: String) =
            NotesLogic.visibleNotes(structured, NoteCollection.All, term, NoteSort.Updated)
                .map { it.id }
                .toSet()

        assertEquals(setOf("plan"), search("cedar"))
        assertEquals(setOf("plan"), search("SIMMER"))
        assertEquals(setOf("plan"), search("thursday"))
        assertEquals(setOf("plan"), search("focus"))
        assertTrue(search("missing").isEmpty())
    }

    @Test
    fun `note content cleans blank blocks and detects real content`() {
        val draft = NoteContent(
            title = " ",
            checklist = listOf(ChecklistItem("c1", "  ")),
            bullets = listOf(TextItem("b1", ""), TextItem("b2", "Keep me")),
            numbered = listOf(TextItem("n1", "  ")),
            tableRows = listOf(
                TableRow("r1", listOf(" ", "")),
                TableRow("r2", listOf("", "3")),
            ),
        )

        val tagged = draft.copy(tags = listOf(" Home ", "home", "", "Ideas"))
        val cleaned = tagged.cleaned()
        assertEquals(listOf("Home", "Ideas"), cleaned.tags)
        assertTrue(cleaned.hasContent)
        assertTrue(cleaned.checklist.isEmpty())
        assertEquals(listOf("b2"), cleaned.bullets.map { it.id })
        assertTrue(cleaned.numbered.isEmpty())
        assertEquals(listOf("r2"), cleaned.tableRows.map { it.id })
        assertTrue(cleaned.hasContent)
        assertTrue(NoteContent(title = " ", body = "\n", bullets = listOf(TextItem("b", " "))).cleaned().hasContent.not())

        val noteWithTable = Note(
            id = "x",
            tableRows = listOf(TableRow("r1", listOf("", "  ")), TableRow("r2", listOf("", "Note cell"))),
            createdAt = 1L,
            updatedAt = 1L,
        )
        assertEquals("Note cell", noteWithTable.preview)
        assertFalse(noteWithTable.isEmpty)

        val blankNote = Note(
            id = "blank",
            title = " ",
            bullets = listOf(TextItem("b1", "  ")),
            numbered = listOf(TextItem("n1", "")),
            tableRows = listOf(TableRow("r1", listOf(" ", ""))),
            createdAt = 1L,
            updatedAt = 1L,
        )
        assertTrue(blankNote.isEmpty)
    }

    @Test
    fun `search does not leak archived or trashed notes`() {
        assertTrue(NotesLogic.visibleNotes(data, NoteCollection.All, "Old plan", NoteSort.Updated).isEmpty())
        assertTrue(NotesLogic.visibleNotes(data, NoteCollection.All, "Gone", NoteSort.Updated).isEmpty())
        assertTrue(NotesLogic.visibleNotes(data, NoteCollection.All, "nothing matches", NoteSort.Updated).isEmpty())
    }

    @Test
    fun `blank query returns everything in scope`() {
        val result = NotesLogic.visibleNotes(data, NoteCollection.All, "   ", NoteSort.Updated)
        assertEquals(3, result.size)
    }

    @Test
    fun `toggle checklist item flips only the target and bumps updated time`() {
        val target = note(
            id = "list",
            checklist = listOf(ChecklistItem("a", "One"), ChecklistItem("b", "Two", isDone = true)),
            updatedAt = 10L,
        )

        val toggled = NotesLogic.toggleChecklistItem(target, "a", now = 50L)

        assertTrue(toggled.checklist.first { it.id == "a" }.isDone)
        assertTrue(toggled.checklist.first { it.id == "b" }.isDone)
        assertEquals(50L, toggled.updatedAt)
        assertFalse(target.checklist.first { it.id == "a" }.isDone)
    }

    @Test
    fun `preview falls back from body to checklist and display title handles blanks`() {
        val fromBody = note(id = "x", title = "  ", body = "\n  First line  \nSecond")
        assertEquals("New Note", fromBody.displayTitle)
        assertEquals("First line", fromBody.preview)

        val fromChecklist = note(
            id = "y",
            checklist = listOf(ChecklistItem("1", "  "), ChecklistItem("2", "Buy bread")),
        )
        assertEquals("Buy bread", fromChecklist.preview)
    }

    @Test
    fun `empty check ignores blank checklist rows`() {
        val blankDraft = note(id = "draft", checklist = listOf(ChecklistItem("1", "  ")))
        assertTrue(blankDraft.isEmpty)
        assertFalse(note(id = "real", checklist = listOf(ChecklistItem("1", "Milk"))).isEmpty)
    }

    @Test
    fun `sample notebook ships realistic onboarding content`() {
        val sample = SampleData.initial(now = 10_000_000L)

        assertFalse(sample.onboardingSeen)
        assertTrue(sample.notes.size >= 4)
        assertTrue(sample.folders.isNotEmpty())
        assertTrue(sample.notes.any { it.checklist.isNotEmpty() })
        assertTrue(sample.notes.all { it.folderId == null || sample.folders.any { f -> f.id == it.folderId } })
        assertTrue(sample.notes.all { it.id.isNotBlank() && it.title.isNotBlank() })
        assertEquals(sample.notes.size, sample.notes.map { it.id }.toSet().size)
    }

    @Test
    fun `search matches tags ignoring case`() {
        val tagged = data.copy(
            notes = data.notes.map { note ->
                if (note.id == "market") note.copy(tags = listOf("Errands", "Weekend")) else note
            },
        )

        assertEquals(
            setOf("market"),
            NotesLogic.visibleNotes(tagged, NoteCollection.All, "errands", NoteSort.Updated)
                .map { it.id }
                .toSet(),
        )
        assertEquals(
            setOf("market"),
            NotesLogic.visibleNotes(tagged, NoteCollection.All, "WEEKEND", NoteSort.Title)
                .map { it.id }
                .toSet(),
        )
    }

    @Test
    fun `all tags counts notes case insensitively and skips trashed notes`() {
        val tagged = data.copy(
            notes = data.notes.map { note ->
                when (note.id) {
                    "market" -> note.copy(tags = listOf("Home", " errands "))
                    "launch" -> note.copy(tags = listOf("work", "home"))
                    "gone" -> note.copy(tags = listOf("home"))
                    "old" -> note.copy(tags = listOf("archive-only"), isArchived = true)
                    else -> note
                }
            },
        )

        val tags = NotesLogic.allTags(tagged.notes)
        assertEquals(listOf("Home", "errands", "work"), tags.map { it.first })
        assertEquals(listOf(2, 1, 1), tags.map { it.second })
        assertTrue(NotesLogic.allTags(data.notes).isEmpty())
    }

    @Test
    fun `manual sort follows sort order and keeps pinned notes first`() {
        val manual = data.copy(
            notes = listOf(
                note(id = "a", sortOrder = 30, updatedAt = 9),
                note(id = "b", sortOrder = 10, updatedAt = 8),
                note(id = "c", sortOrder = 20, updatedAt = 7, pinned = true),
            ),
        )

        val ordered = NotesLogic.visibleNotes(manual, NoteCollection.All, "", NoteSort.Manual)
        assertEquals(listOf("c", "b", "a"), ordered.map { it.id })
        assertEquals(31L, NotesLogic.nextSortOrder(manual.notes))
        assertEquals(1L, NotesLogic.nextSortOrder(emptyList()))
    }

    @Test
    fun `manual reindex keeps out of scope notes stable and assigns unique orders`() {
        val notes = listOf(
            note(id = "a", sortOrder = 0, folderId = "f"),
            note(id = "x", sortOrder = 1, folderId = "other"),
            note(id = "b", sortOrder = 2, folderId = "f"),
            note(id = "y", sortOrder = 3, folderId = "other"),
        )
        val reindexed = NotesLogic.reindexManualOrder(notes, listOf("b", "a"))

        assertEquals(listOf(0L, 1L, 2L, 3L), reindexed.map { it.sortOrder }.sorted())
        assertEquals(
            listOf("b", "a"),
            NotesLogic.visibleNotes(
                NotesData(notes = reindexed),
                NoteCollection.InFolder("f"),
                "",
                NoteSort.Manual,
            ).map { it.id },
        )
        assertEquals(
            listOf("x", "y"),
            NotesLogic.visibleNotes(
                NotesData(notes = reindexed),
                NoteCollection.InFolder("other"),
                "",
                NoteSort.Manual,
            ).map { it.id },
        )
    }

    @Test
    fun `merge backup deduplicates ids and maps folders by name`() {
        val existing = NotesData(
            notes = listOf(
                note(id = "same", title = "Existing", folderId = "personal"),
            ),
            folders = listOf(Folder("personal", "Personal", 1)),
        )
        val imported = NotesData(
            notes = listOf(
                note(id = "same", title = "Imported duplicate", folderId = "f-new"),
                note(id = "fresh", title = "Fresh", folderId = "f-personal", tags = listOf("x")),
                note(id = "orphan", title = "Orphan", folderId = "missing"),
            ),
            folders = listOf(
                Folder("f-personal", "personal", 2),
                Folder("f-new", "New folder", 3),
            ),
        )

        val merged = NotesLogic.mergeBackup(existing, imported)

        assertEquals(listOf("Existing", "Imported duplicate", "Fresh", "Orphan"), merged.notes.map { it.title })
        assertEquals(4, merged.notes.map { it.id }.toSet().size)
        val fresh = merged.notes.first { it.title == "Fresh" }
        assertEquals("personal", fresh.folderId)
        assertEquals(listOf("x"), fresh.tags)
        val duplicate = merged.notes.first { it.title == "Imported duplicate" }
        assertEquals("f-new", duplicate.folderId)
        assertEquals(listOf("Personal", "New folder"), merged.folders.map { it.name })
        // Re-merging the same backup never silently overwrites existing notes.
        val again = NotesLogic.mergeBackup(merged, imported)
        assertEquals(merged.notes.size + 3, again.notes.size)
    }

    @Test
    fun `preview strips lightweight markdown markers`() {
        val styled = note(
            id = "styled",
            title = "Styled",
            body = "# **Hello** *world* ~~old~~\nSecond line",
        )
        assertEquals("Hello world old", styled.preview)
    }
}
