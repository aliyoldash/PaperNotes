package com.papernotes.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.automirrored.rounded.Redo
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AttachFile
import androidx.compose.material.icons.rounded.InsertDriveFile
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.StopCircle
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.FormatBold
import androidx.compose.material.icons.rounded.FormatItalic
import androidx.compose.material.icons.rounded.FormatStrikethrough
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.automirrored.rounded.Label
import androidx.compose.material.icons.rounded.Title
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.FormatListNumbered
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.RestoreFromTrash
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material.icons.rounded.Unarchive
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.isShiftPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.papernotes.data.AttachmentKind
import com.papernotes.data.ChecklistItem
import com.papernotes.data.Folder
import com.papernotes.data.Note
import com.papernotes.data.NoteContent
import com.papernotes.data.NoteAttachment
import com.papernotes.data.NoteImage
import com.papernotes.data.TableRow
import com.papernotes.data.TextItem
import com.papernotes.ui.i18n.LocalStrings
import com.papernotes.ui.media.ImageSupport
import com.papernotes.ui.media.AttachmentSupport
import com.papernotes.ui.media.LocalAttachmentSupport
import com.papernotes.ui.media.LocalImageSupport
import com.papernotes.ui.util.formatDateTime
import com.papernotes.ui.util.formatEditedLine
import com.papernotes.ui.util.formatTrashedLine
import java.time.ZoneId
import java.time.ZonedDateTime
import java.util.Locale
import java.util.UUID
import kotlinx.coroutines.delay

private enum class SaveStatus { Saved, Saving }

private fun insertTextItemAfter(
    items: List<TextItem>,
    afterId: String?,
    item: TextItem,
): List<TextItem> {
    if (afterId == null) return items + item
    val index = items.indexOfFirst { it.id == afterId }
    return if (index == -1) {
        items + item
    } else {
        items.toMutableList().apply { add(index + 1, item) }
    }
}

