package com.papernotes.ui.i18n

import java.util.Locale

object JapaneseStrings : Strings {
    override val locale: Locale = Locale.forLanguageTag("ja")

    // Brand & sidebar
    override val appName = "ペーパーノート"
    override val appTagline = "考えるための静かな場所"
    override val closeFolders = "フォルダーを閉じる"
    override val library = "ライブラリ"
    override val allNotes = "すべてのノート"
    override val folders = "フォルダー"
    override val newFolder = "新しいフォルダー"
    override val noFoldersHint = "フォルダーはまだありません。関連するノートをまとめるフォルダーを作成しましょう。"
    override val other = "その他"
    override val archive = "アーカイブ"
    override val trash = "ゴミ箱"
    override val savedOnDevice = "この端末に保存済み"
    override fun activeNotesLine(count: Int) = "$count 件のノート · アカウント不要"
    override val renameFolder = "フォルダー名を変更"
    override val deleteFolder = "フォルダーを削除"
    override fun optionsFor(folderName: String) = "$folderName のオプション"
    override val settings = "設定"

    // Collection headers
    override val allNotesSubtitle = "すべてのページを一か所に"
    override val archiveSubtitle = "あとで見るために保管"
    override val trashSubtitle = "削除したノートはここに残ります"
    override fun folderSubtitle(count: Int) = "$count 件のノート（このフォルダー）"
    override val folderFallbackTitle = "フォルダー"

    // List
    override val openFolders = "フォルダーを開く"
    override val emptyTrash = "ゴミ箱を空にする"
    override val searchNotes = "ノートを検索"
    override val clearSearch = "検索をクリア"
    override fun searchResults(count: Int, query: String) = "$query の検索結果：$count 件"
    override val sortNotes = "ノートを並べ替え"
    override val sortByUpdated = "更新日時"
    override val sortByCreated = "作成日時"
    override val sortByTitle = "タイトル"
    override val selected = "選択中"
    override val pinnedSection = "ピン留め"
    override val pinnedLabel = "ピン留め済み"
    override val notesSection = "ノート"
    override val newNote = "新しいノート"
    override val untitledNote = "新しいノート"
    override val noteOptions = "ノートのオプション"
    override val restore = "復元"
    override val deleteForever = "完全に削除"
    override val unarchive = "アーカイブ解除"
    override val archiveAction = "アーカイブ"
    override val pinToTop = "先頭にピン留め"
    override val unpinNote = "ピン留めを解除"
    override val moveToTrash = "ゴミ箱へ移動"
    override fun checklistProgress(done: Int, total: Int) = "$total 件中 $done 件完了"

    // Empty states
    override val emptySearchTitle = "ノートが見つかりません"
    override fun emptySearchMessage(query: String) =
        "$query に一致するものはありません。短い言葉や別の表記を試してください。"
    override val emptyTrashTitle = "ゴミ箱は空です"
    override val emptyTrashMessage =
        "削除したノートは、ゴミ箱を空にするまでここに残ります。"
    override val emptyArchiveTitle = "アーカイブはありません"
    override val emptyArchiveMessage =
        "邪魔だけど後で必要になりそうなノートをここに保管できます。"
    override val emptyFolderTitle = "新しいフォルダー"
    override fun emptyFolderMessage(folderName: String) =
        "$folderName は最初のノートを待っています。"
    override val writeNote = "ノートを書く"
    override val emptyLibraryTitle = "白紙のページが待っています"
    override val emptyLibraryMessage =
        "アイデアを書き留め、リストを作り、1日を計画しましょう。すべてこの端末に保存されます。"
    override val createNote = "ノートを作成"

    // Editor
    override val trashedBanner = "このノートはゴミ箱にあります。"
    override val archivedBanner = "アーカイブ済み — メインの一覧には表示されませんが、ここに安全に保管されています。"
    override val editorTitleHint = "タイトル"
    override val editorBodyHint = "書き始めましょう…"
    override val editorBodyHintReadOnly = "このノートには本文がありません。"
    override val editorChecklistHeader = "チェックリスト"
    override val checklistEmpty = "空"
    override val addItem = "項目を追加"
    override val turnIntoChecklist = "このページをチェックリストにする"
    override val listItemHint = "リスト項目"
    override val removeListItem = "リスト項目を削除"
    override val backToNotes = "ノートに戻る"
    override val pinNote = "ノートをピン留め"
    override val inTrash = "ゴミ箱内"
    override val moveToFolder = "フォルダーへ移動"
    override val currentFolder = "現在のフォルダー"
    override val noteActions = "ノートの操作"
    override val saving = "保存中…"
    override val savedOnDeviceStatus = "端末に保存済み"
    override val placeholderTitle = "前回の続きから"
    override val placeholderMessage = "一覧からページを選ぶか、新しく始めましょう。"
    override val checklistTip = "ヒント：チェックリスト項目で Enter を押すと次の項目を追加できます。"

