package com.papernotes.ui.i18n

import com.papernotes.data.Folder
import com.papernotes.data.Note
import com.papernotes.data.NoteCollection
import com.papernotes.data.NotesData
import com.papernotes.data.settings.AppLanguage
import com.papernotes.data.settings.ThemeMode
import com.papernotes.ui.NotesUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalizationTest {

    @Test
    fun `stringsFor returns the catalog for each language`() {
        assertSame(EnglishStrings, stringsFor(AppLanguage.English))
        assertSame(TurkishStrings, stringsFor(AppLanguage.Turkish))
        assertSame(ArabicStrings, stringsFor(AppLanguage.Arabic))
        assertSame(UyghurStrings, stringsFor(AppLanguage.Uyghur))
        assertSame(JapaneseStrings, stringsFor(AppLanguage.Japanese))
        assertSame(RussianStrings, stringsFor(AppLanguage.Russian))
        assertSame(FrenchStrings, stringsFor(AppLanguage.French))
        assertSame(SpanishStrings, stringsFor(AppLanguage.Spanish))
        assertEquals("en", EnglishStrings.locale.language)
        assertEquals("tr", TurkishStrings.locale.language)
        assertEquals("ar", ArabicStrings.locale.language)
        assertEquals("ug", UyghurStrings.locale.language)
        assertEquals("ja", JapaneseStrings.locale.language)
        assertEquals("ru", RussianStrings.locale.language)
        assertEquals("fr", FrenchStrings.locale.language)
        assertEquals("es", SpanishStrings.locale.language)
    }

    /** Every static property plus parameterized helpers with sample arguments. */
    private fun allStrings(s: Strings): List<Pair<String, String>> = listOf(
        "appName" to s.appName,
        "appTagline" to s.appTagline,
        "closeFolders" to s.closeFolders,
        "library" to s.library,
        "allNotes" to s.allNotes,
        "folders" to s.folders,
        "newFolder" to s.newFolder,
        "noFoldersHint" to s.noFoldersHint,
        "other" to s.other,
        "archive" to s.archive,
        "trash" to s.trash,
        "savedOnDevice" to s.savedOnDevice,
        "activeNotesLine(0)" to s.activeNotesLine(0),
        "activeNotesLine(1)" to s.activeNotesLine(1),
        "activeNotesLine(3)" to s.activeNotesLine(3),
        "renameFolder" to s.renameFolder,
        "deleteFolder" to s.deleteFolder,
        "optionsFor" to s.optionsFor("Work"),
        "settings" to s.settings,
        "allNotesSubtitle" to s.allNotesSubtitle,
        "archiveSubtitle" to s.archiveSubtitle,
        "trashSubtitle" to s.trashSubtitle,
        "folderSubtitle(1)" to s.folderSubtitle(1),
        "folderSubtitle(2)" to s.folderSubtitle(2),
        "folderFallbackTitle" to s.folderFallbackTitle,
        "openFolders" to s.openFolders,
        "emptyTrash" to s.emptyTrash,
        "searchNotes" to s.searchNotes,
        "clearSearch" to s.clearSearch,
        "searchResults(1)" to s.searchResults(1, "plan"),
        "searchResults(2)" to s.searchResults(2, "plan"),
        "sortNotes" to s.sortNotes,
        "sortByUpdated" to s.sortByUpdated,
        "sortByCreated" to s.sortByCreated,
        "sortByTitle" to s.sortByTitle,
        "selected" to s.selected,
        "pinnedSection" to s.pinnedSection,
        "pinnedLabel" to s.pinnedLabel,
        "notesSection" to s.notesSection,
        "newNote" to s.newNote,
        "untitledNote" to s.untitledNote,
        "noteOptions" to s.noteOptions,
        "restore" to s.restore,
        "deleteForever" to s.deleteForever,
        "unarchive" to s.unarchive,
        "archiveAction" to s.archiveAction,
        "pinToTop" to s.pinToTop,
        "unpinNote" to s.unpinNote,
        "moveToTrash" to s.moveToTrash,
        "checklistProgress(0, 0)" to s.checklistProgress(0, 0),
        "checklistProgress(1, 3)" to s.checklistProgress(1, 3),
        "emptySearchTitle" to s.emptySearchTitle,
        "emptySearchMessage" to s.emptySearchMessage("plan"),
        "emptyTrashTitle" to s.emptyTrashTitle,
        "emptyTrashMessage" to s.emptyTrashMessage,
        "emptyArchiveTitle" to s.emptyArchiveTitle,
        "emptyArchiveMessage" to s.emptyArchiveMessage,
        "emptyFolderTitle" to s.emptyFolderTitle,
        "emptyFolderMessage" to s.emptyFolderMessage("Work"),
        "writeNote" to s.writeNote,
        "emptyLibraryTitle" to s.emptyLibraryTitle,
        "emptyLibraryMessage" to s.emptyLibraryMessage,
        "createNote" to s.createNote,
        "trashedBanner" to s.trashedBanner,
        "archivedBanner" to s.archivedBanner,
        "editorTitleHint" to s.editorTitleHint,
        "editorBodyHint" to s.editorBodyHint,
        "editorBodyHintReadOnly" to s.editorBodyHintReadOnly,
        "editorChecklistHeader" to s.editorChecklistHeader,
        "checklistEmpty" to s.checklistEmpty,
        "addItem" to s.addItem,
        "turnIntoChecklist" to s.turnIntoChecklist,
        "listItemHint" to s.listItemHint,
        "removeListItem" to s.removeListItem,
        "backToNotes" to s.backToNotes,
        "pinNote" to s.pinNote,
        "inTrash" to s.inTrash,
        "moveToFolder" to s.moveToFolder,
        "currentFolder" to s.currentFolder,
        "noteActions" to s.noteActions,
        "saving" to s.saving,
        "savedOnDeviceStatus" to s.savedOnDeviceStatus,
        "placeholderTitle" to s.placeholderTitle,
        "placeholderMessage" to s.placeholderMessage,
        "checklistTip" to s.checklistTip,
        "addBlockLabel" to s.addBlockLabel,
        "blockChecklist" to s.blockChecklist,
        "blockBullets" to s.blockBullets,
        "blockNumbered" to s.blockNumbered,
        "blockTable" to s.blockTable,
        "editorBulletsHeader" to s.editorBulletsHeader,
        "editorNumberedHeader" to s.editorNumberedHeader,
        "editorTableHeader" to s.editorTableHeader,
        "tableAddRow" to s.tableAddRow,
        "tableAddColumn" to s.tableAddColumn,
        "tableRemoveRow" to s.tableRemoveRow,
        "tableHeaderRow" to s.tableHeaderRow,
        "tableTip" to s.tableTip,
        "tableSummary(1, 1)" to s.tableSummary(1, 1),
        "tableSummary(3, 4)" to s.tableSummary(3, 4),
        "bulletsSummary(1)" to s.bulletsSummary(1),
        "bulletsSummary(4)" to s.bulletsSummary(4),
        "numberedSummary(1)" to s.numberedSummary(1),
        "numberedSummary(4)" to s.numberedSummary(4),
        "justNow" to s.justNow,
        "minutesAgo" to s.minutesAgo(5),
        "yesterday" to s.yesterday,
        "shortDatePattern" to s.shortDatePattern,
        "fullDatePattern" to s.fullDatePattern,
        "clockPattern" to s.clockPattern,
        "dateTimePattern" to s.dateTimePattern,
        "editedLine" to s.editedLine("21 Dec 2026"),
        "deletedLine" to s.deletedLine("21 Dec 2026"),
        "onboardingTitle" to s.onboardingTitle,
        "onboardingBody" to s.onboardingBody,
        "onboardingWriteTitle" to s.onboardingWriteTitle,
        "onboardingWriteDetail" to s.onboardingWriteDetail,
        "onboardingChecklistTitle" to s.onboardingChecklistTitle,
        "onboardingChecklistDetail" to s.onboardingChecklistDetail,
        "onboardingOrganizeTitle" to s.onboardingOrganizeTitle,
        "onboardingOrganizeDetail" to s.onboardingOrganizeDetail,
        "onboardingPrivateTitle" to s.onboardingPrivateTitle,
        "onboardingPrivateDetail" to s.onboardingPrivateDetail,
        "onboardingStart" to s.onboardingStart,
        "onboardingFooter" to s.onboardingFooter,
        "folderNameLabel" to s.folderNameLabel,
        "cancel" to s.cancel,
        "create" to s.create,
        "save" to s.save,
        "deleteFolderTitle" to s.deleteFolderTitle("Work"),
        "deleteFolderMessage" to s.deleteFolderMessage,
        "emptyTrashDialogTitle" to s.emptyTrashDialogTitle,
        "emptyTrashDialogMessage(1)" to s.emptyTrashDialogMessage(1),
        "emptyTrashDialogMessage(2)" to s.emptyTrashDialogMessage(2),
        "emptyTrashConfirm" to s.emptyTrashConfirm,
        "settingsTitle" to s.settingsTitle,
        "settingsSubtitle" to s.settingsSubtitle,
        "closeSettings" to s.closeSettings,
        "appearanceSection" to s.appearanceSection,
        "themeSystem" to s.themeSystem,
        "themeLight" to s.themeLight,
        "themeDark" to s.themeDark,
        "themePaletteSection" to s.themePaletteSection,
        "themePaletteHint" to s.themePaletteHint,
        "fontSection" to s.fontSection,
        "fontHint" to s.fontHint,
        "languageSection" to s.languageSection,
        "languageHint" to s.languageHint,
        "settingsStoredLocally" to s.settingsStoredLocally,
        "done" to s.done,
        "msgNoteArchived" to s.msgNoteArchived,
        "undo" to s.undo,
        "msgNoteUnarchived" to s.msgNoteUnarchived,
        "msgNoteTrashed" to s.msgNoteTrashed,
        "msgNoteRestored" to s.msgNoteRestored,
        "msgNoteDeleted" to s.msgNoteDeleted,
        "msgTrashEmptied" to s.msgTrashEmptied,
        "msgMovedTo" to s.msgMovedTo("Work"),
        "msgFolderExists" to s.msgFolderExists("Work"),
        "msgFolderCreated" to s.msgFolderCreated,
        "msgFolderDeleted" to s.msgFolderDeleted("Work"),
        "shareNote" to s.shareNote,
        "shareDialogTitle" to s.shareDialogTitle,
        "shareDialogSubtitle" to s.shareDialogSubtitle,
        "shareFormatPlainText" to s.shareFormatPlainText,
        "shareFormatPlainTextDetail" to s.shareFormatPlainTextDetail,
        "shareFormatMarkdown" to s.shareFormatMarkdown,
        "shareFormatMarkdownDetail" to s.shareFormatMarkdownDetail,
        "shareFormatCsv" to s.shareFormatCsv,
        "shareFormatCsvDetail" to s.shareFormatCsvDetail,
        "shareFormatHtml" to s.shareFormatHtml,
        "shareFormatHtmlDetail" to s.shareFormatHtmlDetail,
        "shareFormatJson" to s.shareFormatJson,
        "shareFormatJsonDetail" to s.shareFormatJsonDetail,
        "msgNothingToShare" to s.msgNothingToShare,
        "msgShareFailed" to s.msgShareFailed,
        "exportUpdatedLabel" to s.exportUpdatedLabel,
        "exportFolderLabel" to s.exportFolderLabel,
        "exportTitleLabel" to s.exportTitleLabel,
        "exportBodyLabel" to s.exportBodyLabel,
        "exportItemLabel" to s.exportItemLabel,
        "exportDoneLabel" to s.exportDoneLabel,
        "tagsSection" to s.tagsSection,
        "tagSubtitle(1)" to s.tagSubtitle(1),
        "tagSubtitle(3)" to s.tagSubtitle(3),
        "sortByManual" to s.sortByManual,
        "templateDialogTitle" to s.templateDialogTitle,
        "templateDialogSubtitle" to s.templateDialogSubtitle,
        "templateBlank" to s.templateBlank,
        "templateMeeting" to s.templateMeeting,
        "templateShopping" to s.templateShopping,
        "templateJournal" to s.templateJournal,
        "templateProject" to s.templateProject,
        "duplicateNote" to s.duplicateNote,
        "copySuffix" to s.copySuffix,
        "moveUp" to s.moveUp,
        "moveDown" to s.moveDown,
        "reorderDrag" to s.reorderDrag,
        "formatHeading" to s.formatHeading,
        "formatBold" to s.formatBold,
        "formatItalic" to s.formatItalic,
        "formatStrike" to s.formatStrike,
        "undoAction" to s.undoAction,
        "redoAction" to s.redoAction,
        "addImage" to s.addImage,
        "imagesHeader" to s.imagesHeader,
        "imageCaptionHint" to s.imageCaptionHint,
        "removeImage" to s.removeImage,
        "imagePreviewUnavailable" to s.imagePreviewUnavailable,
        "imageSummary(1)" to s.imageSummary(1),
        "imageSummary(4)" to s.imageSummary(4),
        "addTag" to s.addTag,
        "tagNameLabel" to s.tagNameLabel,
        "removeTag" to s.removeTag,
        "reminder" to s.reminder,
        "setReminder" to s.setReminder,
        "clearReminder" to s.clearReminder,
        "reminderInOneHour" to s.reminderInOneHour,
        "reminderInThreeHours" to s.reminderInThreeHours,
        "reminderTomorrow" to s.reminderTomorrow,
        "reminderNextWeek" to s.reminderNextWeek,
        "placeholderShortcut" to s.placeholderShortcut,
        "tableRemoveColumn" to s.tableRemoveColumn,
        "tableColumnLabel(0)" to s.tableColumnLabel(0),
        "textSizeSection" to s.textSizeSection,
        "textSizeSmall" to s.textSizeSmall,
        "textSizeDefault" to s.textSizeDefault,
        "textSizeLarge" to s.textSizeLarge,
        "textSizeExtraLarge" to s.textSizeExtraLarge,
        "textSizeHint" to s.textSizeHint,
        "backupSection" to s.backupSection,
        "exportBackup" to s.exportBackup,
        "importBackup" to s.importBackup,
        "backupHint" to s.backupHint,
        "msgNoteDuplicated" to s.msgNoteDuplicated,
        "msgReminderSet" to s.msgReminderSet,
        "msgReminderCleared" to s.msgReminderCleared,
        "msgBackupImported" to s.msgBackupImported,
        "msgBackupFailed" to s.msgBackupFailed,
        "msgBackupExportFailed" to s.msgBackupExportFailed,
    )

    @Test
    fun `no catalog entry is blank`() {
        AppLanguage.entries.forEach { language ->
            val strings = stringsFor(language)
            val blanks = allStrings(strings).filter { (_, value) -> value.isBlank() }.map { it.first }
            assertTrue("${language.tag} has blank entries: $blanks", blanks.isEmpty())
        }
    }

    @Test
    fun `Turkish catalog actually translates the interface`() {
        val en = allStrings(EnglishStrings).toMap()
        val tr = allStrings(TurkishStrings).toMap()
        assertEquals(en.keys, tr.keys)
        val untranslated = en.keys.filter { key ->
            key != "appName" &&
                key != "shareFormatMarkdown" &&
                key != "shareFormatJson" &&
                en[key] == tr[key]
        }
        // Brand and standard format names may legitimately match; nothing else should fall back to English copy.
        assertTrue("Entries left in English: $untranslated", untranslated.isEmpty())
    }

    @Test
    fun `key interface labels differ between English and Turkish`() {
        assertEquals("Settings", EnglishStrings.settingsTitle)
        assertEquals("Ayarlar", TurkishStrings.settingsTitle)
        assertEquals("Appearance", EnglishStrings.appearanceSection)
        assertEquals("Görünüm", TurkishStrings.appearanceSection)
        assertEquals("Language", EnglishStrings.languageSection)
        assertEquals("Dil", TurkishStrings.languageSection)
        assertEquals("System", EnglishStrings.themeSystem)
        assertEquals("Sistem", TurkishStrings.themeSystem)
        assertEquals("Light", EnglishStrings.themeLight)
        assertEquals("Açık", TurkishStrings.themeLight)
        assertEquals("Dark", EnglishStrings.themeDark)
        assertEquals("Koyu", TurkishStrings.themeDark)
        assertEquals("All Notes", EnglishStrings.allNotes)
        assertEquals("Tüm Notlar", TurkishStrings.allNotes)
        assertEquals("Search notes", EnglishStrings.searchNotes)
        assertEquals("Notlarda ara", TurkishStrings.searchNotes)
    }

    @Test
    fun `pluralization is natural in both languages`() {
        assertEquals("1 note · no account needed", EnglishStrings.activeNotesLine(1))
        assertEquals("3 notes · no account needed", EnglishStrings.activeNotesLine(3))
        assertEquals("1 result for \"x\"", EnglishStrings.searchResults(1, "x"))
        assertEquals("2 results for \"x\"", EnglishStrings.searchResults(2, "x"))
        assertEquals("3 notes in this folder", EnglishStrings.folderSubtitle(3))
        assertEquals("1 note in Trash will be removed from this device.", EnglishStrings.emptyTrashDialogMessage(1))
        assertEquals("2 notes in Trash will be removed from this device.", EnglishStrings.emptyTrashDialogMessage(2))

        assertEquals("1 not · hesap gerekmez", TurkishStrings.activeNotesLine(1))
        assertEquals("3 not · hesap gerekmez", TurkishStrings.activeNotesLine(3))
        assertEquals("\"x\" için 1 sonuç", TurkishStrings.searchResults(1, "x"))
        assertEquals("\"x\" için 2 sonuç", TurkishStrings.searchResults(2, "x"))
        assertEquals("1 not bu klasörde", TurkishStrings.folderSubtitle(1))
        assertEquals("Çöp kutusundaki 1 not bu cihazdan kaldırılacak.", TurkishStrings.emptyTrashDialogMessage(1))
        assertEquals("Çöp kutusundaki 4 not bu cihazdan kaldırılacak.", TurkishStrings.emptyTrashDialogMessage(4))
    }

    @Test
    fun `parameterized copy includes user text`() {
        assertTrue(EnglishStrings.emptySearchMessage("qwerty").contains("qwerty"))
        assertTrue(TurkishStrings.emptySearchMessage("qwerty").contains("qwerty"))
        assertTrue(EnglishStrings.emptyFolderMessage("Work").contains("Work"))
        assertTrue(TurkishStrings.emptyFolderMessage("Work").contains("Work"))
        assertTrue(EnglishStrings.deleteFolderTitle("Work").contains("Work"))
        assertTrue(TurkishStrings.deleteFolderTitle("Work").contains("Work"))
        assertTrue(EnglishStrings.msgFolderDeleted("Work").contains("Work"))
        assertTrue(TurkishStrings.msgFolderExists("Work").contains("Work"))
    }

    @Test
    fun `theme mode labels resolve in the selected language`() {
        assertEquals("System", EnglishStrings.themeModeLabel(ThemeMode.System))
        assertEquals("Light", EnglishStrings.themeModeLabel(ThemeMode.Light))
        assertEquals("Dark", EnglishStrings.themeModeLabel(ThemeMode.Dark))
        assertEquals("Sistem", TurkishStrings.themeModeLabel(ThemeMode.System))
        assertEquals("Açık", TurkishStrings.themeModeLabel(ThemeMode.Light))
        assertEquals("Koyu", TurkishStrings.themeModeLabel(ThemeMode.Dark))
    }

    @Test
    fun `collection titles and subtitles localize including folder names`() {
        val data = NotesData(
            notes = listOf(
                Note(id = "a", title = "A", folderId = "f1", createdAt = 1, updatedAt = 1),
            ),
            folders = listOf(Folder("f1", "Work", 1)),
        )
        val all = NotesUiState(data = data, collection = NoteCollection.All)
        assertEquals("All Notes", all.collectionTitle(EnglishStrings))
        assertEquals("Tüm Notlar", all.collectionTitle(TurkishStrings))
        assertEquals("Every page, in one place", all.collectionSubtitle(EnglishStrings))
        assertEquals("Her sayfa, tek bir yerde", all.collectionSubtitle(TurkishStrings))

        val archive = NotesUiState(data = data, collection = NoteCollection.Archive)
        assertEquals("Archive", archive.collectionTitle(EnglishStrings))
        assertEquals("Arşiv", archive.collectionTitle(TurkishStrings))

        val trash = NotesUiState(data = data, collection = NoteCollection.Trash)
        assertEquals("Trash", trash.collectionTitle(EnglishStrings))
        assertEquals("Çöp Kutusu", trash.collectionTitle(TurkishStrings))

        val folder = NotesUiState(data = data, collection = NoteCollection.InFolder("f1"))
        assertEquals("Work", folder.collectionTitle(EnglishStrings))
        assertEquals("1 note in this folder", folder.collectionSubtitle(EnglishStrings))
        assertEquals("1 not bu klasörde", folder.collectionSubtitle(TurkishStrings))

        val missingFolder = NotesUiState(data = data, collection = NoteCollection.InFolder("missing"))
        assertEquals("Folder", missingFolder.collectionTitle(EnglishStrings))
        assertEquals("Klasör", missingFolder.collectionTitle(TurkishStrings))
    }

    @Test
    fun `view model messages resolve through the active catalog`() {
        assertEquals("Note archived", NotesMessage.NoteArchived.resolve(EnglishStrings))
        assertEquals("Not arşivlendi", NotesMessage.NoteArchived.resolve(TurkishStrings))
        assertEquals("Undo", NotesMessage.Undo.resolve(EnglishStrings))
        assertEquals("Geri al", NotesMessage.Undo.resolve(TurkishStrings))
        assertEquals("Moved to All Notes", NotesMessage.MovedTo(null).resolve(EnglishStrings))
        assertEquals("Tüm Notlar konumuna taşındı", NotesMessage.MovedTo(null).resolve(TurkishStrings))
        assertEquals("Moved to Work", NotesMessage.MovedTo("Work").resolve(EnglishStrings))
        assertEquals("Work konumuna taşındı", NotesMessage.MovedTo("Work").resolve(TurkishStrings))
        assertEquals(
            "A folder named \"Work\" already exists",
            NotesMessage.FolderExists("Work").resolve(EnglishStrings),
        )
        assertEquals(
            "\"Work\" adlı bir klasör zaten var",
            NotesMessage.FolderExists("Work").resolve(TurkishStrings),
        )
        assertEquals("\"Work\" deleted", NotesMessage.FolderDeleted("Work").resolve(EnglishStrings))
        assertEquals("\"Work\" silindi", NotesMessage.FolderDeleted("Work").resolve(TurkishStrings))
        assertEquals("Note duplicated", NotesMessage.NoteDuplicated.resolve(EnglishStrings))
        assertEquals("Not çoğaltıldı", NotesMessage.NoteDuplicated.resolve(TurkishStrings))
        assertEquals("Reminder set", NotesMessage.ReminderSet.resolve(EnglishStrings))
        assertEquals("Hatırlatıcı kuruldu", NotesMessage.ReminderSet.resolve(TurkishStrings))
        assertEquals("Reminder cleared", NotesMessage.ReminderCleared.resolve(EnglishStrings))
        assertEquals("Hatırlatıcı kaldırıldı", NotesMessage.ReminderCleared.resolve(TurkishStrings))
        assertEquals("Backup imported", NotesMessage.BackupImported.resolve(EnglishStrings))
        assertEquals("Yedek içe aktarıldı", NotesMessage.BackupImported.resolve(TurkishStrings))
        assertEquals("Could not import backup", NotesMessage.BackupFailed.resolve(EnglishStrings))
        assertEquals("Yedek içe aktarılamadı", NotesMessage.BackupFailed.resolve(TurkishStrings))
        assertEquals("Could not export backup", NotesMessage.BackupExportFailed.resolve(EnglishStrings))
        assertEquals("Yedek dışa aktarılamadı", NotesMessage.BackupExportFailed.resolve(TurkishStrings))
    }

    @Test
    fun `every bundled catalog translates the core interface`() {
        val en = allStrings(EnglishStrings).toMap()
        val coreKeys = listOf(
            "settings",
            "allNotes",
            "searchNotes",
            "newNote",
            "settingsTitle",
            "appearanceSection",
            "languageSection",
            "themeSystem",
            "themeLight",
            "themeDark",
            "themePaletteSection",
            "fontSection",
            "editorTableHeader",
            "addBlockLabel",
            "shareNote",
            "shareFormatCsv",
            "tagsSection",
            "templateDialogTitle",
            "imagesHeader",
            "reminder",
            "textSizeSection",
            "backupSection",
            "duplicateNote",
        )
        AppLanguage.entries.filter { it != AppLanguage.English }.forEach { language ->
            val catalog = allStrings(stringsFor(language)).toMap()
            assertEquals("Key set mismatch for ${language.tag}", en.keys, catalog.keys)
            val untranslated = coreKeys.filter { key ->
                catalog[key] == en[key] && !(language == AppLanguage.French && key == "imagesHeader")
            }
            assertTrue(
                "${language.tag} left core entries in English: $untranslated",
                untranslated.isEmpty(),
            )
        }
    }

    @Test
    fun `right-to-left languages are marked correctly`() {
        assertTrue(ArabicStrings.isRtl)
        assertTrue(UyghurStrings.isRtl)
        assertTrue(AppLanguage.Arabic.isRtl)
        assertTrue(AppLanguage.Uyghur.isRtl)
        listOf(
            AppLanguage.English,
            AppLanguage.Turkish,
            AppLanguage.Japanese,
            AppLanguage.Russian,
            AppLanguage.French,
            AppLanguage.Spanish,
        ).forEach { language ->
            assertFalse(language.tag, language.isRtl)
            assertFalse(language.tag, stringsFor(language).isRtl)
        }
    }

    @Test
    fun `English and Turkish catalogs are distinct objects`() {
        assertNotEquals(EnglishStrings.locale, TurkishStrings.locale)
        assertFalse(EnglishStrings.settingsTitle == TurkishStrings.settingsTitle)
    }
}
