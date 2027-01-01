package com.papernotes.ui.i18n

import androidx.compose.runtime.staticCompositionLocalOf
import com.papernotes.data.settings.AppLanguage
import java.util.Locale

/**
 * Every piece of user-facing UI copy lives in this typed catalog.
 *
 * A typed interface gives us compile-time completeness for each language: the
 * Kotlin compiler rejects a translation that forgets a string, which is stronger
 * than XML resources silently falling back to English. Catalogs are plain
 * Kotlin objects with no Android or network dependencies, so switching language
 * just swaps the value provided through [LocalStrings] and the whole UI updates
 * immediately without recreating the activity or touching saved notes.
 */
interface Strings {
    val locale: Locale

    // Brand & sidebar
    val appName: String
    val appTagline: String
    val closeFolders: String
    val library: String
    val allNotes: String
    val folders: String
    val newFolder: String
    val noFoldersHint: String
    val other: String
    val archive: String
    val trash: String
    val savedOnDevice: String
    fun activeNotesLine(count: Int): String
    val renameFolder: String
    val deleteFolder: String
    fun optionsFor(folderName: String): String
    val settings: String

    // Collection headers
    val allNotesSubtitle: String
    val archiveSubtitle: String
    val trashSubtitle: String
    fun folderSubtitle(count: Int): String
    val folderFallbackTitle: String

    // List
    val openFolders: String
    val emptyTrash: String
    val searchNotes: String
    val clearSearch: String
    fun searchResults(count: Int, query: String): String
    val sortNotes: String
    val sortByUpdated: String
    val sortByCreated: String
    val sortByTitle: String
    val selected: String
    val pinnedSection: String
    val pinnedLabel: String
    val notesSection: String
    val newNote: String
    val untitledNote: String
    val noteOptions: String
    val restore: String
    val deleteForever: String
    val unarchive: String
    val archiveAction: String
    val pinToTop: String
    val unpinNote: String
    val moveToTrash: String
    fun checklistProgress(done: Int, total: Int): String

    // Empty states
    val emptySearchTitle: String
    fun emptySearchMessage(query: String): String
    val emptyTrashTitle: String
    val emptyTrashMessage: String
    val emptyArchiveTitle: String
    val emptyArchiveMessage: String
    val emptyFolderTitle: String
    fun emptyFolderMessage(folderName: String): String
    val writeNote: String
    val emptyLibraryTitle: String
    val emptyLibraryMessage: String
    val createNote: String

    // Editor
    val trashedBanner: String
    val archivedBanner: String
    val editorTitleHint: String
    val editorBodyHint: String
    val editorBodyHintReadOnly: String
    val editorChecklistHeader: String
    val checklistEmpty: String
    val addItem: String
    val turnIntoChecklist: String
    val listItemHint: String
    val removeListItem: String
    val backToNotes: String
    val pinNote: String
    val inTrash: String
    val moveToFolder: String
    val currentFolder: String
    val noteActions: String
    val saving: String
    val savedOnDeviceStatus: String
    val placeholderTitle: String
    val placeholderMessage: String
    val checklistTip: String
    val addBlockLabel: String
    val blockChecklist: String
    val blockBullets: String
    val blockNumbered: String
    val blockTable: String
    val editorBulletsHeader: String
    val editorNumberedHeader: String
    val editorTableHeader: String
    val tableAddRow: String
    val tableAddColumn: String
    val tableRemoveRow: String
    val tableHeaderRow: String
    val tableTip: String
    fun tableSummary(rows: Int, columns: Int): String
    fun bulletsSummary(count: Int): String
    fun numberedSummary(count: Int): String

    // Dates & relative time
    val justNow: String
    fun minutesAgo(minutes: Long): String
    val yesterday: String
    val shortDatePattern: String
    val fullDatePattern: String
    val clockPattern: String
    val dateTimePattern: String
    fun editedLine(formattedDateTime: String): String
    fun deletedLine(formattedDateTime: String): String

    // Onboarding
    val onboardingTitle: String
    val onboardingBody: String
    val onboardingWriteTitle: String
    val onboardingWriteDetail: String
    val onboardingChecklistTitle: String
    val onboardingChecklistDetail: String
    val onboardingOrganizeTitle: String
    val onboardingOrganizeDetail: String
    val onboardingPrivateTitle: String
    val onboardingPrivateDetail: String
    val onboardingStart: String
    val onboardingFooter: String

