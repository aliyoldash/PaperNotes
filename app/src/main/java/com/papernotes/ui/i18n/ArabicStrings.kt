package com.papernotes.ui.i18n

import java.util.Locale

object ArabicStrings : Strings {
    override val locale: Locale = Locale.forLanguageTag("ar")

    // Brand & sidebar
    override val appName = "ملاحظات ورقية"
    override val appTagline = "مكان هادئ للتفكير"
    override val closeFolders = "إغلاق المجلدات"
    override val library = "المكتبة"
    override val allNotes = "كل الملاحظات"
    override val folders = "المجلدات"
    override val newFolder = "مجلد جديد"
    override val noFoldersHint = "لا توجد مجلدات بعد. أنشئ مجلدًا لتجميع الملاحظات المرتبطة."
    override val other = "أخرى"
    override val archive = "الأرشيف"
    override val trash = "المهملات"
    override val savedOnDevice = "محفوظ على هذا الجهاز"
    override fun activeNotesLine(count: Int) = "$count ملاحظة · بلا حساب"
    override val renameFolder = "إعادة تسمية المجلد"
    override val deleteFolder = "حذف المجلد"
    override fun optionsFor(folderName: String) = "خيارات $folderName"
    override val settings = "الإعدادات"

    // Collection headers
    override val allNotesSubtitle = "كل الصفحات في مكان واحد"
    override val archiveSubtitle = "محفوظة لوقت لاحق"
    override val trashSubtitle = "تبقى الملاحظات المحذوفة هنا"
    override fun folderSubtitle(count: Int) = "$count ملاحظة في هذا المجلد"
    override val folderFallbackTitle = "مجلد"

    // List
    override val openFolders = "فتح المجلدات"
    override val emptyTrash = "إفراغ المهملات"
    override val searchNotes = "البحث في الملاحظات"
    override val clearSearch = "مسح البحث"
    override fun searchResults(count: Int, query: String): String {
        val results = if (count == 1) "نتيجة واحدة" else "$count نتيجة"
        return "$results لـ \"$query\""
    }
    override val sortNotes = "ترتيب الملاحظات"
    override val sortByUpdated = "تاريخ التعديل"
    override val sortByCreated = "تاريخ الإنشاء"
    override val sortByTitle = "العنوان"
    override val selected = "محدد"
    override val pinnedSection = "المثبتة"
    override val pinnedLabel = "مثبتة"
    override val notesSection = "الملاحظات"
    override val newNote = "ملاحظة جديدة"
    override val untitledNote = "ملاحظة جديدة"
    override val noteOptions = "خيارات الملاحظة"
    override val restore = "استعادة"
    override val deleteForever = "حذف نهائي"
    override val unarchive = "إلغاء الأرشفة"
    override val archiveAction = "أرشفة"
    override val pinToTop = "تثبيت في الأعلى"
    override val unpinNote = "إلغاء التثبيت"
    override val moveToTrash = "نقل إلى المهملات"
    override fun checklistProgress(done: Int, total: Int) = "$done من $total مكتمل"

    // Empty states
    override val emptySearchTitle = "لا توجد ملاحظات"
    override fun emptySearchMessage(query: String) =
        "لا شيء يطابق \"$query\". جرّب كلمة أقصر أو تهجئة مختلفة."
    override val emptyTrashTitle = "المهملات فارغة"
    override val emptyTrashMessage =
        "ستنتظر الملاحظات التي تحذفها هنا حتى تفرغ المهملات."
    override val emptyArchiveTitle = "لا يوجد شيء مؤرشف"
    override val emptyArchiveMessage =
        "احفظ الملاحظات التي تريد إبعادها عن الطريق لكن قد تحتاجها لاحقًا."
    override val emptyFolderTitle = "مجلد جديد"
    override fun emptyFolderMessage(folderName: String) =
        "\"$folderName\" جاهز لملاحظته الأولى."
    override val writeNote = "اكتب ملاحظة"
    override val emptyLibraryTitle = "صفحة فارغة تنتظرك"
    override val emptyLibraryMessage =
        "دوّن فكرة، أنشئ قائمة، أو خطط ليومك. يبقى كل شيء على هذا الجهاز."
    override val createNote = "إنشاء ملاحظة"

    // Editor
    override val trashedBanner = "هذه الملاحظة في المهملات."
    override val archivedBanner = "مؤرشفة — خارج قائمتك الرئيسية، وما زالت آمنة هنا."
    override val editorTitleHint = "العنوان"
    override val editorBodyHint = "ابدأ الكتابة…"
    override val editorBodyHintReadOnly = "لا يوجد نص في هذه الملاحظة."
    override val editorChecklistHeader = "قائمة المهام"
    override val checklistEmpty = "فارغة"
    override val addItem = "إضافة عنصر"
    override val turnIntoChecklist = "تحويل هذه الصفحة إلى قائمة مهام"
    override val listItemHint = "عنصر القائمة"
    override val removeListItem = "إزالة عنصر القائمة"
    override val backToNotes = "العودة إلى الملاحظات"
    override val pinNote = "تثبيت الملاحظة"
    override val inTrash = "في المهملات"
    override val moveToFolder = "نقل إلى مجلد"
    override val currentFolder = "المجلد الحالي"
    override val noteActions = "إجراءات الملاحظة"
    override val saving = "جارٍ الحفظ…"
    override val savedOnDeviceStatus = "محفوظ على الجهاز"
    override val placeholderTitle = "أكمل من حيث توقفت"
    override val placeholderMessage = "اختر صفحة من القائمة، أو ابدأ شيئًا جديدًا."
    override val checklistTip = "تلميح: اضغط Enter في عنصر القائمة لإضافة العنصر التالي."

