package com.papernotes.ui.i18n

import java.util.Locale

object FrenchStrings : Strings {
    override val locale: Locale = Locale.forLanguageTag("fr")

    // Brand & sidebar
    override val appName = "Notes papier"
    override val appTagline = "Un endroit calme pour réfléchir"
    override val closeFolders = "Fermer les dossiers"
    override val library = "Bibliothèque"
    override val allNotes = "Toutes les notes"
    override val folders = "Dossiers"
    override val newFolder = "Nouveau dossier"
    override val noFoldersHint = "Aucun dossier pour l’instant. Créez-en un pour regrouper des notes liées."
    override val other = "Autre"
    override val archive = "Archives"
    override val trash = "Corbeille"
    override val savedOnDevice = "Enregistré sur cet appareil"
    override fun activeNotesLine(count: Int) =
        "$count ${if (count == 1) "note" else "notes"} · aucun compte requis"
    override val renameFolder = "Renommer le dossier"
    override val deleteFolder = "Supprimer le dossier"
    override fun optionsFor(folderName: String) = "Options pour $folderName"
    override val settings = "Paramètres"

    // Collection headers
    override val allNotesSubtitle = "Chaque page, au même endroit"
    override val archiveSubtitle = "Mis de côté pour plus tard"
    override val trashSubtitle = "Les notes supprimées restent ici"
    override fun folderSubtitle(count: Int) =
        "$count ${if (count == 1) "note" else "notes"} dans ce dossier"
    override val folderFallbackTitle = "Dossier"

    // List
    override val openFolders = "Ouvrir les dossiers"
    override val emptyTrash = "Vider la corbeille"
    override val searchNotes = "Rechercher dans les notes"
    override val clearSearch = "Effacer la recherche"
    override fun searchResults(count: Int, query: String) =
        "$count ${if (count == 1) "résultat" else "résultats"} pour « $query »"
    override val sortNotes = "Trier les notes"
    override val sortByUpdated = "Date de modification"
    override val sortByCreated = "Date de création"
    override val sortByTitle = "Titre"
    override val selected = "Sélectionné"
    override val pinnedSection = "Épinglées"
    override val pinnedLabel = "Épinglée"
    override val notesSection = "Notes"
    override val newNote = "Nouvelle note"
    override val untitledNote = "Nouvelle note"
    override val noteOptions = "Options de la note"
    override val restore = "Restaurer"
    override val deleteForever = "Supprimer définitivement"
    override val unarchive = "Désarchiver"
    override val archiveAction = "Archiver"
    override val pinToTop = "Épingler en haut"
    override val unpinNote = "Désépingler la note"
    override val moveToTrash = "Mettre à la corbeille"
    override fun checklistProgress(done: Int, total: Int) = "$done sur $total terminés"

    // Empty states
    override val emptySearchTitle = "Aucune note trouvée"
    override fun emptySearchMessage(query: String) =
        "Rien ne correspond à « $query ». Essayez un mot plus court ou une autre orthographe."
    override val emptyTrashTitle = "La corbeille est vide"
    override val emptyTrashMessage =
        "Les notes supprimées attendent ici jusqu’à ce que vous vidiez la corbeille."
    override val emptyArchiveTitle = "Rien d’archivé"
    override val emptyArchiveMessage =
        "Mettez de côté les notes encombrantes dont vous pourriez encore avoir besoin."
    override val emptyFolderTitle = "Un nouveau dossier"
    override fun emptyFolderMessage(folderName: String) =
        "« $folderName » attend sa première note."
    override val writeNote = "Écrire une note"
    override val emptyLibraryTitle = "Une page blanche vous attend"
    override val emptyLibraryMessage =
        "Capturez une idée, faites une liste ou planifiez la journée. Tout reste sur cet appareil."
    override val createNote = "Créer une note"

    // Editor
    override val trashedBanner = "Cette note est dans la corbeille."
    override val archivedBanner = "Archivée — hors de la liste principale, toujours en sécurité ici."
    override val editorTitleHint = "Titre"
    override val editorBodyHint = "Commencez à écrire…"
    override val editorBodyHintReadOnly = "Aucun texte dans cette note."
    override val editorChecklistHeader = "Liste de contrôle"
    override val checklistEmpty = "Vide"
    override val addItem = "Ajouter un élément"
    override val turnIntoChecklist = "Transformer cette page en liste de contrôle"
    override val listItemHint = "Élément de liste"
    override val removeListItem = "Retirer l’élément"
    override val backToNotes = "Retour aux notes"
    override val pinNote = "Épingler la note"
    override val inTrash = "Dans la corbeille"
    override val moveToFolder = "Déplacer vers un dossier"
    override val currentFolder = "Dossier actuel"
    override val noteActions = "Actions de la note"
    override val saving = "Enregistrement…"
    override val savedOnDeviceStatus = "Enregistré sur l’appareil"
    override val placeholderTitle = "Reprenez là où vous en étiez"
    override val placeholderMessage =
        "Choisissez une page dans la liste ou commencez quelque chose de nouveau."
    override val checklistTip =
        "Astuce : appuyez sur Entrée dans un élément pour ajouter le suivant."
    override val addBlockLabel = "Ajouter un bloc"
    override val blockChecklist = "Liste de contrôle"
    override val blockBullets = "Puces"
    override val blockNumbered = "Numérotation"
    override val blockTable = "Tableau"
    override val editorBulletsHeader = "Liste à puces"
    override val editorNumberedHeader = "Liste numérotée"
    override val editorTableHeader = "Tableau"
    override val tableAddRow = "Ligne"
    override val tableAddColumn = "Colonne"
    override val tableRemoveRow = "Supprimer la ligne"
    override val tableHeaderRow = "En-tête"
    override val tableTip = "La première ligne est l’en-tête."
    override fun tableSummary(rows: Int, columns: Int) = "Tableau $rows × $columns"
    override fun bulletsSummary(count: Int) = "$count puces"
    override fun numberedSummary(count: Int) = "$count éléments numérotés"