private data class EditorSnapshot(
    val title: String,
    val body: String,
    val checklist: List<ChecklistItem>,
    val bullets: List<TextItem>,
    val numbered: List<TextItem>,
    val tableRows: List<TableRow>,
    val images: List<NoteImage>,
    val attachments: List<NoteAttachment>,
    val tags: List<String>,
    val annotation: String,
    val annotationColor: String,
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NoteEditorPane(
    note: Note,
    folders: List<Folder>,
    showBackButton: Boolean,
    onBack: () -> Unit,
    onSave: (NoteContent) -> Unit,
    onTogglePin: (Boolean) -> Unit,
    onArchive: () -> Unit,
    onUnarchive: () -> Unit,
    onTrash: () -> Unit,
    onRestore: () -> Unit,
    onDeleteForever: () -> Unit,
    onMoveToFolder: (String?) -> Unit,
    onShare: (Note) -> Unit,
    onSetReminder: (Long?) -> Unit = {},
    onDuplicate: (NoteContent) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val noteId = note.id
    val readOnly = note.isTrashed

    var title by remember(noteId) { mutableStateOf(note.title) }
    var bodyField by remember(noteId) { mutableStateOf(TextFieldValue(note.body)) }
    var checklist by remember(noteId) { mutableStateOf(note.checklist) }
    var bullets by remember(noteId) { mutableStateOf(note.bullets) }
    var numbered by remember(noteId) { mutableStateOf(note.numbered) }
    var tableRows by remember(noteId) { mutableStateOf(note.tableRows) }
    var images by remember(noteId) { mutableStateOf(note.images) }
    var attachments by remember(noteId) { mutableStateOf(note.attachments) }
    var tags by remember(noteId) { mutableStateOf(note.tags) }
    var annotation by remember(noteId) { mutableStateOf(note.annotation) }
    var annotationColor by remember(noteId) { mutableStateOf(note.annotationColor.ifBlank { "yellow" }) }
    var tagInput by remember(noteId) { mutableStateOf("") }
    var formatBarOpen by remember(noteId) { mutableStateOf(false) }
    var insertMenuOpen by remember(noteId) { mutableStateOf(false) }
    var recordingAudio by remember(noteId) { mutableStateOf(false) }
    var reminderDialogOpen by remember(noteId) { mutableStateOf(false) }
    var tagsDialogOpen by remember(noteId) { mutableStateOf(false) }
    var pendingFocusId by remember(noteId) { mutableStateOf<String?>(null) }
    var saveStatus by remember(noteId) { mutableStateOf(SaveStatus.Saved) }
    val imageSupport = LocalImageSupport.current
    val attachmentSupport = LocalAttachmentSupport.current

    val undoStack = remember(noteId) { mutableListOf<EditorSnapshot>() }
    val redoStack = remember(noteId) { mutableListOf<EditorSnapshot>() }
    var historyTick by remember(noteId) { mutableStateOf(0) }
    var lastHistorySource by remember(noteId) { mutableStateOf("") }
    var lastHistoryAt by remember(noteId) { mutableStateOf(0L) }

    val titleFocus = remember(noteId) { FocusRequester() }
    val bodyFocus = remember(noteId) { FocusRequester() }
    val itemFocus = remember(noteId) { mutableMapOf<String, FocusRequester>() }
    val itemReveal = remember(noteId) { mutableMapOf<String, BringIntoViewRequester>() }

    fun snapshot(): EditorSnapshot = EditorSnapshot(
        title = title,
        body = bodyField.text,
        checklist = checklist,
        bullets = bullets,
        numbered = numbered,
        tableRows = tableRows,
        images = images,
        attachments = attachments,
        tags = tags,
        annotation = annotation,
        annotationColor = annotationColor,
    )

    fun recordEdit(source: String, force: Boolean = false) {
        if (readOnly) return
        val now = System.currentTimeMillis()
        if (!force && source == lastHistorySource && now - lastHistoryAt < 1200) {
            lastHistoryAt = now
            return
        }
        undoStack += snapshot()
        if (undoStack.size > 60) undoStack.removeAt(0)
        redoStack.clear()
        lastHistorySource = source
        lastHistoryAt = now
        historyTick++
    }

    fun restore(snapshot: EditorSnapshot) {
        title = snapshot.title
        bodyField = TextFieldValue(snapshot.body, TextRange(snapshot.body.length))
        checklist = snapshot.checklist
        bullets = snapshot.bullets
        numbered = snapshot.numbered
        tableRows = snapshot.tableRows
        images = snapshot.images
        attachments = snapshot.attachments
        tags = snapshot.tags
        annotation = snapshot.annotation
        annotationColor = snapshot.annotationColor
    }

    fun undo() {
        if (readOnly || undoStack.isEmpty()) return
        val current = snapshot()
        val previous = undoStack.removeAt(undoStack.lastIndex)
        redoStack += current
        restore(previous)
        lastHistorySource = "undo"
        lastHistoryAt = 0L
        historyTick++
    }

    fun redo() {
        if (readOnly || redoStack.isEmpty()) return
        val current = snapshot()
        val next = redoStack.removeAt(redoStack.lastIndex)
        undoStack += current
        restore(next)
        lastHistorySource = "redo"
        lastHistoryAt = 0L
        historyTick++
    }

    val currentDraft = rememberUpdatedState(
        NoteContent(
            title = title,
            body = bodyField.text,
            checklist = checklist,
            bullets = bullets,
            numbered = numbered,
            tableRows = tableRows,
            images = images,
            attachments = attachments,
            tags = tags,
            annotation = annotation,
            annotationColor = annotationColor,
        ).cleaned(),
    )
    val currentNote = rememberUpdatedState(note)
    val latestSave = rememberUpdatedState(onSave)
    val readOnlyState = rememberUpdatedState(readOnly)

    fun flushDraft() {
        val draft = currentDraft.value
        val saved = currentNote.value.toContent().cleaned()
        if (!readOnlyState.value && draft != saved) {
            latestSave.value(draft)
        }
    }

    // Autosave shortly after typing pauses.
    LaunchedEffect(noteId, title, bodyField.text, checklist, bullets, numbered, tableRows, images, attachments, tags, annotation, annotationColor) {
        if (readOnly) return@LaunchedEffect
        val cleaned = NoteContent(
            title = title,
            body = bodyField.text,
            checklist = checklist,
            bullets = bullets,
            numbered = numbered,
            tableRows = tableRows,
            images = images,
            attachments = attachments,
            tags = tags,
            annotation = annotation,
            annotationColor = annotationColor,
        ).cleaned()
        if (cleaned == note.toContent().cleaned()) {
            saveStatus = SaveStatus.Saved
            return@LaunchedEffect
        }
        saveStatus = SaveStatus.Saving
        delay(500)
        onSave(cleaned)
        saveStatus = SaveStatus.Saved
    }

    // Flush any pending edits when leaving the editor or when the app goes to background.
    DisposableEffect(noteId) {
        onDispose { flushDraft() }
    }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, noteId) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP) flushDraft()
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // New blank notes open with the keyboard ready for a title.
    LaunchedEffect(noteId) {
        if (!readOnly &&
            note.title.isBlank() &&
            note.body.isBlank() &&
            note.checklist.isEmpty() &&
            note.bullets.isEmpty() &&
            note.numbered.isEmpty() &&
            note.tableRows.isEmpty() &&
            note.images.isEmpty() &&
            note.attachments.isEmpty() &&
            note.tags.isEmpty() &&
            note.annotation.isBlank()
        ) {
            delay(180)
            runCatching { titleFocus.requestFocus() }
        }
    }

    LaunchedEffect(pendingFocusId, checklist, bullets, numbered) {
        val target = pendingFocusId ?: return@LaunchedEffect
        delay(80)
        runCatching { itemFocus[target]?.requestFocus() }
        // The IME resizes the viewport a little after focus, so reveal once now and
        // once more after the keyboard has settled.
        runCatching { itemReveal[target]?.bringIntoView() }
        delay(320)
        runCatching { itemReveal[target]?.bringIntoView() }
        pendingFocusId = null
    }

    fun <T> moved(items: List<T>, predicate: (T) -> Boolean, up: Boolean): List<T> {
        val index = items.indexOfFirst(predicate)
        if (index == -1) return items
        val target = if (up) index - 1 else index + 1
        if (target !in items.indices) return items
        return items.toMutableList().apply { add(target, removeAt(index)) }
    }

    fun addChecklistAfter(afterId: String?) {
        if (readOnly) return
        recordEdit("checklist", true)
        val item = ChecklistItem(id = UUID.randomUUID().toString(), text = "")
        checklist = if (afterId == null) {
            checklist + item
        } else {
            val index = checklist.indexOfFirst { it.id == afterId }
            if (index == -1) {
                checklist + item
            } else {
                checklist.toMutableList().apply { add(index + 1, item) }
            }
        }
        pendingFocusId = item.id
    }

    fun removeChecklistItem(itemId: String) {
        recordEdit("checklist", true)
        checklist = checklist.filterNot { it.id == itemId }
        itemFocus.remove(itemId)
        itemReveal.remove(itemId)
    }

    fun moveChecklist(itemId: String, up: Boolean) {
        if (readOnly) return
        recordEdit("checklist", true)
        checklist = moved(checklist, { it.id == itemId }, up)
    }

    fun addBulletAfter(afterId: String?) {
        if (readOnly) return
        recordEdit("bullets", true)
        val item = TextItem(id = UUID.randomUUID().toString())
        bullets = insertTextItemAfter(bullets, afterId, item)
        pendingFocusId = item.id
    }

    fun removeBullet(itemId: String) {
        recordEdit("bullets", true)
        bullets = bullets.filterNot { it.id == itemId }
        itemFocus.remove(itemId)
        itemReveal.remove(itemId)
    }

    fun moveBullet(itemId: String, up: Boolean) {
        if (readOnly) return
        recordEdit("bullets", true)
        bullets = moved(bullets, { it.id == itemId }, up)
    }

    fun addNumberedAfter(afterId: String?) {
        if (readOnly) return
        recordEdit("numbered", true)
        val item = TextItem(id = UUID.randomUUID().toString())
        numbered = insertTextItemAfter(numbered, afterId, item)
        pendingFocusId = item.id
    }

    fun removeNumbered(itemId: String) {
        recordEdit("numbered", true)
        numbered = numbered.filterNot { it.id == itemId }
        itemFocus.remove(itemId)
        itemReveal.remove(itemId)
    }

    fun tableColumnCount(): Int =
        (tableRows.maxOfOrNull { it.cells.size } ?: 3).coerceAtLeast(1)

    fun moveNumbered(itemId: String, up: Boolean) {
        if (readOnly) return
        recordEdit("numbered", true)
        numbered = moved(numbered, { it.id == itemId }, up)
    }

    fun addTable() {
        if (readOnly) return
        recordEdit("table", true)
        val columns = if (tableRows.isEmpty()) 3 else tableColumnCount()
        tableRows = if (tableRows.isEmpty()) {
            listOf(
                TableRow(id = UUID.randomUUID().toString(), cells = List(columns) { "" }),
                TableRow(id = UUID.randomUUID().toString(), cells = List(columns) { "" }),
            )
        } else {
            tableRows + TableRow(id = UUID.randomUUID().toString(), cells = List(columns) { "" })
        }
    }

    fun addTableRow() {
        if (readOnly) return
        if (tableRows.isEmpty()) {
            addTable()
            return
        }
        recordEdit("table", true)
        tableRows = tableRows + TableRow(
            id = UUID.randomUUID().toString(),
            cells = List(tableColumnCount()) { "" },
        )
    }

    fun addTableColumn() {
        if (readOnly) return
        if (tableRows.isEmpty()) {
            addTable()
            return
        }
        recordEdit("table", true)
        val columns = tableColumnCount() + 1
        tableRows = tableRows.map { row ->
            row.copy(cells = row.cells + List(columns - row.cells.size) { "" })
        }
    }

    fun updateTableCell(rowId: String, columnIndex: Int, value: String) {
        recordEdit("table-cell")
        tableRows = tableRows.map { row ->
            if (row.id != rowId) {
                row
            } else {
                row.copy(
                    cells = row.cells.mapIndexed { index, cell ->
                        if (index == columnIndex) value else cell
                    },
                )
            }
        }
    }

    fun removeTableRow(rowId: String) {
        recordEdit("table", true)
        tableRows = tableRows.filterNot { it.id == rowId }
    }

    fun moveTableRow(rowId: String, up: Boolean) {
        if (readOnly) return
        recordEdit("table", true)
        tableRows = moved(tableRows, { it.id == rowId }, up)
    }

    fun removeTableColumn(columnIndex: Int) {
        if (readOnly || tableColumnCount() <= 1) return
        recordEdit("table", true)
        tableRows = tableRows.map { row ->
            row.copy(cells = row.cells.filterIndexed { index, _ -> index != columnIndex })
        }
    }

    fun appendAttachment(id: String, kind: String, fileName: String, mime: String, sizeBytes: Long, durationMs: Long = 0L) {
        recordEdit("attachment", true)
        attachments = attachments + NoteAttachment(
            id = id,
            kind = kind,
            fileName = fileName,
            mime = mime,
            sizeBytes = sizeBytes,
            durationMs = durationMs,
            createdAt = System.currentTimeMillis(),
        )
    }

    fun addImageAttachment() {
        if (readOnly) return
        attachmentSupport?.pickImage { picked ->
            if (picked != null) {
                appendAttachment(picked.id, picked.kind, picked.fileName, picked.mime, picked.sizeBytes, picked.durationMs)
            }
        }
    }

    fun addFileAttachment() {
        if (readOnly) return
        attachmentSupport?.pickFile { picked ->
            if (picked != null) {
                appendAttachment(picked.id, picked.kind, picked.fileName, picked.mime, picked.sizeBytes, picked.durationMs)
            }
        }
    }

    fun toggleAudioRecording() {
        if (readOnly) return
        val support = attachmentSupport ?: return
        if (recordingAudio) {
            recordingAudio = false
            support.stopRecording { picked ->
                if (picked != null) {
                    appendAttachment(picked.id, picked.kind, picked.fileName, picked.mime, picked.sizeBytes, picked.durationMs)
                }
            }
        } else {
            support.startRecording { started -> recordingAudio = started }
        }
    }

    fun removeAttachment(item: NoteAttachment) {
        recordEdit("attachment", true)
        attachments = attachments.filterNot { it.id == item.id }
        attachmentSupport?.deleteAttachment(item.id)
    }

    fun addTag(raw: String) {
        val clean = raw.trim().trimStart('#').trim().take(32).trim()
        if (clean.isNotEmpty() && tags.none { it.equals(clean, ignoreCase = true) }) {
            recordEdit("tag", true)
            tags = tags + clean
        }
        tagInput = ""
    }

    fun removeTag(tag: String) {
        recordEdit("tag", true)
        tags = tags.filterNot { it.equals(tag, ignoreCase = true) }
    }

    fun formatHeading() {
        if (readOnly) return
        recordEdit("format", true)
        val text = bodyField.text
        val cursor = bodyField.selection.min.coerceIn(0, text.length)
        val lineStart = if (cursor == 0) 0 else {
            val previousBreak = text.lastIndexOf('\n', cursor - 1)
            if (previousBreak == -1) 0 else previousBreak + 1
        }
        val nextBreak = text.indexOf('\n', cursor)
        val lineEnd = if (nextBreak == -1) text.length else nextBreak
        val line = text.substring(lineStart, lineEnd)
        val updatedLine = if (line.startsWith("## ")) {
            line.removePrefix("## ")
        } else {
            "## " + line.replace(Regex("^#{1,3}\\s+"), "")
        }
        val updatedText = text.substring(0, lineStart) + updatedLine + text.substring(lineEnd)
        val updatedCursor = (cursor + updatedLine.length - line.length)
            .coerceIn(lineStart, lineStart + updatedLine.length)
        bodyField = TextFieldValue(updatedText, TextRange(updatedCursor))
        bodyFocus.requestFocus()
    }

    fun wrapSelection(marker: String) {
        if (readOnly) return
        recordEdit("format", true)
        val text = bodyField.text
        val start = bodyField.selection.min.coerceIn(0, text.length)
        val end = bodyField.selection.max.coerceIn(start, text.length)
        val selected = text.substring(start, end)
        val alreadyWrapped = selected.length >= marker.length * 2 &&
            selected.startsWith(marker) &&
            selected.endsWith(marker)
        val updatedText: String
        val updatedSelection: TextRange
        if (alreadyWrapped) {
            val inner = selected.substring(marker.length, selected.length - marker.length)
            updatedText = text.substring(0, start) + inner + text.substring(end)
            updatedSelection = TextRange(start, start + inner.length)
        } else {
            updatedText = text.substring(0, start) + marker + selected + marker + text.substring(end)
            updatedSelection = if (start == end) {
                TextRange(start + marker.length)
            } else {
                TextRange(start + marker.length, start + marker.length + selected.length)
            }
        }
        bodyField = TextFieldValue(updatedText, updatedSelection)
        bodyFocus.requestFocus()
    }

    val canUndo = remember(historyTick) { undoStack.isNotEmpty() }
    val canRedo = remember(historyTick) { redoStack.isNotEmpty() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.surface)
            .onPreviewKeyEvent { event ->
                if (readOnly || event.type != KeyEventType.KeyDown || !event.isCtrlPressed) {
                    false
                } else {
                    when {
                        event.key == Key.Z && event.isShiftPressed -> {
                            redo()
                            true
                        }
                        event.key == Key.Z -> {
                            undo()
                            true
                        }
                        event.key == Key.Y -> {
                            redo()
                            true
                        }
                        else -> false
                    }
                }
            },
    ) {
        EditorTopBar(
            note = note,
            folders = folders,
            saveStatus = saveStatus,
            showBackButton = showBackButton,
            formatBarOpen = formatBarOpen,
            canUndo = canUndo,
            canRedo = canRedo,
            onToggleFormatBar = { formatBarOpen = !formatBarOpen },
            onUndo = { undo() },
            onRedo = { redo() },
            onBack = {
                flushDraft()
                onBack()
            },
            onTogglePin = { onTogglePin(!note.isPinned) },
            onArchive = onArchive,
            onUnarchive = onUnarchive,
            onTrash = onTrash,
            onRestore = onRestore,
            onDeleteForever = onDeleteForever,
            onMoveToFolder = onMoveToFolder,
            onDuplicate = { onDuplicate(currentDraft.value) },
            onOpenTags = { tagsDialogOpen = true },
            onShare = {
                flushDraft()
                val draft = currentDraft.value
                onShare(
                    note.copy(
                        title = draft.title,
                        body = draft.body,
                        checklist = draft.checklist,
                        bullets = draft.bullets,
                        numbered = draft.numbered,
                        tableRows = draft.tableRows,
                        images = draft.images,
                        attachments = draft.attachments,
                        tags = draft.tags,
                        annotation = draft.annotation,
                        annotationColor = draft.annotationColor,
                        updatedAt = System.currentTimeMillis(),
                    ),
                )
            },
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .imePadding(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(
                        start = if (showBackButton) 22.dp else 36.dp,
                        end = if (showBackButton) 22.dp else 36.dp,
                        top = 6.dp,
                        bottom = 72.dp,
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Column(modifier = Modifier.widthIn(max = 760.dp).fillMaxWidth()) {
                    if (note.isTrashed) {
                        EditorBanner(
                            text = strings.trashedBanner,
                            primaryLabel = strings.restore,
                            onPrimary = onRestore,
                            secondaryLabel = strings.deleteForever,
                            onSecondary = onDeleteForever,
                            destructive = true,
                        )
                        Spacer(Modifier.height(14.dp))
                    } else if (note.isArchived) {
                        EditorBanner(
                            text = strings.archivedBanner,
                            primaryLabel = strings.unarchive,
                            onPrimary = onUnarchive,
                        )
                        Spacer(Modifier.height(14.dp))
                    }

                    Text(
                        text = if (note.isTrashed) {
                            formatTrashedLine(note.trashedAt ?: note.updatedAt, strings)
                        } else {
                            formatEditedLine(note.updatedAt, strings)
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 10.dp),
                    )

                    BasicTextField(
                        value = title,
                        onValueChange = {
                            if (!readOnly) {
                                recordEdit("title")
                                title = it.replace('\n', ' ')
                            }
                        },
                        enabled = !readOnly,
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(titleFocus)
                            .onPreviewKeyEvent { event ->
                                val isEnter = event.key == Key.Enter || event.key == Key.NumPadEnter
                                if (!readOnly && isEnter && event.type == KeyEventType.KeyDown) {
                                    bodyFocus.requestFocus()
                                    true
                                } else {
                                    false
                                }
                            },
                        maxLines = 4,
                        textStyle = MaterialTheme.typography.displaySmall.copy(
                            color = if (readOnly) colors.onSurface.copy(alpha = 0.85f) else colors.onSurface,
                            fontWeight = FontWeight.SemiBold,
                        ),
                        cursorBrush = SolidColor(colors.primary),
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Words,
                            imeAction = ImeAction.Next,
                        ),
                        keyboardActions = KeyboardActions(onNext = { bodyFocus.requestFocus() }),
                        decorationBox = { innerTextField ->
                            Box(modifier = Modifier.fillMaxWidth()) {
                                if (title.isEmpty()) {
                                    Text(
                                        text = strings.editorTitleHint,
                                        style = MaterialTheme.typography.displaySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = colors.onSurfaceVariant.copy(alpha = 0.42f),
                                    )
                                }
                                innerTextField()
                            }
                        },
                    )

                    Spacer(Modifier.height(8.dp))

                    AnimatedVisibility(
                        visible = formatBarOpen && !readOnly,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically(),
                    ) {
                        Column {
                            Spacer(Modifier.height(8.dp))
                            EditorFormattingBar(
                                onHeading = { formatHeading() },
                                onBold = { wrapSelection("**") },
                                onItalic = { wrapSelection("*") },
                                onStrike = { wrapSelection("~~") },
                                onBullets = { addBulletAfter(null) },
                                onNumbered = { addNumberedAfter(null) },
                            )
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    BasicTextField(
                        value = bodyField,
                        onValueChange = { value ->
                            if (!readOnly) {
                                recordEdit("body")
                                bodyField = value
                            }
                        },
                        enabled = !readOnly,
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(bodyFocus)
                            .defaultMinSize(minHeight = 120.dp),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            color = if (readOnly) colors.onSurface.copy(alpha = 0.85f) else colors.onSurface,
                        ),
                        visualTransformation = remember { MarkdownVisualTransformation() },
                        cursorBrush = SolidColor(colors.primary),
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Sentences,
                        ),
                        decorationBox = { innerTextField ->
                            Box(modifier = Modifier.fillMaxWidth()) {
                                if (bodyField.text.isEmpty()) {
                                    Text(
                                        text = if (readOnly) strings.editorBodyHintReadOnly else strings.editorBodyHint,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = colors.onSurfaceVariant.copy(alpha = 0.48f),
                                    )
                                }
                                innerTextField()
                            }
                        },
                    )

                    if (!readOnly || annotation.isNotBlank()) {
                        Spacer(Modifier.height(10.dp))
                        val dark = colors.surface.luminance() < 0.5f
                        val accent = annotationPalette(annotationColor)
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = accent.copy(alpha = if (dark) 0.22f else 0.38f),
                            contentColor = colors.onSurface,
                        ) {
                            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp)) {
                                Box(modifier = Modifier.fillMaxWidth()) {
                                    if (annotation.isEmpty() && !readOnly) {
                                        Text(
                                            text = strings.annotationHint,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = colors.onSurfaceVariant.copy(alpha = 0.6f),
                                        )
                                    }
                                    BasicTextField(
                                        value = annotation,
                                        onValueChange = {
                                            if (!readOnly) {
                                                recordEdit("annotation")
                                                annotation = it
                                            }
                                        },
                                        enabled = !readOnly,
                                        textStyle = MaterialTheme.typography.bodySmall.copy(color = colors.onSurface),
                                        cursorBrush = SolidColor(colors.primary),
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                }
                                if (!readOnly) {
                                    Spacer(Modifier.height(6.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        listOf("yellow", "green", "blue", "pink", "purple").forEach { name ->
                                            val selected = annotationColor == name
                                            Surface(
                                                onClick = {
                                                    annotationColor = name
                                                    recordEdit("annotation-color", true)
                                                },
                                                shape = CircleShape,
                                                color = annotationPalette(name),
                                                border = if (selected) BorderStroke(2.dp, colors.onSurface) else null,
                                                modifier = Modifier.size(18.dp),
                                            ) {}
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (note.reminderAt != null) {
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                onClick = { if (!readOnly) reminderDialogOpen = true },
                                shape = RoundedCornerShape(50),
                                color = colors.secondaryContainer,
                                contentColor = colors.onSecondaryContainer,
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Alarm,
                                        contentDescription = strings.reminder,
                                        modifier = Modifier.size(15.dp),
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = formatDateTime(note.reminderAt, strings, ZoneId.systemDefault()),
                                        style = MaterialTheme.typography.labelMedium,
                                    )
                                }
                            }
                        }
                    }

                    if (tags.isNotEmpty()) {
                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            tags.forEach { tag ->
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = colors.surfaceContainerHigh,
                                    contentColor = colors.onSurface,
                                ) {
                                    Row(
                                        modifier = Modifier.padding(start = 10.dp, end = if (readOnly) 10.dp else 2.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = "#$tag",
                                            style = MaterialTheme.typography.labelMedium,
                                            modifier = Modifier.padding(vertical = 5.dp),
                                        )
                                        if (!readOnly) {
                                            IconButton(
                                                onClick = { removeTag(tag) },
                                                modifier = Modifier.size(26.dp),
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Close,
                                                    contentDescription = strings.removeTag,
                                                    modifier = Modifier.size(14.dp),
                                                    tint = colors.onSurfaceVariant,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (checklist.isNotEmpty()) {
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 20.dp, bottom = 12.dp),
                            color = colors.outlineVariant.copy(alpha = 0.65f),
                        )
                        val done = checklist.count { it.isDone && it.text.isNotBlank() }
                        val total = checklist.count { it.text.isNotBlank() }
                        BlockHeader(
                            icon = Icons.Rounded.Checklist,
                            title = strings.editorChecklistHeader,
                            meta = if (total == 0) strings.checklistEmpty else strings.checklistProgress(done, total),
                            addLabel = if (!readOnly) strings.addItem else null,
                            onAdd = if (!readOnly) ({ addChecklistAfter(null) }) else null,
                        )
                        ChecklistBar(
                            done = done,
                            total = total,
                            modifier = Modifier.fillMaxWidth().padding(top = 4.dp, bottom = 6.dp),
                        )
                        checklist.forEach { item ->
                            key(item.id) {
                                val requester = remember(item.id) { FocusRequester() }
                                val revealRequester = remember(item.id) { BringIntoViewRequester() }
                                itemFocus[item.id] = requester
                                itemReveal[item.id] = revealRequester
                                ChecklistRow(
                                    item = item,
                                    readOnly = readOnly,
                                    focusRequester = requester,
                                    revealRequester = revealRequester,
                                    onCheckedChange = { checked ->
                                        recordEdit("checklist", true)
                                        checklist = checklist.map {
                                            if (it.id == item.id) it.copy(isDone = checked) else it
                                        }
                                    },
                                    onTextChange = { text ->
                                        recordEdit("checklist-text")
                                        checklist = checklist.map {
                                            if (it.id == item.id) it.copy(text = text) else it
                                        }
                                    },
                                    onRemove = { removeChecklistItem(item.id) },
                                    onAddAfter = { addChecklistAfter(item.id) },
                                    onMoveUp = { moveChecklist(item.id, true) },
                                    onMoveDown = { moveChecklist(item.id, false) },
                                )
                            }
                        }
                    }

                    if (bullets.isNotEmpty()) {
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 20.dp, bottom = 12.dp),
                            color = colors.outlineVariant.copy(alpha = 0.65f),
                        )
                        BlockHeader(
                            icon = Icons.AutoMirrored.Rounded.FormatListBulleted,
                            title = strings.editorBulletsHeader,
                            meta = strings.bulletsSummary(bullets.size),
                            addLabel = if (!readOnly) strings.addItem else null,
                            onAdd = if (!readOnly) ({ addBulletAfter(null) }) else null,
                        )
                        bullets.forEach { item ->
                            key(item.id) {
                                val requester = remember(item.id) { FocusRequester() }
                                val revealRequester = remember(item.id) { BringIntoViewRequester() }
                                itemFocus[item.id] = requester
                                itemReveal[item.id] = revealRequester
                                TextListRow(
                                    marker = "•",
                                    text = item.text,
                                    readOnly = readOnly,
                                    focusRequester = requester,
                                    revealRequester = revealRequester,
                                    onTextChange = { text ->
                                        recordEdit("bullets-text")
                                        bullets = bullets.map {
                                            if (it.id == item.id) it.copy(text = text) else it
                                        }
                                    },
                                    onRemove = { removeBullet(item.id) },
                                    onAddAfter = { addBulletAfter(item.id) },
                                    onMoveUp = { moveBullet(item.id, true) },
                                    onMoveDown = { moveBullet(item.id, false) },
                                )
                            }
                        }
                    }

                    if (numbered.isNotEmpty()) {
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 20.dp, bottom = 12.dp),
                            color = colors.outlineVariant.copy(alpha = 0.65f),
                        )
                        BlockHeader(
                            icon = Icons.Rounded.FormatListNumbered,
                            title = strings.editorNumberedHeader,
                            meta = strings.numberedSummary(numbered.size),
                            addLabel = if (!readOnly) strings.addItem else null,
                            onAdd = if (!readOnly) ({ addNumberedAfter(null) }) else null,
                        )
                        numbered.forEachIndexed { index, item ->
                            key(item.id) {
                                val requester = remember(item.id) { FocusRequester() }
                                val revealRequester = remember(item.id) { BringIntoViewRequester() }
                                itemFocus[item.id] = requester
                                itemReveal[item.id] = revealRequester
                                TextListRow(
                                    marker = "${index + 1}.",
                                    text = item.text,
                                    readOnly = readOnly,
                                    focusRequester = requester,
                                    revealRequester = revealRequester,
                                    onTextChange = { text ->
                                        recordEdit("numbered-text")
                                        numbered = numbered.map {
                                            if (it.id == item.id) it.copy(text = text) else it
                                        }
                                    },
                                    onRemove = { removeNumbered(item.id) },
                                    onAddAfter = { addNumberedAfter(item.id) },
                                    onMoveUp = { moveNumbered(item.id, true) },
                                    onMoveDown = { moveNumbered(item.id, false) },
                                )
                            }
                        }
                    }

                    if (tableRows.isNotEmpty()) {
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 20.dp, bottom = 12.dp),
                            color = colors.outlineVariant.copy(alpha = 0.65f),
                        )
                        BlockHeader(
                            icon = Icons.Rounded.TableChart,
                            title = strings.editorTableHeader,
                            meta = strings.tableSummary(tableRows.size, tableColumnCount()),
                        )
                        if (!readOnly) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                TextButton(
                                    onClick = { addTableRow() },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    colors = ButtonDefaults.textButtonColors(contentColor = colors.secondary),
                                ) {
                                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(strings.tableAddRow, style = MaterialTheme.typography.labelLarge)
                                }
                                TextButton(
                                    onClick = { addTableColumn() },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    colors = ButtonDefaults.textButtonColors(contentColor = colors.secondary),
                                ) {
                                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(strings.tableAddColumn, style = MaterialTheme.typography.labelLarge)
                                }
                            }
                        }
                        Text(
                            text = strings.tableTip,
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 8.dp),
                        )
                        TableEditor(
                            rows = tableRows,
                            readOnly = readOnly,
                            onCellChange = { rowId, column, value ->
                                updateTableCell(rowId, column, value)
                            },
                            onRemoveRow = { rowId -> removeTableRow(rowId) },
                            onRemoveColumn = { column -> removeTableColumn(column) },
                            onMoveRow = { rowId, up -> moveTableRow(rowId, up) },
                        )
                    }

                    if (images.isNotEmpty()) {
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 20.dp, bottom = 12.dp),
                            color = colors.outlineVariant.copy(alpha = 0.65f),
                        )
                        BlockHeader(
                            icon = Icons.Rounded.Image,
                            title = strings.imagesHeader,
                            meta = strings.imageSummary(images.size),
                        )
                        images.forEach { image ->
                            key(image.id) {
                                NoteImageCard(
                                    image = image,
                                    readOnly = readOnly,
                                    imageSupport = imageSupport,
                                    onCaptionChange = { caption ->
                                        recordEdit("image-caption")
                                        images = images.map {
                                            if (it.id == image.id) it.copy(caption = caption) else it
                                        }
                                    },
                                    onRemove = {
                                        recordEdit("image", true)
                                        images = images.filterNot { it.id == image.id }
                                    },
                                )
                            }
                        }
                    }

                    if (attachments.isNotEmpty()) {
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 20.dp, bottom = 12.dp),
                            color = colors.outlineVariant.copy(alpha = 0.65f),
                        )
                        BlockHeader(
                            icon = Icons.Rounded.AttachFile,
                            title = strings.attachmentSection,
                            meta = "${attachments.size}",
                        )
                        attachments.forEach { item ->
                            key(item.id) {
                                AttachmentCard(
                                    item = item,
                                    readOnly = readOnly,
                                    attachmentSupport = attachmentSupport,
                                    onOpen = { attachmentSupport?.openAttachment(item.id, item.mime) },
                                    onCaptionChange = { caption ->
                                        recordEdit("attachment-caption")
                                        attachments = attachments.map {
                                            if (it.id == item.id) it.copy(caption = caption) else it
                                        }
                                    },
                                    onRemove = { removeAttachment(item) },
                                )
                            }
                        }
                    }

                    if (recordingAudio) {
                        Spacer(Modifier.height(14.dp))
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = colors.errorContainer,
                            contentColor = colors.onErrorContainer,
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 14.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(Icons.Rounded.Mic, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(strings.recordingAudio, style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
                                TextButton(onClick = { toggleAudioRecording() }) {
                                    Text(strings.stopRecording, color = colors.onErrorContainer)
                                }
                            }
                        }
                    }

                    if (!readOnly) {
                        Spacer(Modifier.height(22.dp))
                        Surface(
                            onClick = { insertMenuOpen = !insertMenuOpen },
                            shape = CircleShape,
                            color = if (insertMenuOpen) colors.primaryContainer else colors.surfaceContainerLow,
                            contentColor = if (insertMenuOpen) colors.onPrimaryContainer else colors.onSecondary,
                            border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.8f)),
                        ) {
                            Box(modifier = Modifier.size(42.dp), contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.AttachFile,
                                    contentDescription = strings.attachmentSection,
                                    modifier = Modifier.size(21.dp),
                                )
                            }
                        }
                        AnimatedVisibility(
                            visible = insertMenuOpen,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically(),
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    if (attachmentSupport != null) {
                                        InsertChip(Icons.Rounded.Image, strings.addImage, Modifier.weight(1f)) {
                                            insertMenuOpen = false
                                            addImageAttachment()
                                        }
                                        InsertChip(Icons.Rounded.InsertDriveFile, strings.addFile, Modifier.weight(1f)) {
                                            insertMenuOpen = false
                                            addFileAttachment()
                                        }
                                    }
                                    InsertChip(Icons.Rounded.TableChart, strings.blockTable, Modifier.weight(1f)) {
                                        insertMenuOpen = false
                                        addTable()
                                    }
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    InsertChip(Icons.Rounded.Checklist, strings.blockChecklist, Modifier.weight(1f)) {
                                        insertMenuOpen = false
                                        addChecklistAfter(null)
                                    }
                                    if (attachmentSupport != null) {
                                        InsertChip(
                                            icon = if (recordingAudio) Icons.Rounded.StopCircle else Icons.Rounded.Mic,
                                            label = if (recordingAudio) strings.stopRecording else strings.voiceNote,
                                            modifier = Modifier.weight(1f),
                                        ) {
                                            insertMenuOpen = false
                                            toggleAudioRecording()
                                        }
                                    }
                                    InsertChip(Icons.Rounded.Alarm, strings.reminder, Modifier.weight(1f)) {
                                        insertMenuOpen = false
                                        reminderDialogOpen = true
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (reminderDialogOpen) {
        ReminderDialog(
            reminderAt = note.reminderAt,
            onSetReminder = onSetReminder,
            onDismiss = { reminderDialogOpen = false },
        )
    }
    if (tagsDialogOpen) {
        TagsDialog(
            tags = tags,
            tagInput = tagInput,
            onTagInputChange = { tagInput = it.replace('\n', ' ').replace('\r', ' ').take(32) },
            onAddTag = { addTag(it) },
            onRemoveTag = { removeTag(it) },
            onDismiss = { tagsDialogOpen = false },
        )
    }
}

@Composable
private fun InsertChip(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = colors.surfaceContainerLow,
        contentColor = colors.onSurface,
        border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.85f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(17.dp), tint = colors.secondary)
            Spacer(Modifier.width(6.dp))
            Text(text = label, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun BlockHeader(
    icon: ImageVector,
    title: String,
    meta: String? = null,
    addLabel: String? = null,
    onAdd: (() -> Unit)? = null,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = colors.secondary,
            modifier = Modifier.size(17.dp),
        )
        Spacer(Modifier.width(7.dp))
        Text(
            text = title.uppercase(strings.locale),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = colors.onSurfaceVariant,
        )
        if (meta != null) {
            Spacer(Modifier.width(8.dp))
            Text(
                text = meta,
                style = MaterialTheme.typography.labelMedium,
                color = colors.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
        } else {
            Spacer(Modifier.weight(1f))
        }
        if (addLabel != null && onAdd != null) {
            TextButton(
                onClick = onAdd,
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                colors = ButtonDefaults.textButtonColors(contentColor = colors.secondary),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
                Spacer(Modifier.width(4.dp))
                Text(addLabel, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
private fun TableEditor(
    rows: List<TableRow>,
    readOnly: Boolean,
    onCellChange: (rowId: String, columnIndex: Int, value: String) -> Unit,
    onRemoveRow: (rowId: String) -> Unit,
    onRemoveColumn: (Int) -> Unit,
    onMoveRow: (String, Boolean) -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    Column(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        if (!readOnly) {
            val columns = rows.maxOfOrNull { it.cells.size } ?: 0
            if (columns > 1) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Spacer(Modifier.width(36.dp))
                    repeat(columns) { columnIndex ->
                        Box(
                            modifier = Modifier.width(104.dp),
                            contentAlignment = Alignment.CenterEnd,
                        ) {
                            IconButton(
                                onClick = { onRemoveColumn(columnIndex) },
                                modifier = Modifier.size(28.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "${strings.tableRemoveColumn}: ${strings.tableColumnLabel(columnIndex)}",
                                    modifier = Modifier.size(15.dp),
                                    tint = colors.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }
        }
        rows.forEachIndexed { rowIndex, row ->
            key(row.id) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    if (!readOnly) {
                        DragReorderHandle(
                            onMoveUp = { onMoveRow(row.id, true) },
                            onMoveDown = { onMoveRow(row.id, false) },
                            modifier = Modifier.padding(end = 0.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                    }
                    row.cells.forEachIndexed { columnIndex, cell ->
                        key(columnIndex) {
                            val header = rowIndex == 0
                            Surface(
                                modifier = Modifier.width(104.dp),
                                shape = RoundedCornerShape(8.dp),
                                color = if (header) {
                                    colors.primaryContainer.copy(alpha = 0.55f)
                                } else {
                                    colors.surfaceContainerLow
                                },
                                border = BorderStroke(
                                    1.dp,
                                    if (header) {
                                        colors.primary.copy(alpha = 0.45f)
                                    } else {
                                        colors.outlineVariant.copy(alpha = 0.9f)
                                    },
                                ),
                            ) {
                                BasicTextField(
                                    value = cell,
                                    onValueChange = { value ->
                                        if (!readOnly) {
                                            onCellChange(
                                                row.id,
                                                columnIndex,
                                                value.replace('\n', ' ').replace('\r', ' '),
                                            )
                                        }
                                    },
                                    enabled = !readOnly,
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 44.dp)
                                        .padding(horizontal = 10.dp, vertical = 11.dp),
                                    textStyle = (if (header) {
                                        MaterialTheme.typography.labelLarge
                                    } else {
                                        MaterialTheme.typography.bodyMedium
                                    }).copy(
                                        color = colors.onSurface,
                                        fontWeight = if (header) FontWeight.SemiBold else FontWeight.Normal,
                                    ),
                                    cursorBrush = SolidColor(colors.primary),
                                    keyboardOptions = KeyboardOptions(
                                        capitalization = if (header) {
                                            KeyboardCapitalization.Words
                                        } else {
                                            KeyboardCapitalization.Sentences
                                        },
                                    ),
                                    decorationBox = { innerTextField ->
                                        Box(contentAlignment = Alignment.CenterStart) {
                                            if (cell.isEmpty() && header) {
                                                Text(
                                                    text = strings.tableHeaderRow,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = colors.onSurfaceVariant.copy(alpha = 0.55f),
                                                )
                                            }
                                            innerTextField()
                                        }
                                    },
                                )
                            }
                        }
                    }
                    if (!readOnly) {
                        IconButton(
                            onClick = { onRemoveRow(row.id) },
                            modifier = Modifier.size(36.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = strings.tableRemoveRow,
                                modifier = Modifier.size(17.dp),
                                tint = colors.onSurfaceVariant.copy(alpha = 0.65f),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EditorTopBar(
    note: Note,
    folders: List<Folder>,
    saveStatus: SaveStatus,
    showBackButton: Boolean,
    formatBarOpen: Boolean,
    canUndo: Boolean,
    canRedo: Boolean,
    onToggleFormatBar: () -> Unit,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    onBack: () -> Unit,
    onTogglePin: () -> Unit,
    onArchive: () -> Unit,
    onUnarchive: () -> Unit,
    onTrash: () -> Unit,
    onRestore: () -> Unit,
    onDeleteForever: () -> Unit,
    onMoveToFolder: (String?) -> Unit,
    onDuplicate: () -> Unit,
    onOpenTags: () -> Unit,
    onShare: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val readOnly = note.isTrashed
    var actionsOpen by remember(note.id) { mutableStateOf(false) }
    val folderName = note.folderId?.let { id -> folders.firstOrNull { it.id == id }?.name } ?: strings.allNotes

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(
                start = if (showBackButton) 4.dp else 28.dp,
                end = 6.dp,
                top = 6.dp,
                bottom = 2.dp,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (showBackButton) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = strings.backToNotes,
                    tint = colors.onSurface,
                )
            }
        }
        if (!readOnly) {
            SaveStatusIndicator(status = saveStatus, iconOnly = showBackButton)
        } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = null,
                    tint = colors.error,
                    modifier = Modifier.size(15.dp),
                )
                Spacer(Modifier.width(5.dp))
                Text(
                    text = strings.inTrash,
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.error,
                )
            }
        }
        Spacer(Modifier.weight(1f))

        if (!readOnly) {
            IconButton(onClick = onUndo, enabled = canUndo) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Undo,
                    contentDescription = strings.undoAction,
                    tint = if (canUndo) colors.onSurfaceVariant else colors.onSurfaceVariant.copy(alpha = 0.35f),
                )
            }
            IconButton(onClick = onRedo, enabled = canRedo) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Redo,
                    contentDescription = strings.redoAction,
                    tint = if (canRedo) colors.onSurfaceVariant else colors.onSurfaceVariant.copy(alpha = 0.35f),
                )
            }
            IconButton(
                onClick = onToggleFormatBar,
                modifier = Modifier.semantics { contentDescription = strings.formatTools },
            ) {
                Text(
                    text = "Aa",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if (formatBarOpen) colors.primary else colors.onSurfaceVariant,
                )
            }
        }

        Box {
            IconButton(onClick = { actionsOpen = true }) {
                Icon(
                    imageVector = Icons.Rounded.MoreVert,
                    contentDescription = strings.noteActions,
                    tint = colors.onSurfaceVariant,
                )
            }
            DropdownMenu(
                expanded = actionsOpen,
                onDismissRequest = { actionsOpen = false },
                containerColor = colors.surfaceContainerHigh,
            ) {
                if (!readOnly) {
                    EditorMenuItem(
                        label = if (note.isPinned) strings.unpinNote else strings.pinNote,
                        icon = Icons.Rounded.PushPin,
                    ) {
                        actionsOpen = false
                        onTogglePin()
                    }
                    EditorMenuItem(strings.tagsSection, Icons.AutoMirrored.Rounded.Label) {
                        actionsOpen = false
                        onOpenTags()
                    }
                    EditorMenuItem(strings.duplicateNote, Icons.Rounded.ContentCopy) {
                        actionsOpen = false
                        onDuplicate()
                    }
                    HorizontalDivider()
                    Text(
                        text = folderName,
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                    DropdownMenuItem(
                        text = { Text(strings.allNotes) },
                        leadingIcon = {
                            if (note.folderId == null) {
                                Icon(Icons.Rounded.Check, contentDescription = strings.selected)
                            } else {
                                Spacer(Modifier.size(24.dp))
                            }
                        },
                        onClick = {
                            actionsOpen = false
                            onMoveToFolder(null)
                        },
                    )
                    folders.forEach { folder ->
                        DropdownMenuItem(
                            text = { Text(folder.name) },
                            leadingIcon = {
                                if (note.folderId == folder.id) {
                                    Icon(Icons.Rounded.Check, contentDescription = strings.selected)
                                } else {
                                    Spacer(Modifier.size(24.dp))
                                }
                            },
                            onClick = {
                                actionsOpen = false
                                onMoveToFolder(folder.id)
                            },
                        )
                    }
                    HorizontalDivider()
                }
                if (readOnly) {
                    EditorMenuItem(strings.restore, Icons.Rounded.RestoreFromTrash) {
                        actionsOpen = false
                        onRestore()
                    }
                    EditorMenuItem(
                        label = strings.deleteForever,
                        icon = Icons.Rounded.DeleteForever,
                        tint = colors.error,
                    ) {
                        actionsOpen = false
                        onDeleteForever()
                    }
                } else {
                    if (note.isArchived) {
                        EditorMenuItem(strings.unarchive, Icons.Rounded.Unarchive) {
                            actionsOpen = false
                            onUnarchive()
                        }
                    } else {
                        EditorMenuItem(strings.archiveAction, Icons.Rounded.Archive) {
                            actionsOpen = false
                            onArchive()
                        }
                    }
                    EditorMenuItem(
                        label = strings.moveToTrash,
                        icon = Icons.Rounded.DeleteOutline,
                        tint = colors.error,
                    ) {
                        actionsOpen = false
                        onTrash()
                    }
                }
                EditorMenuItem(strings.shareNote, Icons.Rounded.Share) {
                    actionsOpen = false
                    onShare()
                }
            }
        }
    }
}

@Composable
private fun SaveStatusIndicator(status: SaveStatus, iconOnly: Boolean) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    Row(
        modifier = Modifier.padding(horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        when (status) {
            SaveStatus.Saving -> CircularProgressIndicator(
                modifier = Modifier.size(13.dp),
                strokeWidth = 1.8.dp,
                color = colors.onSurfaceVariant,
            )
            SaveStatus.Saved -> Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = if (iconOnly) strings.savedOnDeviceStatus else null,
                tint = colors.tertiary,
                modifier = Modifier.size(15.dp),
            )
        }
        if (!iconOnly) {
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (status == SaveStatus.Saving) strings.saving else strings.savedOnDeviceStatus,
                style = MaterialTheme.typography.labelMedium,
                color = colors.onSurfaceVariant,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun FolderMenuItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val strings = LocalStrings.current
    DropdownMenuItem(
        text = {
            Text(
                text = label,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            )
        },
        leadingIcon = {
            if (selected) {
                Icon(Icons.Rounded.Check, contentDescription = strings.currentFolder)
            } else {
                Spacer(Modifier.size(24.dp))
            }
        },
        onClick = onClick,
    )
}

@Composable
private fun EditorMenuItem(
    label: String,
    icon: ImageVector,
    tint: Color = Color.Unspecified,
    onClick: () -> Unit,
) {
    DropdownMenuItem(
        text = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (tint == Color.Unspecified) MaterialTheme.colorScheme.onSurfaceVariant else tint,
            )
        },
        onClick = onClick,
    )
}

@Composable
private fun EditorBanner(
    text: String,
    primaryLabel: String,
    onPrimary: () -> Unit,
    secondaryLabel: String? = null,
    onSecondary: (() -> Unit)? = null,
    destructive: Boolean = false,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = colors.surfaceContainerHigh,
        contentColor = colors.onSurface,
    ) {
        if (destructive) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 14.dp, end = 6.dp, top = 10.dp, bottom = 4.dp),
            ) {
                Text(text = text, style = MaterialTheme.typography.bodySmall)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (secondaryLabel != null && onSecondary != null) {
                        TextButton(
                            onClick = onSecondary,
                            colors = ButtonDefaults.textButtonColors(contentColor = colors.error),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        ) {
                            Text(secondaryLabel, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                    TextButton(
                        onClick = onPrimary,
                        colors = ButtonDefaults.textButtonColors(contentColor = colors.secondary),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    ) {
                        Text(primaryLabel, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier.padding(start = 14.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(1f),
                )
                TextButton(
                    onClick = onPrimary,
                    colors = ButtonDefaults.textButtonColors(contentColor = colors.secondary),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                ) {
                    Text(primaryLabel, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ChecklistRow(
    item: ChecklistItem,
    readOnly: Boolean,
    focusRequester: FocusRequester,
    revealRequester: BringIntoViewRequester,
    onCheckedChange: (Boolean) -> Unit,
    onTextChange: (String) -> Unit,
    onRemove: () -> Unit,
    onAddAfter: () -> Unit,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .bringIntoViewRequester(revealRequester)
            .padding(vertical = 1.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (!readOnly) {
            DragReorderHandle(onMoveUp = onMoveUp, onMoveDown = onMoveDown)
            Spacer(Modifier.width(6.dp))
        }
        Checkbox(
            checked = item.isDone,
            onCheckedChange = onCheckedChange,
            enabled = !readOnly,
            colors = CheckboxDefaults.colors(
                checkedColor = colors.primary,
                checkmarkColor = colors.onPrimary,
                uncheckedColor = colors.outline,
                disabledCheckedColor = colors.primary.copy(alpha = 0.5f),
                disabledUncheckedColor = colors.outline.copy(alpha = 0.5f),
            ),
        )
        BasicTextField(
            value = item.text,
            onValueChange = { if (!readOnly) onTextChange(it.replace('\n', ' ').replace('\r', ' ')) },
            enabled = !readOnly,
            modifier = Modifier
                .weight(1f)
                .focusRequester(focusRequester)
                .onPreviewKeyEvent { event ->
                    if (readOnly || event.type != KeyEventType.KeyDown) {
                        false
                    } else {
                        when (event.key) {
                            Key.Backspace -> if (item.text.isEmpty()) {
                                onRemove()
                                true
                            } else {
                                false
                            }
                            Key.Enter, Key.NumPadEnter -> {
                                onAddAfter()
                                true
                            }
                            else -> false
                        }
                    }
                },
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                color = if (item.isDone) colors.onSurfaceVariant else colors.onSurface,
                textDecoration = if (item.isDone) TextDecoration.LineThrough else null,
            ),
            cursorBrush = SolidColor(colors.primary),
            maxLines = 4,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences,
                imeAction = ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(onNext = { if (!readOnly) onAddAfter() }),
            decorationBox = { innerTextField ->
                Box(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
                    if (item.text.isEmpty()) {
                        Text(
                            text = strings.listItemHint,
                            style = MaterialTheme.typography.bodyLarge,
                            color = colors.onSurfaceVariant.copy(alpha = 0.48f),
                        )
                    }
                    innerTextField()
                }
            },
        )
        if (!readOnly) {
            IconButton(
                onClick = onRemove,
                modifier = Modifier.size(36.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = strings.removeListItem,
                    modifier = Modifier.size(17.dp),
                    tint = colors.onSurfaceVariant.copy(alpha = 0.65f),
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun TextListRow(
    marker: String,
    text: String,
    readOnly: Boolean,
    focusRequester: FocusRequester,
    revealRequester: BringIntoViewRequester,
    onTextChange: (String) -> Unit,
    onRemove: () -> Unit,
    onAddAfter: () -> Unit,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .bringIntoViewRequester(revealRequester)
            .padding(vertical = 1.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (!readOnly) {
            DragReorderHandle(onMoveUp = onMoveUp, onMoveDown = onMoveDown)
            Spacer(Modifier.width(6.dp))
        }
        Text(
            text = marker,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
            color = colors.secondary,
            modifier = Modifier.width(26.dp),
        )
        BasicTextField(
            value = text,
            onValueChange = { if (!readOnly) onTextChange(it.replace('\n', ' ').replace('\r', ' ')) },
            enabled = !readOnly,
            modifier = Modifier
                .weight(1f)
                .focusRequester(focusRequester)
                .onPreviewKeyEvent { event ->
                    if (readOnly || event.type != KeyEventType.KeyDown) {
                        false
                    } else {
                        when (event.key) {
                            Key.Backspace -> if (text.isEmpty()) {
                                onRemove()
                                true
                            } else {
                                false
                            }
                            Key.Enter, Key.NumPadEnter -> {
                                onAddAfter()
                                true
                            }
                            else -> false
                        }
                    }
                },
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = colors.onSurface),
            cursorBrush = SolidColor(colors.primary),
            maxLines = 4,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences,
                imeAction = ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(onNext = { if (!readOnly) onAddAfter() }),
            decorationBox = { innerTextField ->
                Box(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
                    if (text.isEmpty()) {
                        Text(
                            text = strings.listItemHint,
                            style = MaterialTheme.typography.bodyLarge,
                            color = colors.onSurfaceVariant.copy(alpha = 0.48f),
                        )
                    }
                    innerTextField()
                }
            },
        )
        if (!readOnly) {
            IconButton(
                onClick = onRemove,
                modifier = Modifier.size(36.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = strings.removeListItem,
                    modifier = Modifier.size(17.dp),
                    tint = colors.onSurfaceVariant.copy(alpha = 0.65f),
                )
            }
        }
    }
}

/** Right-hand placeholder on medium and expanded layouts when no note is selected. */
@Composable
fun EditorPlaceholder(
    modifier: Modifier = Modifier,
    showHint: Boolean = true,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    Box(
        modifier = modifier.fillMaxSize().background(colors.surface),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp).widthIn(max = 340.dp),
        ) {
            PaperSheetsIllustration(modifier = Modifier.size(width = 200.dp, height = 160.dp))
            Spacer(Modifier.height(14.dp))
            Text(
                text = strings.placeholderTitle,
                style = MaterialTheme.typography.headlineSmall,
                color = colors.onSurface,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = strings.placeholderMessage,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            if (showHint) {
                Spacer(Modifier.height(18.dp))
                Text(
                    text = strings.placeholderShortcut,
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.onSurfaceVariant.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}


@Composable
private fun EditorFormattingBar(
    onHeading: () -> Unit,
    onBold: () -> Unit,
    onItalic: () -> Unit,
    onStrike: () -> Unit,
    onBullets: () -> Unit,
    onNumbered: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = colors.surfaceContainerLow,
        border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.7f)),
    ) {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            FormatButton(Icons.Rounded.Title, strings.formatHeading, onHeading)
            FormatButton(Icons.Rounded.FormatBold, strings.formatBold, onBold)
            FormatButton(Icons.Rounded.FormatItalic, strings.formatItalic, onItalic)
            FormatButton(Icons.Rounded.FormatStrikethrough, strings.formatStrike, onStrike)
            Spacer(Modifier.width(4.dp))
            Surface(
                modifier = Modifier.width(1.dp).height(22.dp),
                color = colors.outlineVariant.copy(alpha = 0.7f),
            ) {}
            Spacer(Modifier.width(4.dp))
            FormatButton(Icons.AutoMirrored.Rounded.FormatListBulleted, strings.blockBullets, onBullets)
            FormatButton(Icons.Rounded.FormatListNumbered, strings.blockNumbered, onNumbered)
        }
    }
}

@Composable
private fun FormatButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
) {
    val colors = MaterialTheme.colorScheme
    IconButton(onClick = onClick, enabled = enabled, modifier = Modifier.size(38.dp)) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(19.dp),
            tint = if (enabled) colors.onSurfaceVariant else colors.onSurfaceVariant.copy(alpha = 0.35f),
        )
    }
}

@Composable
private fun ReminderDialog(
    reminderAt: Long?,
    onSetReminder: (Long?) -> Unit,
    onDismiss: () -> Unit,
) {
    val strings = LocalStrings.current
    val now = System.currentTimeMillis()
    val tomorrowNine = ZonedDateTime.now()
        .plusDays(1)
        .withHour(9)
        .withMinute(0)
        .withSecond(0)
        .withNano(0)
        .toInstant()
        .toEpochMilli()
    val presets = listOf(
        strings.reminderInOneHour to now + 60 * 60 * 1000L,
        strings.reminderInThreeHours to now + 3 * 60 * 60 * 1000L,
        strings.reminderTomorrow to tomorrowNine,
        strings.reminderNextWeek to now + 7 * 24 * 60 * 60 * 1000L,
    )
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(strings.reminder) },
        text = {
            Column {
                if (reminderAt != null) {
                    Text(
                        text = formatDateTime(reminderAt, strings, ZoneId.systemDefault()),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp),
                    )
                    TextButton(onClick = {
                        onSetReminder(null)
                        onDismiss()
                    }) {
                        Text(strings.clearReminder)
                    }
                }
                presets.forEach { (label, at) ->
                    DropdownMenuItem(
                        text = { Text(label) },
                        leadingIcon = { Icon(Icons.Rounded.Alarm, contentDescription = null) },
                        onClick = {
                            onSetReminder(at)
                            onDismiss()
                        },
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp),
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        },
    )
}

@Composable
private fun TagsDialog(
    tags: List<String>,
    tagInput: String,
    onTagInputChange: (String) -> Unit,
    onAddTag: (String) -> Unit,
    onRemoveTag: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(strings.tagsSection) },
        text = {
            Column {
                if (tags.isNotEmpty()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        tags.forEach { tag ->
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = colors.surfaceContainerHigh,
                                contentColor = colors.onSurface,
                            ) {
                                Row(
                                    modifier = Modifier.padding(start = 10.dp, end = 2.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = "#$tag",
                                        style = MaterialTheme.typography.labelMedium,
                                        modifier = Modifier.padding(vertical = 5.dp),
                                    )
                                    IconButton(
                                        onClick = { onRemoveTag(tag) },
                                        modifier = Modifier.size(26.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Close,
                                            contentDescription = strings.removeTag,
                                            modifier = Modifier.size(14.dp),
                                            tint = colors.onSurfaceVariant,
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        color = colors.surfaceContainerLow,
                        border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.85f)),
                    ) {
                        Box(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                            if (tagInput.isEmpty()) {
                                Text(
                                    text = strings.tagNameLabel,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = colors.onSurfaceVariant.copy(alpha = 0.55f),
                                )
                            }
                            BasicTextField(
                                value = tagInput,
                                onValueChange = onTagInputChange,
                                singleLine = true,
                                textStyle = MaterialTheme.typography.bodyMedium.copy(color = colors.onSurface),
                                cursorBrush = SolidColor(colors.primary),
                                keyboardOptions = KeyboardOptions(
                                    capitalization = KeyboardCapitalization.None,
                                    imeAction = ImeAction.Done,
                                ),
                                keyboardActions = KeyboardActions(onDone = { onAddTag(tagInput) }),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                    Spacer(Modifier.width(6.dp))
                    IconButton(
                        onClick = { onAddTag(tagInput) },
                        enabled = tagInput.isNotBlank(),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = strings.addTag,
                            tint = if (tagInput.isNotBlank()) colors.primary else colors.onSurfaceVariant.copy(alpha = 0.4f),
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(strings.done) }
        },
    )
}

@Composable
private fun AttachmentCard(
    item: NoteAttachment,
    readOnly: Boolean,
    attachmentSupport: AttachmentSupport?,
    onOpen: () -> Unit,
    onCaptionChange: (String) -> Unit,
    onRemove: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val isImage = item.kind == AttachmentKind.IMAGE
    val isAudio = item.kind == AttachmentKind.AUDIO
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Surface(
            onClick = onOpen,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = colors.surfaceContainerLow,
            border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.75f)),
        ) {
            if (isImage) {
                val bitmap = remember(item.id) { attachmentSupport?.loadImage(item.id) }
                Box(
                    modifier = Modifier.fillMaxWidth().heightIn(min = 120.dp, max = 260.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    if (bitmap != null) {
                        Image(
                            bitmap = bitmap,
                            contentDescription = item.caption.ifBlank { item.fileName },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 120.dp, max = 260.dp).clip(RoundedCornerShape(14.dp)),
                            contentScale = ContentScale.Fit,
                        )
                    } else {
                        Text(
                            text = strings.imagePreviewUnavailable,
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp),
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 4.dp, top = 10.dp, bottom = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = if (isAudio) Icons.Rounded.Mic else Icons.Rounded.InsertDriveFile,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp),
                        tint = colors.secondary,
                    )
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.fileName.ifBlank { item.mime },
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = buildString {
                                append(formatFileSize(item.sizeBytes))
                                if (item.durationMs > 0L) {
                                    append(" · ")
                                    append(formatDuration(item.durationMs))
                                }
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.onSurfaceVariant,
                        )
                    }
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (isImage) {
                Box(modifier = Modifier.weight(1f).padding(horizontal = 4.dp)) {
                    if (item.caption.isEmpty()) {
                        Text(
                            text = strings.imageCaptionHint,
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant.copy(alpha = 0.55f),
                        )
                    }
                    BasicTextField(
                        value = item.caption,
                        onValueChange = { if (!readOnly) onCaptionChange(it.replace('\n', ' ').replace('\r', ' ')) },
                        enabled = !readOnly,
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodySmall.copy(color = colors.onSurfaceVariant),
                        cursorBrush = SolidColor(colors.primary),
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            } else {
                Spacer(Modifier.weight(1f))
            }
            if (!readOnly) {
                IconButton(onClick = onRemove, modifier = Modifier.size(34.dp)) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = strings.removeImage,
                        modifier = Modifier.size(16.dp),
                        tint = colors.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

private fun annotationPalette(name: String): Color = when (name) {
    "green" -> Color(0xFF9BD67A)
    "blue" -> Color(0xFF7FB8F0)
    "pink" -> Color(0xFFF29BC0)
    "purple" -> Color(0xFFB8A0F0)
    else -> Color(0xFFF5D45C)
}

private fun formatFileSize(bytes: Long): String = when {
    bytes <= 0L -> ""
    bytes < 1024L -> "$bytes B"
    bytes < 1024L * 1024L -> String.format(Locale.US, "%.1f KB", bytes / 1024.0)
    else -> String.format(Locale.US, "%.1f MB", bytes / (1024.0 * 1024.0))
}

private fun formatDuration(ms: Long): String {
    val totalSeconds = (ms / 1000L).coerceAtLeast(0L)
    return String.format(Locale.US, "%d:%02d", totalSeconds / 60L, totalSeconds % 60L)
}

@Composable
private fun NoteImageCard(
    image: NoteImage,
    readOnly: Boolean,
    imageSupport: ImageSupport?,
    onCaptionChange: (String) -> Unit,
    onRemove: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val bitmap = remember(image.id, image.dataBase64) {
        imageSupport?.decodeImage(image.dataBase64)
    }
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth().heightIn(min = 120.dp, max = 260.dp),
            shape = RoundedCornerShape(14.dp),
            color = colors.surfaceContainerLow,
            border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.75f)),
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().heightIn(min = 120.dp, max = 260.dp),
                contentAlignment = Alignment.Center,
            ) {
                if (bitmap != null) {
                    Image(
                        bitmap = bitmap,
                        contentDescription = image.caption.ifBlank { strings.imagesHeader },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 120.dp, max = 260.dp).clip(RoundedCornerShape(14.dp)),
                        contentScale = ContentScale.Fit,
                    )
                } else {
                    Text(
                        text = strings.imagePreviewUnavailable,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp),
                    )
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(modifier = Modifier.weight(1f).padding(horizontal = 4.dp)) {
                if (image.caption.isEmpty()) {
                    Text(
                        text = strings.imageCaptionHint,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.onSurfaceVariant.copy(alpha = 0.55f),
                    )
                }
                BasicTextField(
                    value = image.caption,
                    onValueChange = { if (!readOnly) onCaptionChange(it.replace('\n', ' ').replace('\r', ' ')) },
                    enabled = !readOnly,
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodySmall.copy(color = colors.onSurfaceVariant),
                    cursorBrush = SolidColor(colors.primary),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            if (!readOnly) {
                IconButton(onClick = onRemove, modifier = Modifier.size(34.dp)) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = strings.removeImage,
                        modifier = Modifier.size(16.dp),
                        tint = colors.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
