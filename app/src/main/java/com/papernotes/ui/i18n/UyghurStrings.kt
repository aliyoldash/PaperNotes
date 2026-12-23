package com.papernotes.ui.i18n

import java.util.Locale

object UyghurStrings : Strings {
    override val locale: Locale = Locale.forLanguageTag("ug")

    // Brand & sidebar
    override val appName = "قەغەز خاتىرىسى"
    override val appTagline = "ئويلىنىش ئۈچۈن تىنچ جاي"
    override val closeFolders = "قىسقۇچلارنى تاقاش"
    override val library = "كۈتۈپخانا"
    override val allNotes = "بارلىق ئەسكەرتىشلەر"
    override val folders = "قىسقۇچلار"
    override val newFolder = "يېڭى قىسقۇچ"
    override val noFoldersHint = "ھازىرچە قىسقۇچ يوق. مۇناسىۋەتلىك ئەسكەرتىشلەرنى گۇرۇپپىلاش ئۈچۈن بىرنى قۇرۇڭ."
    override val other = "باشقا"
    override val archive = "ئارخىپ"
    override val trash = "ئەخلەت ساندۇقى"
    override val savedOnDevice = "بۇ ئۈسكۈنىدە ساقلاندى"
    override fun activeNotesLine(count: Int) = "$count ئەسكەرتىش · ھېسابات كېرەك ئەمەس"
    override val renameFolder = "قىسقۇچنىڭ نامىنى ئۆزگەرتىش"
    override val deleteFolder = "قىسقۇچنى ئۆچۈرۈش"
    override fun optionsFor(folderName: String) = "$folderName تاللانمىلىرى"
    override val settings = "تەڭشەكلەر"

    // Collection headers
    override val allNotesSubtitle = "بارلىق بەتلەر بىر يەردە"
    override val archiveSubtitle = "كېيىن ئۈچۈن ساقلانغان"
    override val trashSubtitle = "ئۆچۈرۈلگەن ئەسكەرتىشلەر بۇ يەردە تۇرىدۇ"
    override fun folderSubtitle(count: Int) = "بۇ قىسقۇچتا $count ئەسكەرتىش"
    override val folderFallbackTitle = "قىسقۇچ"

    // List
    override val openFolders = "قىسقۇچلارنى ئېچىش"
    override val emptyTrash = "ئەخلەت ساندۇقىنى بوشىتىش"
    override val searchNotes = "ئەسكەرتىشلەردىن ئىزدەش"
    override val clearSearch = "ئىزدەشنى تازىلاش"
    override fun searchResults(count: Int, query: String) = "\"$query\" ئۈچۈن $count نەتىجە"
    override val sortNotes = "ئەسكەرتىشلەرنى تەرتىپلەش"
    override val sortByUpdated = "تەھرىرلەنگەن چېسلا"
    override val sortByCreated = "قۇرۇلغان چېسلا"
    override val sortByTitle = "ماۋزۇ"
    override val selected = "تاللانغان"
    override val pinnedSection = "قىستۇرۇلغانلار"
    override val pinnedLabel = "قىستۇرۇلغان"
    override val notesSection = "ئەسكەرتىشلەر"
    override val newNote = "يېڭى ئەسكەرتىش"
    override val untitledNote = "يېڭى ئەسكەرتىش"
    override val noteOptions = "ئەسكەرتىش تاللانمىلىرى"
    override val restore = "ئەسلىگە كەلتۈرۈش"
    override val deleteForever = "مەڭگۈلۈك ئۆچۈرۈش"
    override val unarchive = "ئارخىپتىن چىقىرىش"
    override val archiveAction = "ئارخىپلاش"
    override val pinToTop = "ئۈستىگە قىستۇرۇش"
    override val unpinNote = "قىستۇرۇشنى بىكار قىلىش"
    override val moveToTrash = "ئەخلەت ساندۇقىغا يۆتكەش"
    override fun checklistProgress(done: Int, total: Int) = "$done / $total تاماملاندى"

    // Empty states
    override val emptySearchTitle = "ئەسكەرتىش تېپىلمىدى"
    override fun emptySearchMessage(query: String) =
        "\"$query\" غا ماس كېلىدىغان نەرسە يوق. قىسقىراق سۆز ياكى باشقا ئىملانى سىناپ بېقىڭ."
    override val emptyTrashTitle = "ئەخلەت ساندۇقى قۇرۇق"
    override val emptyTrashMessage =
        "سىز ئۆچۈرگەن ئەسكەرتىشلەر ئەخلەت ساندۇقىنى بوشىتقىچە بۇ يەردە ساقلىنىدۇ."
    override val emptyArchiveTitle = "ئارخىپلانغان نەرسە يوق"
    override val emptyArchiveMessage =
        "كۆزدىن يىراق قويماقچى بولغان، ئەمما كېيىن كېرەك بولۇشى مۇمكىن ئەسكەرتىشلەرنى بۇ يەرگە ساقلاڭ."
    override val emptyFolderTitle = "يېڭى قىسقۇچ"
    override fun emptyFolderMessage(folderName: String) =
        "\"$folderName\" تۇنجى ئەسكەرتىشىنى كۈتمەكتە."
    override val writeNote = "ئەسكەرتىش يېزىش"
    override val emptyLibraryTitle = "بوش بەت سىزنى كۈتمەكتە"
    override val emptyLibraryMessage =
        "بىر ئىدىيەنى خاتىرىلەڭ، تىزىملىك تۈزۈڭ ياكى كۈننى پىلانلاڭ. ھەممىسى بۇ ئۈسكۈنىدە قېلىدۇ."
    override val createNote = "ئەسكەرتىش قۇرۇش"