    // Dates & relative time
    override val justNow = "À l’instant"
    override fun minutesAgo(minutes: Long) = "il y a $minutes min"
    override val yesterday = "Hier"
    override val shortDatePattern = "d MMM"
    override val fullDatePattern = "d MMMM yyyy"
    override val clockPattern = "HH:mm"
    override val dateTimePattern = "d MMMM yyyy HH:mm"
    override fun editedLine(formattedDateTime: String) = "Modifié le $formattedDateTime"
    override fun deletedLine(formattedDateTime: String) = "Supprimé le $formattedDateTime"

    // Onboarding
    override val onboardingTitle = "Bienvenue dans Notes papier"
    override val onboardingBody =
        "Un carnet calme pour les listes, les idées encore floues et ce que vous ne voulez pas oublier."
    override val onboardingWriteTitle = "Écrivez-le"
    override val onboardingWriteDetail = "Les notes s’enregistrent automatiquement pendant la saisie."
    override val onboardingChecklistTitle = "Créez une liste de contrôle"
    override val onboardingChecklistDetail =
        "Cochez les éléments ou appuyez sur Entrée pour ajouter le suivant."
    override val onboardingOrganizeTitle = "Dossiers, archives et corbeille"
    override val onboardingOrganizeDetail =
        "Rangez en douceur. La plupart des actions sont annulables."
    override val onboardingPrivateTitle = "Rien qu’à vous"
    override val onboardingPrivateDetail = "Enregistré sur cet appareil. Aucun compte, aucun réseau."
    override val onboardingStart = "Commencer à écrire"
    override val onboardingFooter =
        "Quelques notes d’exemple sont déjà dans vos dossiers — gardez-les, modifiez-les ou supprimez-les."

    // Dialogs
    override val folderNameLabel = "Nom du dossier"
    override val cancel = "Annuler"
    override val create = "Créer"
    override val save = "Enregistrer"
    override fun deleteFolderTitle(name: String) = "Supprimer « $name » ?"
    override val deleteFolderMessage =
        "Les notes qu’il contient iront dans Toutes les notes. Vous pouvez annuler juste après."
    override val emptyTrashDialogTitle = "Vider la corbeille ?"
    override fun emptyTrashDialogMessage(count: Int) =
        "$count ${if (count == 1) "note" else "notes"} dans la corbeille " +
            "${if (count == 1) "sera supprimée" else "seront supprimées"} de cet appareil."
    override val emptyTrashConfirm = "Vider la corbeille"

    // Settings
    override val settingsTitle = "Paramètres"
    override val settingsSubtitle = "Apparence et langue"
    override val closeSettings = "Fermer les paramètres"
    override val appearanceSection = "Apparence"
    override val themeSystem = "Système"
    override val themeLight = "Clair"
    override val themeDark = "Sombre"
    override val languageSection = "Langue"
    override val languageHint = "Les changements s’appliquent immédiatement."
    override val settingsStoredLocally = "L’apparence et la langue sont enregistrées sur cet appareil."
    override val done = "Terminé"
    override val themePaletteSection = "Thème de couleurs"
    override val themePaletteHint = "Choisissez une palette pour les modes clair et sombre."
    override val fontSection = "Police"
    override val fontHint = "Utilisée dans toute l’application."

    // Snackbar messages
    override val msgNoteArchived = "Note archivée"
    override val undo = "Annuler"
    override val msgNoteUnarchived = "Note renvoyée dans Toutes les notes"
    override val msgNoteTrashed = "Note mise à la corbeille"
    override val msgNoteRestored = "Note restaurée"
    override val msgNoteDeleted = "Note supprimée"
    override val msgTrashEmptied = "Corbeille vidée"
    override fun msgMovedTo(destination: String) = "Déplacé vers $destination"
    override fun msgFolderExists(name: String) = "Un dossier nommé « $name » existe déjà"
    override val msgFolderCreated = "Dossier créé"
    override fun msgFolderDeleted(name: String) = "« $name » supprimé"

    // Share & export
    override val shareNote = "Partager la note"
    override val shareDialogTitle = "Partager la note"
    override val shareDialogSubtitle = "Choisissez un format pour le menu de partage."
    override val shareFormatPlainText = "Texte brut"
    override val shareFormatPlainTextDetail = "Texte simple et lisible pour les messages et les e-mails."
    override val shareFormatMarkdown = "Markdown"
    override val shareFormatMarkdownDetail = "Titres, listes et libellés en gras pour les documents."
    override val shareFormatCsv = "Tableur (CSV)"
    override val shareFormatCsvDetail = "À ouvrir dans Google Sheets ou Excel sous forme de tableau."
    override val shareFormatHtml = "Page web (HTML)"
    override val shareFormatHtmlDetail =
        "Page mise en forme qui s’ouvre dans n’importe quel navigateur."
    override val shareFormatJson = "JSON"
    override val shareFormatJsonDetail = "Données structurées pour les applications et sauvegardes."
    override val msgNothingToShare = "Écrivez d’abord quelque chose — il n’y a encore rien à partager."
    override val msgShareFailed = "Impossible d’ouvrir le menu de partage. Veuillez réessayer."
    override val exportUpdatedLabel = "Modifié"
    override val exportFolderLabel = "Dossier"
    override val exportTitleLabel = "Titre"
    override val exportBodyLabel = "Texte"
    override val exportItemLabel = "Élément"
    override val exportDoneLabel = "Terminé"
}