    // Dialogs
    val folderNameLabel: String
    val cancel: String
    val create: String
    val save: String
    fun deleteFolderTitle(name: String): String
    val deleteFolderMessage: String
    val emptyTrashDialogTitle: String
    fun emptyTrashDialogMessage(count: Int): String
    val emptyTrashConfirm: String

    // Settings
    val settingsTitle: String
    val settingsSubtitle: String
    val closeSettings: String
    val appearanceSection: String
    val themeSystem: String
    val themeLight: String
    val themeDark: String
    val languageSection: String
    val languageHint: String
    val themePaletteSection: String
    val themePaletteHint: String
    val fontSection: String
    val fontHint: String
    val settingsStoredLocally: String
    val done: String

    // Snackbar messages
    val msgNoteArchived: String
    val undo: String
    val msgNoteUnarchived: String
    val msgNoteTrashed: String
    val msgNoteRestored: String
    val msgNoteDeleted: String
    val msgTrashEmptied: String
    fun msgMovedTo(destination: String): String
    fun msgFolderExists(name: String): String
    val msgFolderCreated: String
    fun msgFolderDeleted(name: String): String

    // Share & export
    val shareNote: String
    val shareDialogTitle: String
    val shareDialogSubtitle: String
    val shareFormatPlainText: String
    val shareFormatPlainTextDetail: String
    val shareFormatMarkdown: String
    val shareFormatMarkdownDetail: String
    val shareFormatCsv: String
    val shareFormatCsvDetail: String
    val shareFormatHtml: String
    val shareFormatHtmlDetail: String
    val shareFormatJson: String
    val shareFormatJsonDetail: String
    val msgNothingToShare: String
    val msgShareFailed: String
    val exportUpdatedLabel: String
    val exportFolderLabel: String
    val exportTitleLabel: String
    val exportBodyLabel: String
    val exportItemLabel: String
    val exportDoneLabel: String

    // Tags, templates & reordering
    val tagsSection: String
    fun tagSubtitle(count: Int): String
    val sortByManual: String
    val templateDialogTitle: String
    val templateDialogSubtitle: String
    val templateBlank: String
    val templateMeeting: String
    val templateShopping: String
    val templateJournal: String
    val templateProject: String
    val duplicateNote: String
    val copySuffix: String
    val moveUp: String
    val moveDown: String
    val reorderDrag: String

    // Editor: formatting, images, tags, reminders, tables
    val formatHeading: String
    val formatBold: String
    val formatItalic: String
    val formatStrike: String
    val undoAction: String
    val redoAction: String
    val addImage: String
    val attachmentSection: String
    val addFile: String
    val addAttachment: String
    val voiceNote: String
    val stopRecording: String
    val recordingAudio: String
    val formatTools: String
    val commandPalette: String
    val commandPaletteHint: String
    val actionSearch: String
    val actionFolders: String
    val actionCommands: String
    val annotationHint: String
    val imagesHeader: String
    val imageCaptionHint: String
    val removeImage: String
    val imagePreviewUnavailable: String
    fun imageSummary(count: Int): String
    val addTag: String
    val tagNameLabel: String
    val removeTag: String
    val reminder: String
    val setReminder: String
    val clearReminder: String
    val reminderInOneHour: String
    val reminderInThreeHours: String
    val reminderTomorrow: String
    val reminderNextWeek: String
    val placeholderShortcut: String
    val tableRemoveColumn: String
    fun tableColumnLabel(index: Int): String

    // Settings & backup
    val textSizeSection: String
    val textSizeSmall: String
    val textSizeDefault: String
    val textSizeLarge: String
    val textSizeExtraLarge: String
    val textSizeHint: String
    val backupSection: String
    val exportBackup: String
    val importBackup: String
    val backupHint: String

    // Extra snackbar messages
    val msgNoteDuplicated: String
    val msgReminderSet: String
    val msgReminderCleared: String
    val msgBackupImported: String
    val msgBackupFailed: String
    val msgBackupExportFailed: String

    val isRtl: Boolean
        get() = locale.language in setOf("ar", "ug")
}

val LocalStrings = staticCompositionLocalOf<Strings> { EnglishStrings }

fun stringsFor(language: AppLanguage): Strings = when (language) {
    AppLanguage.English -> EnglishStrings
    AppLanguage.Turkish -> TurkishStrings
    AppLanguage.Arabic -> ArabicStrings
    AppLanguage.Uyghur -> UyghurStrings
    AppLanguage.Japanese -> JapaneseStrings
    AppLanguage.Russian -> RussianStrings
    AppLanguage.French -> FrenchStrings
    AppLanguage.Spanish -> SpanishStrings
}