    // Editor
    override val trashedBanner = "بۇ ئەسكەرتىش ئەخلەت ساندۇقىدا."
    override val archivedBanner = "ئارخىپلاندى — ئاساسىي تىزىملىكتىن چىقىرىلدى، ئەمما بۇ يەردە بىخەتەر."
    override val editorTitleHint = "ماۋزۇ"
    override val editorBodyHint = "يېزىشقا باشلاڭ…"
    override val editorBodyHintReadOnly = "بۇ ئەسكەرتىشتە تېكىست يوق."
    override val editorChecklistHeader = "تەكشۈرۈش تىزىملىكى"
    override val checklistEmpty = "بوش"
    override val addItem = "تۈر قوشۇش"
    override val turnIntoChecklist = "بۇ بەتنى تەكشۈرۈش تىزىملىكىگە ئايلاندۇرۇش"
    override val listItemHint = "تىزىملىك تۈرى"
    override val removeListItem = "تىزىملىك تۈرىنى ئۆچۈرۈش"
    override val backToNotes = "ئەسكەرتىشلەرگە قايتىش"
    override val pinNote = "ئەسكەرتىشنى قىستۇرۇش"
    override val inTrash = "ئەخلەت ساندۇقىدا"
    override val moveToFolder = "قىسقۇچقا يۆتكەش"
    override val currentFolder = "نۆۋەتتىكى قىسقۇچ"
    override val noteActions = "ئەسكەرتىش مەشغۇلاتلىرى"
    override val saving = "ساقلىنىۋاتىدۇ…"
    override val savedOnDeviceStatus = "ئۈسكۈنىدە ساقلاندى"
    override val placeholderTitle = "قالدۇرغان يېرىڭىزدىن داۋاملاشتۇرۇڭ"
    override val placeholderMessage = "تىزىملىكتىن بىر بەت تاللاڭ ياكى يېڭى نەرسە باشلاڭ."
    override val checklistTip = "كۆرسەتمە: تەكشۈرۈش تۈرىدە Enter نى بېسىپ كېيىنكىسىنى قوشۇڭ."

    // Dates & relative time
    override val justNow = "ھازىرلا"
    override fun minutesAgo(minutes: Long) = "$minutes مىنۇت ئىلگىرى"
    override val yesterday = "تۈنۈگۈن"
    override val shortDatePattern = "d MMM"
    override val fullDatePattern = "d MMMM yyyy"
    override val clockPattern = "HH:mm"
    override val dateTimePattern = "d MMMM yyyy HH:mm"
    override fun editedLine(formattedDateTime: String) = "تەھرىرلەنگەن ۋاقىت: $formattedDateTime"
    override fun deletedLine(formattedDateTime: String) = "ئۆچۈرۈلگەن ۋاقىت: $formattedDateTime"

    // Onboarding
    override val onboardingTitle = "قەغەز خاتىرىسىگە خوش كەلدىڭىز"
    override val onboardingBody =
        "تىزىملىكلەر، چالا پىكىرلەر ۋە ئۇنتۇغۇڭىز كەلمەيدىغان ئىشلار ئۈچۈن تىنچ خاتىرە دەپتەرى."
    override val onboardingWriteTitle = "يېزىۋېلىڭ"
    override val onboardingWriteDetail = "ئەسكەرتىشلەر يازغاندا ئاپتوماتىك ساقلىنىدۇ."
    override val onboardingChecklistTitle = "تەكشۈرۈش تىزىملىكى قۇرۇڭ"
    override val onboardingChecklistDetail = "تۈرلەرنى بەلگىلەڭ ياكى كېيىنكىسىنى قوشۇش ئۈچۈن Enter نى بېسىڭ."
    override val onboardingOrganizeTitle = "قىسقۇچلار، ئارخىپ ۋە ئەخلەت ساندۇقى"
    override val onboardingOrganizeDetail = "ئاستا-ئاستا تەرتىپلەڭ. كۆپ مەشغۇلاتلارنى يېنىۋالغىلى بولىدۇ."
    override val onboardingPrivateTitle = "پەقەت سىزگىلا"
    override val onboardingPrivateDetail = "بۇ ئۈسكۈنىدە ساقلانغان. ھېسابات يوق، تور يوق."
    override val onboardingStart = "يېزىشقا باشلاڭ"
    override val onboardingFooter =
        "بىر قانچە ئۈلگە ئەسكەرتىش ئاللىقاچان قىسقۇچلىرىڭىزغا قويۇلغان — ساقلىسىڭىزمۇ، تەھرىرلىسىڭىزمۇ ياكى تازىلىسىڭىزمۇ بولىدۇ."

