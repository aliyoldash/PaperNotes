package com.papernotes.ui.i18n

import java.util.Locale

object TurkishStrings : Strings {
    override val locale: Locale = Locale.forLanguageTag("tr")

    // Brand & sidebar
    override val appName = "Kağıt Notlar"
    override val appTagline = "Düşünmek için sakin bir yer"
    override val closeFolders = "Klasörleri kapat"
    override val library = "Kütüphane"
    override val allNotes = "Tüm Notlar"
    override val folders = "Klasörler"
    override val newFolder = "Yeni klasör"
    override val noFoldersHint = "Henüz klasör yok. İlgili notları gruplamak için bir tane oluşturun."
    override val other = "Diğer"
    override val archive = "Arşiv"
    override val trash = "Çöp Kutusu"
    override val savedOnDevice = "Bu cihazda kayıtlı"
    override fun activeNotesLine(count: Int) = "$count not · hesap gerekmez"
    override val renameFolder = "Klasörü yeniden adlandır"
    override val deleteFolder = "Klasörü sil"
    override fun optionsFor(folderName: String) = "$folderName seçenekleri"
    override val settings = "Ayarlar"

    // Collection headers
    override val allNotesSubtitle = "Her sayfa, tek bir yerde"
    override val archiveSubtitle = "Sonrası için saklananlar"
    override val trashSubtitle = "Silinen notlar burada bekler"
    override fun folderSubtitle(count: Int) = "$count not bu klasörde"
    override val folderFallbackTitle = "Klasör"

    // List
    override val openFolders = "Klasörleri aç"
    override val emptyTrash = "Çöp kutusunu boşalt"
    override val searchNotes = "Notlarda ara"
    override val clearSearch = "Aramayı temizle"
    override fun searchResults(count: Int, query: String) =
        "\"$query\" için $count sonuç"
    override val sortNotes = "Notları sırala"
    override val sortByUpdated = "Düzenleme tarihi"
    override val sortByCreated = "Oluşturma tarihi"
    override val sortByTitle = "Başlık"
    override val selected = "Seçili"
    override val pinnedSection = "Sabitlenenler"
    override val pinnedLabel = "Sabitlendi"
    override val notesSection = "Notlar"
    override val newNote = "Yeni not"
    override val untitledNote = "Yeni Not"
    override val noteOptions = "Not seçenekleri"
    override val restore = "Geri yükle"
    override val deleteForever = "Kalıcı olarak sil"
    override val unarchive = "Arşivden çıkar"
    override val archiveAction = "Arşivle"
    override val pinToTop = "Üste sabitle"
    override val unpinNote = "Sabitlemeyi kaldır"
    override val moveToTrash = "Çöp kutusuna taşı"
    override fun checklistProgress(done: Int, total: Int) = "$done / $total tamamlandı"

    // Empty states
    override val emptySearchTitle = "Not bulunamadı"
    override fun emptySearchMessage(query: String) =
        "\"$query\" ile eşleşen bir şey yok. Daha kısa bir kelime veya farklı bir yazım deneyin."
    override val emptyTrashTitle = "Çöp kutusu boş"
    override val emptyTrashMessage =
        "Sildiğiniz notlar, çöp kutusunu boşaltana kadar burada bekler."
    override val emptyArchiveTitle = "Arşivlenmiş not yok"
    override val emptyArchiveMessage =
        "Göz önünden kaldırmak istediğiniz ama tekrar lazım olabilecek notları buraya saklayın."
    override val emptyFolderTitle = "Yeni bir klasör"
    override fun emptyFolderMessage(folderName: String) =
        "\"$folderName\" ilk notunu bekliyor."
    override val writeNote = "Not yaz"
    override val emptyLibraryTitle = "Boş bir sayfa sizi bekliyor"
    override val emptyLibraryMessage =
        "Bir fikri yakalayın, liste yapın veya günü planlayın. Her şey bu cihazda kalır."
    override val createNote = "Not oluştur"

    // Editor
    override val trashedBanner = "Bu not çöp kutusunda."
    override val archivedBanner = "Arşivlendi — ana listenizin dışında, burada güvende."
    override val editorTitleHint = "Başlık"
    override val editorBodyHint = "Yazmaya başlayın…"
    override val editorBodyHintReadOnly = "Bu notta metin yok."
    override val editorChecklistHeader = "Kontrol listesi"
    override val checklistEmpty = "Boş"
    override val addItem = "Öğe ekle"
    override val turnIntoChecklist = "Bu sayfayı kontrol listesine dönüştür"
    override val listItemHint = "Liste öğesi"
    override val removeListItem = "Liste öğesini kaldır"
    override val backToNotes = "Notlara dön"
    override val pinNote = "Notu sabitle"
    override val inTrash = "Çöp kutusunda"
    override val moveToFolder = "Klasöre taşı"
    override val currentFolder = "Geçerli klasör"
    override val noteActions = "Not işlemleri"
    override val saving = "Kaydediliyor…"
    override val savedOnDeviceStatus = "Cihazda kaydedildi"
    override val placeholderTitle = "Kaldığınız yerden devam edin"
    override val placeholderMessage = "Listeden bir sayfa seçin veya yeni bir şey başlatın."
    override val checklistTip = "İpucu: Kontrol listesi öğesinde Enter'a basarak sonrakini ekleyin."

