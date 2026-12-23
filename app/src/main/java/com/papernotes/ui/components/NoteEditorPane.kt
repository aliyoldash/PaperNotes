package com.papernotes.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.RestoreFromTrash
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Unarchive
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.papernotes.data.ChecklistItem
import com.papernotes.data.Folder
import com.papernotes.data.Note
import com.papernotes.ui.i18n.LocalStrings
import com.papernotes.ui.util.formatEditedLine
import com.papernotes.ui.util.formatTrashedLine
import kotlinx.coroutines.delay
import java.util.UUID

private enum class SaveStatus { Saved, Saving }

private data class EditorDraft(
    val title: String,
    val body: String,
    val checklist: List<ChecklistItem>,
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NoteEditorPane(
    note: Note,
    folders: List<Folder>,
    showBackButton: Boolean,
    onBack: () -> Unit,
    onSave: (title: String, body: String, checklist: List<ChecklistItem>) -> Unit,
    onTogglePin: (Boolean) -> Unit,
    onArchive: () -> Unit,
    onUnarchive: () -> Unit,
    onTrash: () -> Unit,
    onRestore: () -> Unit,
    onDeleteForever: () -> Unit,
    onMoveToFolder: (String?) -> Unit,
    onShare: (Note) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val noteId = note.id
    val readOnly = note.isTrashed

    var title by remember(noteId) { mutableStateOf(note.title) }
    var body by remember(noteId) { mutableStateOf(note.body) }
    var checklist by remember(noteId) { mutableStateOf(note.checklist) }
    var pendingFocusId by remember(noteId) { mutableStateOf<String?>(null) }
    var saveStatus by remember(noteId) { mutableStateOf(SaveStatus.Saved) }

    val titleFocus = remember(noteId) { FocusRequester() }
    val bodyFocus = remember(noteId) { FocusRequester() }
    val itemFocus = remember(noteId) { mutableMapOf<String, FocusRequester>() }
    val itemReveal = remember(noteId) { mutableMapOf<String, BringIntoViewRequester>() }

    val currentDraft = rememberUpdatedState(
        EditorDraft(
            title = title,
            body = body,
            checklist = checklist.filter { it.text.isNotBlank() },
        ),
    )
    val currentNote = rememberUpdatedState(note)
    val latestSave = rememberUpdatedState(onSave)
    val readOnlyState = rememberUpdatedState(readOnly)

    fun flushDraft() {
        val draft = currentDraft.value
        val saved = currentNote.value
        if (!readOnlyState.value &&
            (draft.title != saved.title ||
                draft.body != saved.body ||
                draft.checklist != saved.checklist)
        ) {
            latestSave.value(draft.title, draft.body, draft.checklist)
        }
    }

    // Autosave shortly after typing pauses.
    LaunchedEffect(noteId, title, body, checklist) {
        if (readOnly) return@LaunchedEffect
        val cleaned = checklist.filter { it.text.isNotBlank() }
        if (title == note.title && body == note.body && cleaned == note.checklist) {
            saveStatus = SaveStatus.Saved
            return@LaunchedEffect
        }
        saveStatus = SaveStatus.Saving
        delay(500)
        onSave(title, body, cleaned)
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
        if (!readOnly && note.title.isBlank() && note.body.isBlank() && note.checklist.isEmpty()) {
            delay(180)
            runCatching { titleFocus.requestFocus() }
        }
    }

    LaunchedEffect(pendingFocusId, checklist) {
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

    fun addItemAfter(afterId: String?) {
        if (readOnly) return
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

    fun removeItem(itemId: String) {
        checklist = checklist.filterNot { it.id == itemId }
        itemFocus.remove(itemId)
        itemReveal.remove(itemId)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.surface),
    ) {
        EditorTopBar(
            note = note,
            folders = folders,
            saveStatus = saveStatus,
            showBackButton = showBackButton,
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
            onShare = {
                flushDraft()
                onShare(
                    note.copy(
                        title = title,
                        body = body,
                        checklist = checklist.filter { it.text.isNotBlank() },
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
                        onValueChange = { if (!readOnly) title = it.replace('\n', ' ') },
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

                    Spacer(Modifier.height(14.dp))

                    BasicTextField(
                        value = body,
                        onValueChange = { if (!readOnly) body = it },
                        enabled = !readOnly,
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(bodyFocus)
                            .defaultMinSize(minHeight = 120.dp),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            color = if (readOnly) colors.onSurface.copy(alpha = 0.85f) else colors.onSurface,
                        ),
                        cursorBrush = SolidColor(colors.primary),
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Sentences,
                        ),
                        decorationBox = { innerTextField ->
                            Box(modifier = Modifier.fillMaxWidth()) {
                                if (body.isEmpty()) {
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

                    if (checklist.isNotEmpty()) {
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 20.dp, bottom = 12.dp),
                            color = colors.outlineVariant.copy(alpha = 0.65f),
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Checklist,
                                contentDescription = null,
                                tint = colors.secondary,
                                modifier = Modifier.size(17.dp),
                            )
                            Spacer(Modifier.width(7.dp))
                            Text(
                                text = strings.editorChecklistHeader.uppercase(strings.locale),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = colors.onSurfaceVariant,
                            )
                            Spacer(Modifier.width(8.dp))
                            val done = checklist.count { it.isDone && it.text.isNotBlank() }
                            val total = checklist.count { it.text.isNotBlank() }
                            Text(
                                text = if (total == 0) {
                                    strings.checklistEmpty
                                } else {
                                    strings.checklistProgress(done, total)
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = colors.onSurfaceVariant,
                            )
                            Spacer(Modifier.weight(1f))
                            if (!readOnly) {
                                TextButton(
                                    onClick = { addItemAfter(null) },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    colors = ButtonDefaults.textButtonColors(contentColor = colors.secondary),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Add,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(strings.addItem, style = MaterialTheme.typography.labelLarge)
                                }
                            }
                        }
                        ChecklistBar(
                            done = checklist.count { it.isDone && it.text.isNotBlank() },
                            total = checklist.count { it.text.isNotBlank() },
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
                                        checklist = checklist.map {
                                            if (it.id == item.id) it.copy(isDone = checked) else it
                                        }
                                    },
                                    onTextChange = { text ->
                                        checklist = checklist.map {
                                            if (it.id == item.id) it.copy(text = text) else it
                                        }
                                    },
                                    onRemove = { removeItem(item.id) },
                                    onAddAfter = { addItemAfter(item.id) },
                                )
                            }
                        }
                    } else if (!readOnly) {
                        Spacer(Modifier.height(18.dp))
                        Surface(
                            onClick = { addItemAfter(null) },
                            shape = RoundedCornerShape(14.dp),
                            color = colors.surfaceContainerLow,
                            contentColor = colors.secondary,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                colors.outlineVariant.copy(alpha = 0.85f),
                            ),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Checklist,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.width(9.dp))
                                Text(
                                    text = strings.turnIntoChecklist,
                                    style = MaterialTheme.typography.labelLarge,
                                )
                            }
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
    onBack: () -> Unit,
    onTogglePin: () -> Unit,
    onArchive: () -> Unit,
    onUnarchive: () -> Unit,
    onTrash: () -> Unit,
    onRestore: () -> Unit,
    onDeleteForever: () -> Unit,
    onMoveToFolder: (String?) -> Unit,
    onShare: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val readOnly = note.isTrashed
    var folderMenuOpen by remember(note.id) { mutableStateOf(false) }
    var actionsOpen by remember(note.id) { mutableStateOf(false) }
    val folderName = note.folderId?.let { id -> folders.firstOrNull { it.id == id }?.name } ?: strings.allNotes

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(
                start = if (showBackButton) 4.dp else 28.dp,
                end = 10.dp,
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
            IconButton(onClick = onTogglePin) {
                Icon(
                    imageVector = Icons.Rounded.PushPin,
                    contentDescription = if (note.isPinned) strings.unpinNote else strings.pinNote,
                    tint = if (note.isPinned) colors.primary else colors.onSurfaceVariant,
                )
            }
            Box {
                Surface(
                    onClick = { folderMenuOpen = true },
                    shape = RoundedCornerShape(50),
                    color = colors.surfaceContainerHigh,
                    contentColor = colors.onSurface,
                ) {
                    Row(
                        modifier = Modifier.padding(start = 10.dp, end = 6.dp, top = 7.dp, bottom = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Folder,
                            contentDescription = null,
                            modifier = Modifier.size(15.dp),
                            tint = colors.onSurfaceVariant,
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = folderName,
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.widthIn(max = if (showBackButton) 64.dp else 118.dp),
                        )
                        Icon(
                            imageVector = Icons.Rounded.ArrowDropDown,
                            contentDescription = strings.moveToFolder,
                            modifier = Modifier.size(18.dp),
                            tint = colors.onSurfaceVariant,
                        )
                    }
                }
                DropdownMenu(
                    expanded = folderMenuOpen,
                    onDismissRequest = { folderMenuOpen = false },
                    containerColor = colors.surfaceContainerHigh,
                ) {
                    FolderMenuItem(
                        label = strings.allNotes,
                        selected = note.folderId == null,
                        onClick = {
                            folderMenuOpen = false
                            onMoveToFolder(null)
                        },
                    )
                    folders.forEach { folder ->
                        FolderMenuItem(
                            label = folder.name,
                            selected = note.folderId == folder.id,
                            onClick = {
                                folderMenuOpen = false
                                onMoveToFolder(folder.id)
                            },
                        )
                    }
                }
            }
        }

        IconButton(onClick = onShare) {
            Icon(
                imageVector = Icons.Rounded.Share,
                contentDescription = strings.shareNote,
                tint = colors.onSurfaceVariant,
            )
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
                EditorMenuItem(strings.shareNote, Icons.Rounded.Share) {
                    actionsOpen = false
                    onShare()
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

/** Right-hand placeholder on medium and expanded layouts when no note is selected. */
@Composable
fun EditorPlaceholder(
    onNewNote: () -> Unit,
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
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = onNewNote,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.primary,
                    contentColor = colors.onPrimary,
                ),
                contentPadding = PaddingValues(horizontal = 22.dp, vertical = 12.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = strings.newNote,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                )
            }
            if (showHint) {
                Spacer(Modifier.height(18.dp))
                Text(
                    text = strings.checklistTip,
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.onSurfaceVariant.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}
