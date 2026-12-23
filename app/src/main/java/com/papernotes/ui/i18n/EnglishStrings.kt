package com.papernotes.ui.i18n

import java.util.Locale

object EnglishStrings : Strings {
    override val locale: Locale = Locale.ENGLISH

    // Brand & sidebar
    override val appName = "Paper Notes"
    override val appTagline = "A quiet place to think"
    override val closeFolders = "Close folders"
    override val library = "Library"
    override val allNotes = "All Notes"
    override val folders = "Folders"
    override val newFolder = "New folder"
    override val noFoldersHint = "No folders yet. Make one to group related notes."
    override val other = "Other"
    override val archive = "Archive"
    override val trash = "Trash"
    override val savedOnDevice = "Saved on this device"
    override fun activeNotesLine(count: Int) =
        "$count ${if (count == 1) "note" else "notes"} · no account needed"
    override val renameFolder = "Rename folder"
    override val deleteFolder = "Delete folder"
    override fun optionsFor(folderName: String) = "Options for $folderName"
    override val settings = "Settings"

    // Collection headers
    override val allNotesSubtitle = "Every page, in one place"
    override val archiveSubtitle = "Tucked away for later"
    override val trashSubtitle = "Deleted notes stay here"
    override fun folderSubtitle(count: Int) =
        "$count ${if (count == 1) "note" else "notes"} in this folder"
    override val folderFallbackTitle = "Folder"

    // List
    override val openFolders = "Open folders"
    override val emptyTrash = "Empty trash"
    override val searchNotes = "Search notes"
    override val clearSearch = "Clear search"
    override fun searchResults(count: Int, query: String): String {
        val results = if (count == 1) "1 result" else "$count results"
        return "$results for \"$query\""
    }
    override val sortNotes = "Sort notes"
    override val sortByUpdated = "Date edited"
    override val sortByCreated = "Date created"
    override val sortByTitle = "Title"
    override val selected = "Selected"
    override val pinnedSection = "Pinned"
    override val pinnedLabel = "Pinned"
    override val notesSection = "Notes"
    override val newNote = "New note"
    override val untitledNote = "New Note"
    override val noteOptions = "Note options"
    override val restore = "Restore"
    override val deleteForever = "Delete forever"
    override val unarchive = "Unarchive"
    override val archiveAction = "Archive"
    override val pinToTop = "Pin to top"
    override val unpinNote = "Unpin note"
    override val moveToTrash = "Move to Trash"
    override fun checklistProgress(done: Int, total: Int) = "$done of $total done"

    // Empty states
    override val emptySearchTitle = "No notes found"
    override fun emptySearchMessage(query: String) =
        "Nothing matches \"$query\". Try a shorter word or a different spelling."
    override val emptyTrashTitle = "Trash is empty"
    override val emptyTrashMessage =
        "Notes you delete will wait here until you empty the trash."
    override val emptyArchiveTitle = "Nothing archived"
    override val emptyArchiveMessage =
        "Tuck away notes you want out of the way but might need again."
    override val emptyFolderTitle = "A fresh folder"
    override fun emptyFolderMessage(folderName: String) =
        "\"$folderName\" is ready for its first note."
    override val writeNote = "Write a note"
    override val emptyLibraryTitle = "A blank page awaits"
    override val emptyLibraryMessage =
        "Capture a thought, make a list, or plan the day. Everything stays on this device."
    override val createNote = "Create a note"

    // Editor
    override val trashedBanner = "This note is in Trash."
    override val archivedBanner = "Archived — out of your main list, still safe here."
    override val editorTitleHint = "Title"
    override val editorBodyHint = "Start writing…"
    override val editorBodyHintReadOnly = "No text in this note."
    override val editorChecklistHeader = "Checklist"
    override val checklistEmpty = "Empty"
    override val addItem = "Add item"
    override val turnIntoChecklist = "Turn this page into a checklist"
    override val listItemHint = "List item"
    override val removeListItem = "Remove list item"
    override val backToNotes = "Back to notes"
    override val pinNote = "Pin note"
    override val inTrash = "In Trash"
    override val moveToFolder = "Move to folder"
    override val currentFolder = "Current folder"
    override val noteActions = "Note actions"
    override val saving = "Saving…"
    override val savedOnDeviceStatus = "Saved on device"
    override val placeholderTitle = "Pick up where you left off"
    override val placeholderMessage = "Choose a page from the list, or start something new."
    override val checklistTip = "Tip: press Enter on a checklist item to add the next one."
    override val addBlockLabel = "Add a block"
    override val blockChecklist = "Checklist"
    override val blockBullets = "Bullets"
    override val blockNumbered = "Numbered"
    override val blockTable = "Table"
    override val editorBulletsHeader = "Bulleted list"
    override val editorNumberedHeader = "Numbered list"
    override val editorTableHeader = "Table"
    override val tableAddRow = "Row"
    override val tableAddColumn = "Column"
    override val tableRemoveRow = "Remove row"
    override val tableHeaderRow = "Header"
    override val tableTip = "The first row is the header row."
    override fun tableSummary(rows: Int, columns: Int): String {
        val rowText = if (rows == 1) "1 row" else "$rows rows"
        val columnText = if (columns == 1) "1 column" else "$columns columns"
        return "$rowText × $columnText"
    }
    override fun bulletsSummary(count: Int) =
        "$count ${if (count == 1) "bullet" else "bullets"}"
    override fun numberedSummary(count: Int) =
        "$count numbered ${if (count == 1) "item" else "items"}"

