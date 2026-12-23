package com.papernotes.ui.i18n

import java.util.Locale

object SpanishStrings : Strings {
    override val locale: Locale = Locale.forLanguageTag("es")

    // Brand & sidebar
    override val appName = "Notas de papel"
    override val appTagline = "Un lugar tranquilo para pensar"
    override val closeFolders = "Cerrar carpetas"
    override val library = "Biblioteca"
    override val allNotes = "Todas las notas"
    override val folders = "Carpetas"
    override val newFolder = "Nueva carpeta"
    override val noFoldersHint = "Aún no hay carpetas. Crea una para agrupar notas relacionadas."
    override val other = "Otro"
    override val archive = "Archivo"
    override val trash = "Papelera"
    override val savedOnDevice = "Guardado en este dispositivo"
    override fun activeNotesLine(count: Int) =
        "$count ${if (count == 1) "nota" else "notas"} · sin cuenta"
    override val renameFolder = "Cambiar nombre de carpeta"
    override val deleteFolder = "Eliminar carpeta"
    override fun optionsFor(folderName: String) = "Opciones para $folderName"
    override val settings = "Ajustes"

    // Collection headers
    override val allNotesSubtitle = "Todas las páginas en un solo lugar"
    override val archiveSubtitle = "Guardado para más tarde"
    override val trashSubtitle = "Las notas borradas esperan aquí"
    override fun folderSubtitle(count: Int) =
        "$count ${if (count == 1) "nota" else "notas"} en esta carpeta"
    override val folderFallbackTitle = "Carpeta"

    // List
    override val openFolders = "Abrir carpetas"
    override val emptyTrash = "Vaciar papelera"
    override val searchNotes = "Buscar notas"
    override val clearSearch = "Borrar búsqueda"
    override fun searchResults(count: Int, query: String) =
        "$count ${if (count == 1) "resultado" else "resultados"} para \"$query\""
    override val sortNotes = "Ordenar notas"
    override val sortByUpdated = "Fecha de edición"
    override val sortByCreated = "Fecha de creación"
    override val sortByTitle = "Título"
    override val selected = "Seleccionado"
    override val pinnedSection = "Fijadas"
    override val pinnedLabel = "Fijada"
    override val notesSection = "Notas"
    override val newNote = "Nueva nota"
    override val untitledNote = "Nueva nota"
    override val noteOptions = "Opciones de la nota"
    override val restore = "Restaurar"
    override val deleteForever = "Eliminar para siempre"
    override val unarchive = "Quitar del archivo"
    override val archiveAction = "Archivar"
    override val pinToTop = "Fijar arriba"
    override val unpinNote = "Desanclar nota"
    override val moveToTrash = "Mover a la papelera"
    override fun checklistProgress(done: Int, total: Int) = "$done de $total completados"

    // Empty states
    override val emptySearchTitle = "No se encontraron notas"
    override fun emptySearchMessage(query: String) =
        "Nada coincide con \"$query\". Prueba una palabra más corta u otra ortografía."
    override val emptyTrashTitle = "La papelera está vacía"
    override val emptyTrashMessage =
        "Las notas que elimines esperarán aquí hasta que vacíes la papelera."
    override val emptyArchiveTitle = "Nada archivado"
    override val emptyArchiveMessage =
        "Guarda aquí notas que quieras apartar pero puedas necesitar de nuevo."
    override val emptyFolderTitle = "Una carpeta nueva"
    override fun emptyFolderMessage(folderName: String) =
        "\"$folderName\" espera su primera nota."
    override val writeNote = "Escribir una nota"
    override val emptyLibraryTitle = "Te espera una página en blanco"
    override val emptyLibraryMessage =
        "Captura una idea, crea una lista o planifica el día. Todo se queda en este dispositivo."
    override val createNote = "Crear una nota"

    // Editor
    override val trashedBanner = "Esta nota está en la papelera."
    override val archivedBanner = "Archivada: fuera de la lista principal, pero a salvo aquí."
    override val editorTitleHint = "Título"
    override val editorBodyHint = "Empieza a escribir…"
    override val editorBodyHintReadOnly = "Esta nota no tiene texto."
    override val editorChecklistHeader = "Lista de comprobación"
    override val checklistEmpty = "Vacía"
    override val addItem = "Añadir elemento"
    override val turnIntoChecklist = "Convertir esta página en una lista de comprobación"
    override val listItemHint = "Elemento de lista"
    override val removeListItem = "Quitar elemento"
    override val backToNotes = "Volver a las notas"
    override val pinNote = "Fijar nota"
    override val inTrash = "En la papelera"
    override val moveToFolder = "Mover a carpeta"
    override val currentFolder = "Carpeta actual"
    override val noteActions = "Acciones de la nota"
    override val saving = "Guardando…"
    override val savedOnDeviceStatus = "Guardado en el dispositivo"
    override val placeholderTitle = "Retoma donde lo dejaste"
    override val placeholderMessage = "Elige una página de la lista o empieza algo nuevo."
    override val checklistTip = "Consejo: pulsa Enter en un elemento para añadir el siguiente."
    override val addBlockLabel = "Añadir bloque"
    override val blockChecklist = "Lista de comprobación"
    override val blockBullets = "Viñetas"
    override val blockNumbered = "Numerada"
    override val blockTable = "Tabla"
    override val editorBulletsHeader = "Lista con viñetas"
    override val editorNumberedHeader = "Lista numerada"
    override val editorTableHeader = "Tabla"
    override val tableAddRow = "Fila"
    override val tableAddColumn = "Columna"
    override val tableRemoveRow = "Quitar fila"
    override val tableHeaderRow = "Encabezado"
    override val tableTip = "La primera fila es el encabezado."
    override fun tableSummary(rows: Int, columns: Int) = "Tabla de $rows × $columns"
    override fun bulletsSummary(count: Int) = "$count viñetas"
    override fun numberedSummary(count: Int) = "$count elementos numerados"