    // Dates & relative time
    override val justNow = "たった今"
    override fun minutesAgo(minutes: Long) = "$minutes 分前"
    override val yesterday = "昨日"
    override val shortDatePattern = "M月d日"
    override val fullDatePattern = "yyyy年M月d日"
    override val clockPattern = "H:mm"
    override val dateTimePattern = "yyyy年M月d日 H:mm"
    override fun editedLine(formattedDateTime: String) = "編集：$formattedDateTime"
    override fun deletedLine(formattedDateTime: String) = "削除：$formattedDateTime"

    // Onboarding
    override val onboardingTitle = "ペーパーノートへようこそ"
    override val onboardingBody =
        "リストや考え途中のアイデア、忘れたくないことを書き留める静かなノート帳です。"
    override val onboardingWriteTitle = "書き留める"
    override val onboardingWriteDetail = "入力に合わせて自動保存されます。"
    override val onboardingChecklistTitle = "チェックリストを作る"
    override val onboardingChecklistDetail = "項目にチェックを付けるか、Enter で次を追加できます。"
    override val onboardingOrganizeTitle = "フォルダー・アーカイブ・ゴミ箱"
    override val onboardingOrganizeDetail = "気軽に整理。ほとんどの操作は元に戻せます。"
    override val onboardingPrivateTitle = "あなただけのもの"
    override val onboardingPrivateDetail = "この端末に保存。アカウントもネットワークも不要です。"
    override val onboardingStart = "書き始める"
    override val onboardingFooter =
        "サンプルのノートがいくつかフォルダーに入っています。そのまま残しても、編集しても、削除しても構いません。"

    // Dialogs
    override val folderNameLabel = "フォルダー名"
    override val cancel = "キャンセル"
    override val create = "作成"
    override val save = "保存"
    override fun deleteFolderTitle(name: String) = "$name を削除しますか？"
    override val deleteFolderMessage =
        "フォルダー内のノートは「すべてのノート」に移動します。直後なら元に戻せます。"
    override val emptyTrashDialogTitle = "ゴミ箱を空にしますか？"
    override fun emptyTrashDialogMessage(count: Int) =
        "ゴミ箱内の $count 件のノートをこの端末から削除します。"
    override val emptyTrashConfirm = "ゴミ箱を空にする"

    // Settings
    override val settingsTitle = "設定"
    override val settingsSubtitle = "外観と言語"
    override val closeSettings = "設定を閉じる"
    override val appearanceSection = "外観"
    override val themeSystem = "システム"
    override val themeLight = "ライト"
    override val themeDark = "ダーク"
    override val languageSection = "言語"
    override val languageHint = "変更はすぐに反映されます。"
    override val settingsStoredLocally = "外観と言語はこの端末に保存されます。"
    override val done = "完了"

    // Snackbar messages
    override val msgNoteArchived = "ノートをアーカイブしました"
    override val undo = "元に戻す"
    override val msgNoteUnarchived = "ノートをすべてのノートに戻しました"
    override val msgNoteTrashed = "ノートをゴミ箱へ移動しました"
    override val msgNoteRestored = "ノートを復元しました"
    override val msgNoteDeleted = "ノートを削除しました"
    override val msgTrashEmptied = "ゴミ箱を空にしました"
    override fun msgMovedTo(destination: String) = "$destination へ移動しました"
    override fun msgFolderExists(name: String) = "$name というフォルダーはすでにあります"
    override val msgFolderCreated = "フォルダーを作成しました"
    override fun msgFolderDeleted(name: String) = "$name を削除しました"

    // Share & export
    override val shareNote = "ノートを共有"
    override val shareDialogTitle = "ノートを共有"
    override val shareDialogSubtitle = "共有シートで使う形式を選んでください。"
    override val shareFormatPlainText = "プレーンテキスト"
    override val shareFormatPlainTextDetail = "メッセージやメール向けのシンプルなテキスト。"
    override val shareFormatMarkdown = "Markdown"
    override val shareFormatMarkdownDetail = "文書向けの見出し・リスト・太字ラベル。"
    override val shareFormatCsv = "表計算 (CSV)"
    override val shareFormatCsvDetail = "Google スプレッドシートや Excel で表として開けます。"
    override val shareFormatHtml = "ウェブページ (HTML)"
    override val shareFormatHtmlDetail = "どのブラウザーでも開ける装飾付きページ。"
    override val shareFormatJson = "JSON"
    override val shareFormatJsonDetail = "アプリやバックアップ向けの構造化データ。"
    override val msgNothingToShare = "先に何か書いてください — まだ共有する内容がありません。"
    override val msgShareFailed = "共有シートを開けませんでした。もう一度お試しください。"
    override val exportUpdatedLabel = "更新日時"
    override val exportFolderLabel = "フォルダー"
    override val exportTitleLabel = "タイトル"
    override val exportBodyLabel = "本文"
    override val exportItemLabel = "項目"
    override val exportDoneLabel = "完了"
}