    // Dates & relative time
    override val justNow = "Just now"
    override fun minutesAgo(minutes: Long) = "$minutes min ago"
    override val yesterday = "Yesterday"
    override val shortDatePattern = "MMM d"
    override val fullDatePattern = "MMMM d, yyyy"
    override val clockPattern = "h:mm a"
    override val dateTimePattern = "MMMM d, yyyy 'at' h:mm a"
    override fun editedLine(formattedDateTime: String) = "Edited $formattedDateTime"
    override fun deletedLine(formattedDateTime: String) = "Deleted $formattedDateTime"

    // Onboarding
    override val onboardingTitle = "Welcome to Paper Notes"
    override val onboardingBody =
        "A calm notebook for lists, half-formed thoughts, " +
            "and the things you don't want to forget."
    override val onboardingWriteTitle = "Write it down"
    override val onboardingWriteDetail = "Notes autosave as you type."
    override val onboardingChecklistTitle = "Make a checklist"
    override val onboardingChecklistDetail = "Tick items off, or press Enter to add the next."
    override val onboardingOrganizeTitle = "Folders, archive & trash"
    override val onboardingOrganizeDetail = "Organize gently. Most actions can be undone."
    override val onboardingPrivateTitle = "Yours alone"
    override val onboardingPrivateDetail = "Saved on this device. No account, no network."
    override val onboardingStart = "Start writing"
    override val onboardingFooter =
        "A few sample notes are already tucked into your folders — " +
            "keep them, edit them, or clear them out."

    // Dialogs
    override val folderNameLabel = "Folder name"
    override val cancel = "Cancel"
    override val create = "Create"
    override val save = "Save"
    override fun deleteFolderTitle(name: String) = "Delete \"$name\"?"
    override val deleteFolderMessage =
        "Notes inside will move to All Notes. You can undo this right after."
    override val emptyTrashDialogTitle = "Empty Trash?"
    override fun emptyTrashDialogMessage(count: Int) =
        "$count ${if (count == 1) "note" else "notes"} in Trash will be removed from this device."
    override val emptyTrashConfirm = "Empty Trash"

    // Settings
    override val settingsTitle = "Settings"
    override val settingsSubtitle = "Appearance and language"
    override val closeSettings = "Close settings"
    override val appearanceSection = "Appearance"
    override val themeSystem = "System"
    override val themeLight = "Light"
    override val themeDark = "Dark"
    override val languageSection = "Language"
    override val languageHint = "Changes apply instantly."
    override val settingsStoredLocally = "Appearance and language are saved on this device."
    override val done = "Done"
    override val themePaletteSection = "Color theme"
    override val themePaletteHint = "Choose a palette for light and dark."
    override val fontSection = "Font"
    override val fontHint = "Used across the app."

    // Snackbar messages
    override val msgNoteArchived = "Note archived"
    override val undo = "Undo"
    override val msgNoteUnarchived = "Note moved back to All Notes"
    override val msgNoteTrashed = "Note moved to Trash"
    override val msgNoteRestored = "Note restored"
    override val msgNoteDeleted = "Note deleted"
    override val msgTrashEmptied = "Trash emptied"
    override fun msgMovedTo(destination: String) = "Moved to $destination"
    override fun msgFolderExists(name: String) = "A folder named \"$name\" already exists"
    override val msgFolderCreated = "Folder created"
    override fun msgFolderDeleted(name: String) = "\"$name\" deleted"

    // Share & export
    override val shareNote = "Share note"
    override val shareDialogTitle = "Share note"
    override val shareDialogSubtitle = "Pick a format for the share sheet."
    override val shareFormatPlainText = "Plain text"
    override val shareFormatPlainTextDetail = "Simple readable text for messages and email."
    override val shareFormatMarkdown = "Markdown"
    override val shareFormatMarkdownDetail = "Headings, lists, and bold labels for documents."
    override val shareFormatCsv = "Spreadsheet (CSV)"
    override val shareFormatCsvDetail = "Open in Google Sheets or Excel as a table."
    override val shareFormatHtml = "Web page (HTML)"
    override val shareFormatHtmlDetail = "A styled page that opens in any browser."
    override val shareFormatJson = "JSON"
    override val shareFormatJsonDetail = "Structured data for apps and backups."
    override val msgNothingToShare = "Write something first — there is nothing to share yet."
    override val msgShareFailed = "Could not open the share sheet. Please try again."
    override val exportUpdatedLabel = "Updated"
    override val exportFolderLabel = "Folder"
    override val exportTitleLabel = "Title"
    override val exportBodyLabel = "Body"
    override val exportItemLabel = "Item"
    override val exportDoneLabel = "Done"
}
