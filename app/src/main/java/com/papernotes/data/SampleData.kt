package com.papernotes.data

/**
 * A small, realistic starter notebook so the first launch feels like opening a
 * fresh paper journal rather than an empty database.
 */
object SampleData {

    fun initial(now: Long = System.currentTimeMillis()): NotesData {
        val ideas = Folder(id = "folder-ideas", name = "Ideas", createdAt = now - DAYS_9)
        val personal = Folder(id = "folder-personal", name = "Personal", createdAt = now - DAYS_9)
        val journal = Folder(id = "folder-journal", name = "Journal", createdAt = now - DAYS_9)
        val work = Folder(id = "folder-work", name = "Work", createdAt = now - DAYS_9)

        val welcome = Note(
            id = "welcome-note",
            title = "Welcome to Paper Notes",
            body = "A quiet place for lists, half-formed thoughts, and the things you " +
                "don't want to forget.\n\nEverything stays on this device. Tap the yellow " +
                "button whenever a page is waiting.",
            checklist = listOf(
                ChecklistItem("welcome-1", "Write your first note", false),
                ChecklistItem("welcome-2", "Tuck it into a folder", false),
                ChecklistItem("welcome-3", "Pin the important ones", false),
            ),
            folderId = ideas.id,
            isPinned = true,
            createdAt = now - HOURS_3,
            updatedAt = now - MINUTES_12,
        )

        val groceries = Note(
            id = "groceries-note",
            title = "Saturday market",
            checklist = listOf(
                ChecklistItem("grocery-1", "Sourdough loaf", true),
                ChecklistItem("grocery-2", "Peaches and figs", false),
                ChecklistItem("grocery-3", "Oat milk", false),
                ChecklistItem("grocery-4", "Flowers for the kitchen table", false),
            ),
            folderId = personal.id,
            createdAt = now - HOURS_7,
            updatedAt = now - HOURS_2,
        )

        val morning = Note(
            id = "morning-note",
            title = "A slower morning",
            body = "Coffee on the balcony before the street woke up. The light came " +
                "through the blinds in long amber stripes.\n\nNote to self: leave the " +
                "phone inside more often.",
            folderId = journal.id,
            createdAt = now - DAYS_1 - HOURS_4,
            updatedAt = now - DAYS_1,
        )

        val launch = Note(
            id = "launch-note",
            title = "Launch week",
            body = "Keep the release small and honest. One clear announcement, a short " +
                "walkthrough, and a place for people to send rough edges.",
            checklist = listOf(
                ChecklistItem("launch-1", "Final read-through", true),
                ChecklistItem("launch-2", "Refresh the screenshots", true),
                ChecklistItem("launch-3", "Send the announcement", false),
            ),
            folderId = work.id,
            createdAt = now - DAYS_4,
            updatedAt = now - DAYS_3,
        )

        val reading = Note(
            id = "reading-note",
            title = "Things worth rereading",
            body = "The Art of Noticing — Rob Walker\nA Field Guide to Getting Lost — " +
                "Rebecca Solnit\nThe Summer Book — Tove Jansson",
            folderId = ideas.id,
            createdAt = now - DAYS_6,
            updatedAt = now - DAYS_5,
        )

        return NotesData(
            notes = listOf(welcome, groceries, morning, launch, reading),
            folders = listOf(ideas, personal, journal, work),
            onboardingSeen = false,
        )
    }

    private const val MINUTES_12 = 12L * 60_000
    private const val HOURS_2 = 2L * 60 * 60_000
    private const val HOURS_3 = 3L * 60 * 60_000
    private const val HOURS_4 = 4L * 60 * 60_000
    private const val HOURS_7 = 7L * 60 * 60_000
    private const val DAYS_1 = 24L * 60 * 60_000
    private const val DAYS_3 = 3 * DAYS_1
    private const val DAYS_4 = 4 * DAYS_1
    private const val DAYS_5 = 5 * DAYS_1
    private const val DAYS_6 = 6 * DAYS_1
    private const val DAYS_9 = 9 * DAYS_1
}
