package com.papernotes.ui.i18n

import java.util.Locale

object RussianStrings : Strings {
    override val locale: Locale = Locale.forLanguageTag("ru")

    private fun notesWord(count: Int): String {
        val mod100 = count % 100
        val mod10 = count % 10
        return when {
            mod100 in 11..14 -> "заметок"
            mod10 == 1 -> "заметка"
            mod10 in 2..4 -> "заметки"
            else -> "заметок"
        }
    }

    private fun resultWord(count: Int): String {
        val mod100 = count % 100
        val mod10 = count % 10
        return when {
            mod100 in 11..14 -> "результатов"
            mod10 == 1 -> "результат"
            mod10 in 2..4 -> "результата"
            else -> "результатов"
        }
    }

    // Brand & sidebar
    override val appName = "Бумажные заметки"
    override val appTagline = "Тихое место для размышлений"
    override val closeFolders = "Закрыть папки"
    override val library = "Библиотека"
    override val allNotes = "Все заметки"
    override val folders = "Папки"
    override val newFolder = "Новая папка"
    override val noFoldersHint = "Папок пока нет. Создайте папку, чтобы объединить связанные заметки."
    override val other = "Другое"
    override val archive = "Архив"
    override val trash = "Корзина"
    override val savedOnDevice = "Сохранено на этом устройстве"
    override fun activeNotesLine(count: Int) = "$count ${notesWord(count)} · без аккаунта"
    override val renameFolder = "Переименовать папку"
    override val deleteFolder = "Удалить папку"
    override fun optionsFor(folderName: String) = "Настройки для $folderName"
    override val settings = "Настройки"

    // Collection headers
    override val allNotesSubtitle = "Все страницы в одном месте"
    override val archiveSubtitle = "Отложено на потом"
    override val trashSubtitle = "Удалённые заметки остаются здесь"
    override fun folderSubtitle(count: Int) = "$count ${notesWord(count)} в этой папке"
    override val folderFallbackTitle = "Папка"

    // List
    override val openFolders = "Открыть папки"
    override val emptyTrash = "Очистить корзину"
    override val searchNotes = "Поиск по заметкам"
    override val clearSearch = "Очистить поиск"
    override fun searchResults(count: Int, query: String) =
        "$count ${resultWord(count)} по запросу «$query»"
    override val sortNotes = "Сортировка заметок"
    override val sortByUpdated = "Дата изменения"
    override val sortByCreated = "Дата создания"
    override val sortByTitle = "Заголовок"
    override val selected = "Выбрано"
    override val pinnedSection = "Закреплённые"
    override val pinnedLabel = "Закреплено"
    override val notesSection = "Заметки"
    override val newNote = "Новая заметка"
    override val untitledNote = "Новая заметка"
    override val noteOptions = "Действия с заметкой"
    override val restore = "Восстановить"
    override val deleteForever = "Удалить навсегда"
    override val unarchive = "Убрать из архива"
    override val archiveAction = "В архив"
    override val pinToTop = "Закрепить сверху"
    override val unpinNote = "Открепить"
    override val moveToTrash = "Переместить в корзину"
    override fun checklistProgress(done: Int, total: Int) = "Выполнено $done из $total"

    // Empty states
    override val emptySearchTitle = "Заметки не найдены"
    override fun emptySearchMessage(query: String) =
        "Ничего не найдено по запросу «$query». Попробуйте более короткое слово или другое написание."
    override val emptyTrashTitle = "Корзина пуста"
    override val emptyTrashMessage =
        "Удалённые заметки будут ждать здесь, пока вы не очистите корзину."
    override val emptyArchiveTitle = "В архиве пусто"
    override val emptyArchiveMessage =
        "Уберите с глаз заметки, которые могут ещё понадобиться."
    override val emptyFolderTitle = "Новая папка"
    override fun emptyFolderMessage(folderName: String) =
        "В папке «$folderName» пока нет заметок."
    override val writeNote = "Написать заметку"
    override val emptyLibraryTitle = "Вас ждёт чистый лист"
    override val emptyLibraryMessage =
        "Запишите мысль, составьте список или спланируйте день. Всё остаётся на этом устройстве."
    override val createNote = "Создать заметку"

    // Editor
    override val trashedBanner = "Эта заметка в корзине."
    override val archivedBanner = "В архиве — вне основного списка, но всё ещё здесь."
    override val editorTitleHint = "Заголовок"
    override val editorBodyHint = "Начните писать…"
    override val editorBodyHintReadOnly = "В этой заметке нет текста."
    override val editorChecklistHeader = "Чек-лист"
    override val checklistEmpty = "Пусто"
    override val addItem = "Добавить пункт"
    override val turnIntoChecklist = "Превратить страницу в чек-лист"
    override val listItemHint = "Пункт списка"
    override val removeListItem = "Удалить пункт"
    override val backToNotes = "Назад к заметкам"
    override val pinNote = "Закрепить заметку"
    override val inTrash = "В корзине"
    override val moveToFolder = "Переместить в папку"
    override val currentFolder = "Текущая папка"
    override val noteActions = "Действия с заметкой"
    override val saving = "Сохранение…"
    override val savedOnDeviceStatus = "Сохранено на устройстве"
    override val placeholderTitle = "Продолжите с того места, где остановились"
    override val placeholderMessage = "Выберите страницу из списка или начните новую."
    override val checklistTip = "Совет: нажмите Enter в пункте чек-листа, чтобы добавить следующий."
    override val addBlockLabel = "Добавить блок"
    override val blockChecklist = "Чек-лист"
    override val blockBullets = "Маркеры"
    override val blockNumbered = "Нумерация"
    override val blockTable = "Таблица"
    override val editorBulletsHeader = "Маркированный список"
    override val editorNumberedHeader = "Нумерованный список"
    override val editorTableHeader = "Таблица"
    override val tableAddRow = "Строка"
    override val tableAddColumn = "Столбец"
    override val tableRemoveRow = "Удалить строку"
    override val tableHeaderRow = "Заголовок"
    override val tableTip = "Первая строка — заголовок таблицы."
    override fun tableSummary(rows: Int, columns: Int) = "Таблица $rows × $columns"
    override fun bulletsSummary(count: Int) = "Пунктов: $count"
    override fun numberedSummary(count: Int) = "Нумерованных: $count"