    // Dates & relative time
    override val justNow = "Ahora mismo"
    override fun minutesAgo(minutes: Long) = "hace $minutes min"
    override val yesterday = "Ayer"
    override val shortDatePattern = "d MMM"
    override val fullDatePattern = "d MMMM yyyy"
    override val clockPattern = "H:mm"
    override val dateTimePattern = "d MMMM yyyy H:mm"
    override fun editedLine(formattedDateTime: String) = "Editado el $formattedDateTime"
    override fun deletedLine(formattedDateTime: String) = "Eliminado el $formattedDateTime"

    // Onboarding
    override val onboardingTitle = "Bienvenido a Notas de papel"
    override val onboardingBody =
        "Un cuaderno tranquilo para listas, ideas a medio formar y cosas que no quieres olvidar."
    override val onboardingWriteTitle = "Escríbelo"
    override val onboardingWriteDetail = "Las notas se guardan automáticamente mientras escribes."
    override val onboardingChecklistTitle = "Crea una lista de comprobación"
    override val onboardingChecklistDetail =
        "Marca elementos o pulsa Enter para añadir el siguiente."
    override val onboardingOrganizeTitle = "Carpetas, archivo y papelera"
    override val onboardingOrganizeDetail = "Organiza con calma. Casi todo se puede deshacer."
    override val onboardingPrivateTitle = "Solo tuyo"
    override val onboardingPrivateDetail = "Guardado en este dispositivo. Sin cuenta ni red."
    override val onboardingStart = "Empezar a escribir"
    override val onboardingFooter =
        "Ya hay algunas notas de ejemplo en tus carpetas: consérvalas, edítalas o bórralas."

    // Dialogs
    override val folderNameLabel = "Nombre de la carpeta"
    override val cancel = "Cancelar"
    override val create = "Crear"
    override val save = "Guardar"
    override fun deleteFolderTitle(name: String) = "¿Eliminar \"$name\"?"
    override val deleteFolderMessage =
        "Las notas que contiene pasarán a Todas las notas. Puedes deshacerlo justo después."
    override val emptyTrashDialogTitle = "¿Vaciar papelera?"
    override fun emptyTrashDialogMessage(count: Int) =
        "$count ${if (count == 1) "nota" else "notas"} de la papelera se " +
            "${if (count == 1) "eliminará" else "eliminarán"} de este dispositivo."
    override val emptyTrashConfirm = "Vaciar papelera"

    // Settings
    override val settingsTitle = "Ajustes"
    override val settingsSubtitle = "Apariencia e idioma"
    override val closeSettings = "Cerrar ajustes"
    override val appearanceSection = "Apariencia"
    override val themeSystem = "Sistema"
    override val themeLight = "Claro"
    override val themeDark = "Oscuro"
    override val languageSection = "Idioma"
    override val languageHint = "Los cambios se aplican al instante."
    override val settingsStoredLocally = "La apariencia y el idioma se guardan en este dispositivo."
    override val done = "Listo"
    override val themePaletteSection = "Tema de color"
    override val themePaletteHint = "Elige una paleta para los modos claro y oscuro."
    override val fontSection = "Fuente"
    override val fontHint = "Se usa en toda la aplicación."

    // Snackbar messages
    override val msgNoteArchived = "Nota archivada"
    override val undo = "Deshacer"
    override val msgNoteUnarchived = "Nota devuelta a Todas las notas"
    override val msgNoteTrashed = "Nota movida a la papelera"
    override val msgNoteRestored = "Nota restaurada"
    override val msgNoteDeleted = "Nota eliminada"
    override val msgTrashEmptied = "Papelera vaciada"
    override fun msgMovedTo(destination: String) = "Movida a $destination"
    override fun msgFolderExists(name: String) = "Ya existe una carpeta llamada \"$name\""
    override val msgFolderCreated = "Carpeta creada"
    override fun msgFolderDeleted(name: String) = "\"$name\" eliminada"

    // Share & export
    override val shareNote = "Compartir nota"
    override val shareDialogTitle = "Compartir nota"
    override val shareDialogSubtitle = "Elige un formato para el menú de compartir."
    override val shareFormatPlainText = "Texto sin formato"
    override val shareFormatPlainTextDetail = "Texto sencillo y legible para mensajes y correo."
    override val shareFormatMarkdown = "Markdown"
    override val shareFormatMarkdownDetail = "Títulos, listas y etiquetas en negrita para documentos."
    override val shareFormatCsv = "Hoja de cálculo (CSV)"
    override val shareFormatCsvDetail = "Ábrela en Google Hojas de cálculo o Excel como tabla."
    override val shareFormatHtml = "Página web (HTML)"
    override val shareFormatHtmlDetail = "Página con estilo que se abre en cualquier navegador."
    override val shareFormatJson = "JSON"
    override val shareFormatJsonDetail = "Datos estructurados para aplicaciones y copias de seguridad."
    override val msgNothingToShare = "Escribe algo primero: aún no hay nada que compartir."
    override val msgShareFailed = "No se pudo abrir el menú de compartir. Inténtalo de nuevo."
    override val exportUpdatedLabel = "Actualizado"
    override val exportFolderLabel = "Carpeta"
    override val exportTitleLabel = "Título"
    override val exportBodyLabel = "Texto"
    override val exportItemLabel = "Elemento"
    override val exportDoneLabel = "Hecho"
}