    // Dates & relative time
    override val justNow = "Az önce"
    override fun minutesAgo(minutes: Long) = "$minutes dk önce"
    override val yesterday = "Dün"
    override val shortDatePattern = "d MMM"
    override val fullDatePattern = "d MMMM yyyy"
    override val clockPattern = "HH:mm"
    override val dateTimePattern = "d MMMM yyyy HH:mm"
    override fun editedLine(formattedDateTime: String) = "Düzenlendi: $formattedDateTime"
    override fun deletedLine(formattedDateTime: String) = "Silindi: $formattedDateTime"

    // Onboarding
    override val onboardingTitle = "Kağıt Notlar'a hoş geldiniz"
    override val onboardingBody =
        "Listeler, yarım kalmış düşünceler ve unutmak istemediğiniz şeyler için sakin bir not defteri."
    override val onboardingWriteTitle = "Yazın"
    override val onboardingWriteDetail = "Notlar siz yazdıkça otomatik kaydedilir."
    override val onboardingChecklistTitle = "Kontrol listesi yapın"
    override val onboardingChecklistDetail = "Öğeleri işaretleyin veya sonrakini eklemek için Enter'a basın."
    override val onboardingOrganizeTitle = "Klasörler, arşiv ve çöp kutusu"
    override val onboardingOrganizeDetail = "Nazikçe düzenleyin. Çoğu işlem geri alınabilir."
    override val onboardingPrivateTitle = "Yalnızca sizin"
    override val onboardingPrivateDetail = "Bu cihazda kayıtlı. Hesap yok, ağ yok."
    override val onboardingStart = "Yazmaya başlayın"
    override val onboardingFooter =
        "Klasörlerinize birkaç örnek not zaten yerleştirildi — " +
            "onları tutabilir, düzenleyebilir veya temizleyebilirsiniz."

    // Dialogs
    override val folderNameLabel = "Klasör adı"
    override val cancel = "İptal"
    override val create = "Oluştur"
    override val save = "Kaydet"
    override fun deleteFolderTitle(name: String) = "\"$name\" silinsin mi?"
    override val deleteFolderMessage =
        "İçindeki notlar Tüm Notlar'a taşınır. Bu işlemi hemen ardından geri alabilirsiniz."
    override val emptyTrashDialogTitle = "Çöp kutusu boşaltılsın mı?"
    override fun emptyTrashDialogMessage(count: Int) =
        "Çöp kutusundaki $count not bu cihazdan kaldırılacak."
    override val emptyTrashConfirm = "Çöp kutusunu boşalt"

    // Settings
    override val settingsTitle = "Ayarlar"
    override val settingsSubtitle = "Görünüm ve dil"
    override val closeSettings = "Ayarları kapat"
    override val appearanceSection = "Görünüm"
    override val themeSystem = "Sistem"
    override val themeLight = "Açık"
    override val themeDark = "Koyu"
    override val languageSection = "Dil"
    override val languageHint = "Değişiklikler hemen uygulanır."
    override val settingsStoredLocally = "Görünüm ve dil bu cihazda saklanır."
    override val done = "Bitti"

    // Snackbar messages
    override val msgNoteArchived = "Not arşivlendi"
    override val undo = "Geri al"
    override val msgNoteUnarchived = "Not Tüm Notlar'a geri taşındı"
    override val msgNoteTrashed = "Not çöp kutusuna taşındı"
    override val msgNoteRestored = "Not geri yüklendi"
    override val msgNoteDeleted = "Not silindi"
    override val msgTrashEmptied = "Çöp kutusu boşaltıldı"
    override fun msgMovedTo(destination: String) = "$destination konumuna taşındı"
    override fun msgFolderExists(name: String) = "\"$name\" adlı bir klasör zaten var"
    override val msgFolderCreated = "Klasör oluşturuldu"
    override fun msgFolderDeleted(name: String) = "\"$name\" silindi"

    // Share & export
    override val shareNote = "Notu paylaş"
    override val shareDialogTitle = "Notu paylaş"
    override val shareDialogSubtitle = "Paylaşım menüsü için bir biçim seçin."
    override val shareFormatPlainText = "Düz metin"
    override val shareFormatPlainTextDetail = "Mesajlar ve e-posta için sade, okunabilir metin."
    override val shareFormatMarkdown = "Markdown"
    override val shareFormatMarkdownDetail = "Belgeler için başlıklar, listeler ve kalın etiketler."
    override val shareFormatCsv = "Tablo (CSV)"
    override val shareFormatCsvDetail = "Google E-Tablolar veya Excel'de tablo olarak açın."
    override val shareFormatHtml = "Web sayfası (HTML)"
    override val shareFormatHtmlDetail = "Her tarayıcıda açılan biçimlendirilmiş sayfa."
    override val shareFormatJson = "JSON"
    override val shareFormatJsonDetail = "Uygulamalar ve yedekler için yapılandırılmış veri."
    override val msgNothingToShare = "Önce bir şeyler yazın — henüz paylaşılacak bir şey yok."
    override val msgShareFailed = "Paylaşım menüsü açılamadı. Lütfen tekrar deneyin."
    override val exportUpdatedLabel = "Güncellendi"
    override val exportFolderLabel = "Klasör"
    override val exportTitleLabel = "Başlık"
    override val exportBodyLabel = "Metin"
    override val exportItemLabel = "Öğe"
    override val exportDoneLabel = "Tamamlandı"
}