    // Dates & relative time
    override val justNow = "Только что"
    override fun minutesAgo(minutes: Long) = "$minutes мин назад"
    override val yesterday = "Вчера"
    override val shortDatePattern = "d MMM"
    override val fullDatePattern = "d MMMM yyyy"
    override val clockPattern = "HH:mm"
    override val dateTimePattern = "d MMMM yyyy HH:mm"
    override fun editedLine(formattedDateTime: String) = "Изменено $formattedDateTime"
    override fun deletedLine(formattedDateTime: String) = "Удалено $formattedDateTime"

    // Onboarding
    override val onboardingTitle = "Добро пожаловать в Бумажные заметки"
    override val onboardingBody =
        "Спокойный блокнот для списков, незаконченных мыслей и всего, что не хочется забыть."
    override val onboardingWriteTitle = "Запишите"
    override val onboardingWriteDetail = "Заметки сохраняются автоматически по мере ввода."
    override val onboardingChecklistTitle = "Создайте чек-лист"
    override val onboardingChecklistDetail = "Отмечайте пункты или нажимайте Enter, чтобы добавить следующий."
    override val onboardingOrganizeTitle = "Папки, архив и корзина"
    override val onboardingOrganizeDetail = "Наводите порядок спокойно. Большинство действий можно отменить."
    override val onboardingPrivateTitle = "Только ваше"
    override val onboardingPrivateDetail = "Хранится на этом устройстве. Без аккаунта и сети."
    override val onboardingStart = "Начать писать"
    override val onboardingFooter =
        "Несколько примеров заметок уже лежат в папках — оставьте, измените или удалите их."

    // Dialogs
    override val folderNameLabel = "Название папки"
    override val cancel = "Отмена"
    override val create = "Создать"
    override val save = "Сохранить"
    override fun deleteFolderTitle(name: String) = "Удалить «$name»?"
    override val deleteFolderMessage =
        "Заметки из неё перейдут во «Все заметки». Это можно сразу отменить."
    override val emptyTrashDialogTitle = "Очистить корзину?"
    override fun emptyTrashDialogMessage(count: Int) =
        "Заметок в корзине: $count. Они будут удалены с этого устройства."
    override val emptyTrashConfirm = "Очистить корзину"

    // Settings
    override val settingsTitle = "Настройки"
    override val settingsSubtitle = "Внешний вид и язык"
    override val closeSettings = "Закрыть настройки"
    override val appearanceSection = "Оформление"
    override val themeSystem = "Системная"
    override val themeLight = "Светлая"
    override val themeDark = "Тёмная"
    override val languageSection = "Язык"
    override val languageHint = "Изменения применяются сразу."
    override val settingsStoredLocally = "Оформление и язык сохраняются на этом устройстве."
    override val done = "Готово"
    override val themePaletteSection = "Цветовая тема"
    override val themePaletteHint = "Выберите палитру для светлого и тёмного режима."
    override val fontSection = "Шрифт"
    override val fontHint = "Применяется во всём приложении."

    // Snackbar messages
    override val msgNoteArchived = "Заметка в архиве"
    override val undo = "Отменить"
    override val msgNoteUnarchived = "Заметка возвращена во «Все заметки»"
    override val msgNoteTrashed = "Заметка перемещена в корзину"
    override val msgNoteRestored = "Заметка восстановлена"
    override val msgNoteDeleted = "Заметка удалена"
    override val msgTrashEmptied = "Корзина очищена"
    override fun msgMovedTo(destination: String) = "Перемещено в «$destination»"
    override fun msgFolderExists(name: String) = "Папка «$name» уже существует"
    override val msgFolderCreated = "Папка создана"
    override fun msgFolderDeleted(name: String) = "Папка «$name» удалена"

    // Share & export
    override val shareNote = "Поделиться заметкой"
    override val shareDialogTitle = "Поделиться заметкой"
    override val shareDialogSubtitle = "Выберите формат для меню «Поделиться»."
    override val shareFormatPlainText = "Простой текст"
    override val shareFormatPlainTextDetail = "Читаемый текст для сообщений и почты."
    override val shareFormatMarkdown = "Markdown"
    override val shareFormatMarkdownDetail = "Заголовки, списки и жирные подписи для документов."
    override val shareFormatCsv = "Таблица (CSV)"
    override val shareFormatCsvDetail = "Откройте в Google Таблицах или Excel как таблицу."
    override val shareFormatHtml = "Веб-страница (HTML)"
    override val shareFormatHtmlDetail = "Оформленная страница, открывается в любом браузере."
    override val shareFormatJson = "JSON"
    override val shareFormatJsonDetail = "Структурированные данные для приложений и резервных копий."
    override val msgNothingToShare = "Сначала напишите что-нибудь — пока нечем поделиться."
    override val msgShareFailed = "Не удалось открыть меню «Поделиться». Попробуйте ещё раз."
    override val exportUpdatedLabel = "Обновлено"
    override val exportFolderLabel = "Папка"
    override val exportTitleLabel = "Заголовок"
    override val exportBodyLabel = "Текст"
    override val exportItemLabel = "Пункт"
    override val exportDoneLabel = "Готово"
}