    // Dates & relative time
    override val justNow = "الآن"
    override fun minutesAgo(minutes: Long) = "قبل $minutes دقيقة"
    override val yesterday = "أمس"
    override val shortDatePattern = "d MMM"
    override val fullDatePattern = "d MMMM yyyy"
    override val clockPattern = "h:mm a"
    override val dateTimePattern = "d MMMM yyyy h:mm a"
    override fun editedLine(formattedDateTime: String) = "عُدّلت $formattedDateTime"
    override fun deletedLine(formattedDateTime: String) = "حُذفت $formattedDateTime"

    // Onboarding
    override val onboardingTitle = "مرحبًا بك في ملاحظات ورقية"
    override val onboardingBody =
        "دفتر هادئ للقوائم والأفكار الناقصة والأشياء التي لا تريد نسيانها."
    override val onboardingWriteTitle = "دوّنها"
    override val onboardingWriteDetail = "تُحفظ الملاحظات تلقائيًا أثناء الكتابة."
    override val onboardingChecklistTitle = "أنشئ قائمة مهام"
    override val onboardingChecklistDetail = "ضع علامة على العناصر، أو اضغط Enter لإضافة التالي."
    override val onboardingOrganizeTitle = "المجلدات والأرشيف والمهملات"
    override val onboardingOrganizeDetail = "نظّم بهدوء. يمكن التراجع عن معظم الإجراءات."
    override val onboardingPrivateTitle = "لك وحدك"
    override val onboardingPrivateDetail = "محفوظة على هذا الجهاز. بلا حساب ولا شبكة."
    override val onboardingStart = "ابدأ الكتابة"
    override val onboardingFooter =
        "بعض الملاحظات النموذجية موجودة بالفعل في مجلداتك — احتفظ بها أو عدّلها أو احذفها."

    // Dialogs
    override val folderNameLabel = "اسم المجلد"
    override val cancel = "إلغاء"
    override val create = "إنشاء"
    override val save = "حفظ"
    override fun deleteFolderTitle(name: String) = "حذف \"$name\"؟"
    override val deleteFolderMessage =
        "ستُنقل الملاحظات بداخله إلى كل الملاحظات. يمكنك التراجع عن ذلك بعد ذلك مباشرة."
    override val emptyTrashDialogTitle = "إفراغ المهملات؟"
    override fun emptyTrashDialogMessage(count: Int) =
        "ستُزال $count ملاحظة من المهملات من هذا الجهاز."
    override val emptyTrashConfirm = "إفراغ المهملات"

    // Settings
    override val settingsTitle = "الإعدادات"
    override val settingsSubtitle = "المظهر واللغة"
    override val closeSettings = "إغلاق الإعدادات"
    override val appearanceSection = "المظهر"
    override val themeSystem = "النظام"
    override val themeLight = "فاتح"
    override val themeDark = "داكن"
    override val languageSection = "اللغة"
    override val languageHint = "تُطبّق التغييرات فورًا."
    override val settingsStoredLocally = "يُحفظ المظهر واللغة على هذا الجهاز."
    override val done = "تم"

    // Snackbar messages
    override val msgNoteArchived = "تمت أرشفة الملاحظة"
    override val undo = "تراجع"
    override val msgNoteUnarchived = "أُعيدت الملاحظة إلى كل الملاحظات"
    override val msgNoteTrashed = "نُقلت الملاحظة إلى المهملات"
    override val msgNoteRestored = "تمت استعادة الملاحظة"
    override val msgNoteDeleted = "حُذفت الملاحظة"
    override val msgTrashEmptied = "أُفرغت المهملات"
    override fun msgMovedTo(destination: String) = "نُقلت إلى $destination"
    override fun msgFolderExists(name: String) = "يوجد مجلد باسم \"$name\" بالفعل"
    override val msgFolderCreated = "تم إنشاء المجلد"
    override fun msgFolderDeleted(name: String) = "تم حذف \"$name\""

    // Share & export
    override val shareNote = "مشاركة الملاحظة"
    override val shareDialogTitle = "مشاركة الملاحظة"
    override val shareDialogSubtitle = "اختر تنسيقًا لقائمة المشاركة."
    override val shareFormatPlainText = "نص عادي"
    override val shareFormatPlainTextDetail = "نص بسيط وقابل للقراءة للرسائل والبريد."
    override val shareFormatMarkdown = "Markdown"
    override val shareFormatMarkdownDetail = "عناوين وقوائم وتسميات عريضة للمستندات."
    override val shareFormatCsv = "جدول (CSV)"
    override val shareFormatCsvDetail = "افتحه في Google Sheets أو Excel كجدول."
    override val shareFormatHtml = "صفحة ويب (HTML)"
    override val shareFormatHtmlDetail = "صفحة منسقة تُفتح في أي متصفح."
    override val shareFormatJson = "JSON"
    override val shareFormatJsonDetail = "بيانات منظمة للتطبيقات والنسخ الاحتياطية."
    override val msgNothingToShare = "اكتب شيئًا أولًا — لا يوجد ما يمكن مشاركته بعد."
    override val msgShareFailed = "تعذّر فتح قائمة المشاركة. يرجى المحاولة مرة أخرى."
    override val exportUpdatedLabel = "تم التحديث"
    override val exportFolderLabel = "المجلد"
    override val exportTitleLabel = "العنوان"
    override val exportBodyLabel = "النص"
    override val exportItemLabel = "العنصر"
    override val exportDoneLabel = "تم"
}