    // Dialogs
    override val folderNameLabel = "قىسقۇچ نامى"
    override val cancel = "بىكار قىلىش"
    override val create = "قۇرۇش"
    override val save = "ساقلاش"
    override fun deleteFolderTitle(name: String) = "\"$name\" ئۆچۈرۈلسۇنمۇ؟"
    override val deleteFolderMessage =
        "ئىچىدىكى ئەسكەرتىشلەر بارلىق ئەسكەرتىشلەرگە يۆتكىلىدۇ. بۇ مەشغۇلاتنى دەرھال يېنىۋالغىلى بولىدۇ."
    override val emptyTrashDialogTitle = "ئەخلەت ساندۇقى بوشىتىلسۇنمۇ؟"
    override fun emptyTrashDialogMessage(count: Int) =
        "ئەخلەت ساندۇقىدىكى $count ئەسكەرتىش بۇ ئۈسكۈنىدىن ئۆچۈرۈلىدۇ."
    override val emptyTrashConfirm = "ئەخلەت ساندۇقىنى بوشىتىش"

    // Settings
    override val settingsTitle = "تەڭشەكلەر"
    override val settingsSubtitle = "كۆرۈنۈش ۋە تىل"
    override val closeSettings = "تەڭشەكلەرنى تاقاش"
    override val appearanceSection = "كۆرۈنۈش"
    override val themeSystem = "سىستېما"
    override val themeLight = "يورۇق"
    override val themeDark = "قاراڭغۇ"
    override val languageSection = "تىل"
    override val languageHint = "ئۆزگىرىشلەر دەرھال قوللىنىلىدۇ."
    override val settingsStoredLocally = "كۆرۈنۈش ۋە تىل بۇ ئۈسكۈنىدە ساقلىنىدۇ."
    override val done = "تامام"

    // Snackbar messages
    override val msgNoteArchived = "ئەسكەرتىش ئارخىپلاندى"
    override val undo = "يېنىۋېلىش"
    override val msgNoteUnarchived = "ئەسكەرتىش بارلىق ئەسكەرتىشلەرگە قايتۇرۇلدى"
    override val msgNoteTrashed = "ئەسكەرتىش ئەخلەت ساندۇقىغا يۆتكەلدى"
    override val msgNoteRestored = "ئەسكەرتىش ئەسلىگە كەلتۈرۈلدى"
    override val msgNoteDeleted = "ئەسكەرتىش ئۆچۈرۈلدى"
    override val msgTrashEmptied = "ئەخلەت ساندۇقى بوشىتىلدى"
    override fun msgMovedTo(destination: String) = "$destination غا يۆتكەلدى"
    override fun msgFolderExists(name: String) = "\"$name\" ناملىق قىسقۇچ ئاللىقاچان بار"
    override val msgFolderCreated = "قىسقۇچ قۇرۇلدى"
    override fun msgFolderDeleted(name: String) = "\"$name\" ئۆچۈرۈلدى"

    // Share & export
    override val shareNote = "ئەسكەرتىشنى ھەمبەھىرلەش"
    override val shareDialogTitle = "ئەسكەرتىشنى ھەمبەھىرلەش"
    override val shareDialogSubtitle = "ھەمبەھىرلەش تىزىملىكى ئۈچۈن بىر فورمات تاللاڭ."
    override val shareFormatPlainText = "ئاددىي تېكىست"
    override val shareFormatPlainTextDetail = "ئۇچۇر ۋە ئېلخەت ئۈچۈن ئاددىي ئوقۇشقا بولىدىغان تېكىست."
    override val shareFormatMarkdown = "Markdown"
    override val shareFormatMarkdownDetail = "ھۆججەتلەر ئۈچۈن ماۋزۇ، تىزىملىك ۋە قېلىن بەلگىلەر."
    override val shareFormatCsv = "جەدۋەل (CSV)"
    override val shareFormatCsvDetail = "Google Sheets ياكى Excel دا جەدۋەل سۈپىتىدە ئېچىڭ."
    override val shareFormatHtml = "تور بېتى (HTML)"
    override val shareFormatHtmlDetail = "ھەر قانداق توركۆرگۈدە ئېچىلىدىغان بېزەلگەن بەت."
    override val shareFormatJson = "JSON"
    override val shareFormatJsonDetail = "ئەپلەر ۋە زاپاس ئۈچۈن قۇرۇلمىلىق ئۇچۇر."
    override val msgNothingToShare = "ئالدى بىلەن بىر نەرسە يېزىڭ — تېخى ھەمبەھىرلەيدىغان نەرسە يوق."
    override val msgShareFailed = "ھەمبەھىرلەش تىزىملىكىنى ئېچىلمىدى. قايتا سىناپ بېقىڭ."
    override val exportUpdatedLabel = "يېڭىلانغان"
    override val exportFolderLabel = "قىسقۇچ"
    override val exportTitleLabel = "ماۋزۇ"
    override val exportBodyLabel = "مەزمۇن"
    override val exportItemLabel = "تۈر"
    override val exportDoneLabel = "تامام"
}
