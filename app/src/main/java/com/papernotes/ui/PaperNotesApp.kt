package com.papernotes.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import com.papernotes.data.Folder
import com.papernotes.data.Note
import com.papernotes.data.NoteCollection
import com.papernotes.data.settings.AppFont
import com.papernotes.data.settings.AppLanguage
import com.papernotes.data.settings.AppSettings
import com.papernotes.data.settings.AppTextScale
import com.papernotes.data.settings.AppTheme
import com.papernotes.data.settings.ThemeMode
import com.papernotes.ui.components.CommandPaletteDialog
import com.papernotes.ui.components.ConfirmDialog
import com.papernotes.ui.components.EditorPlaceholder
import com.papernotes.ui.components.FolderNameDialog
import com.papernotes.ui.components.FolderSidebar
import com.papernotes.ui.components.NoteEditorPane
import com.papernotes.ui.components.NoteListPane
import com.papernotes.ui.components.NewNoteTemplateDialog
import com.papernotes.ui.components.OnboardingDialog
import com.papernotes.ui.components.SettingsDialog
import com.papernotes.ui.components.ShareNoteDialog
import com.papernotes.ui.backup.LocalBackupSupport
import com.papernotes.ui.i18n.LocalStrings
import com.papernotes.ui.i18n.resolve
import com.papernotes.ui.reminders.LocalReminderScheduler
import kotlinx.coroutines.launch

private sealed interface FolderDialogTarget {
    data object Create : FolderDialogTarget
    data class Rename(val folder: Folder) : FolderDialogTarget
}

@Composable
fun PaperNotesApp(
    viewModel: NotesViewModel,
    settings: AppSettings = AppSettings(),
    onThemeModeChange: (ThemeMode) -> Unit = {},
    onThemeChange: (AppTheme) -> Unit = {},
    onFontChange: (AppFont) -> Unit = {},
    onLanguageChange: (AppLanguage) -> Unit = {},
    onTextScaleChange: (AppTextScale) -> Unit = {},
    searchFocusController: SearchFocusController? = null,
    autoOpenBlankNote: Boolean = true,
) {
    val state by viewModel.uiState.collectAsState()
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val currentStrings by rememberUpdatedState(strings)
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val focusManager = LocalFocusManager.current
    val reminderScheduler = LocalReminderScheduler.current
    val backupSupport = LocalBackupSupport.current
    val fallbackSearchRequests = remember { kotlinx.coroutines.flow.MutableStateFlow(0) }
    val searchRequest by (searchFocusController?.requests ?: fallbackSearchRequests).collectAsState()
    val scheduledReminderIds = remember { mutableSetOf<String>() }

    LaunchedEffect(
        reminderScheduler,
        state.data.notes.map { Triple(it.id, it.title.ifBlank { strings.untitledNote }, it.reminderAt) },
    ) {
        val scheduler = reminderScheduler ?: return@LaunchedEffect
        val now = System.currentTimeMillis()
        val active = mutableSetOf<String>()
        state.data.notes.forEach { note ->
            val at = note.reminderAt
            if (at != null && !note.isTrashed && at > now) {
                scheduler.schedule(note.id, note.title.ifBlank { strings.untitledNote }, at)
                active += note.id
            } else {
                scheduler.cancel(note.id)
            }
        }
        (scheduledReminderIds - active).forEach { scheduler.cancel(it) }
        scheduledReminderIds.clear()
        scheduledReminderIds += active
    }

    var folderDialog by remember { mutableStateOf<FolderDialogTarget?>(null) }
    var folderPendingDelete by remember { mutableStateOf<Folder?>(null) }
    var confirmEmptyTrash by remember { mutableStateOf(false) }
    var settingsOpen by remember { mutableStateOf(false) }
    var shareTarget by remember { mutableStateOf<Note?>(null) }
    var commandPaletteOpen by remember { mutableStateOf(false) }

    // Surface action results (archive, trash, restore, folder changes) as snackbars with undo.
    androidx.compose.runtime.LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is NotesEvent.Message -> {
                    val localized = currentStrings
                    val result = snackbarHostState.showSnackbar(
                        message = event.message.resolve(localized),
                        actionLabel = event.actionLabel?.resolve(localized),
                        withDismissAction = event.actionLabel == null,
                        duration = if (event.action != null) {
                            SnackbarDuration.Long
                        } else {
                            SnackbarDuration.Short
                        },
                    )
                    if (result == SnackbarResult.ActionPerformed) event.action?.invoke()
                }
            }
        }
    }

    val selectCollection: (NoteCollection) -> Unit = { collection ->
        focusManager.clearFocus()
        viewModel.selectCollection(collection)
    }
    val selectNote: (String) -> Unit = { id ->
        focusManager.clearFocus()
        viewModel.selectNote(id)
    }
    val newNote: () -> Unit = {
        focusManager.clearFocus()
        viewModel.addNote()
    }
    val duplicateNote: (Note) -> Unit = { note ->
        viewModel.duplicateNote(note.id, strings.copySuffix)
    }

    // Open straight into a blank page so the app is ready for writing, once per session.
    LaunchedEffect(Unit) {
        if (autoOpenBlankNote && state.selectedNoteId == null && state.collection == NoteCollection.All) {
            viewModel.addNote()
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize().background(colors.background)) {
        val compact = maxWidth < 700.dp
        val expanded = maxWidth >= 1000.dp
        // Leaving the wide layout must always show the drawer closed, not half-open.
        LaunchedEffect(expanded) {
            if (!expanded) drawerState.snapTo(DrawerValue.Closed)
        }
        val fabVisible = state.collection != NoteCollection.Archive &&
            state.collection != NoteCollection.Trash
        // Keep snackbars clear of the floating "New note" button.
        val liftSnackbar = fabVisible && (if (compact) state.selectedNoteId == null else true)

        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = !expanded,
            scrimColor = Color.Black.copy(alpha = 0.34f),
            drawerContent = {
                if (!expanded) {
                    ModalDrawerSheet(
                        modifier = Modifier.width(304.dp),
                        drawerShape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp),
                        drawerContainerColor = colors.surfaceContainerLow,
                        drawerContentColor = colors.onSurface,
                    ) {
                        FolderSidebar(
                            data = state.data,
                            collection = state.collection,
                            onSelectCollection = { collection ->
                                selectCollection(collection)
                                scope.launch { drawerState.close() }
                            },
                            onCreateFolder = {
                                scope.launch { drawerState.close() }
                                folderDialog = FolderDialogTarget.Create
                            },
                            onRenameFolder = { folder ->
                                scope.launch { drawerState.close() }
                                folderDialog = FolderDialogTarget.Rename(folder)
                            },
                            onDeleteFolder = { folder ->
                                folderPendingDelete = folder
                            },
                            onOpenSettings = {
                                scope.launch { drawerState.close() }
                                settingsOpen = true
                            },
                            onClose = { scope.launch { drawerState.close() } },
                        )
                    }
                }
            },
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colors.background),
            ) {
                if (expanded) {
                    Box(
                        modifier = Modifier
                            .width(268.dp)
                            .fillMaxHeight()
                            .statusBarsPadding()
                            .navigationBarsPadding(),
                    ) {
                        FolderSidebar(
                            data = state.data,
                            collection = state.collection,
                            onSelectCollection = selectCollection,
                            onCreateFolder = { folderDialog = FolderDialogTarget.Create },
                            onRenameFolder = { folder -> folderDialog = FolderDialogTarget.Rename(folder) },
                            onDeleteFolder = { folder -> folderPendingDelete = folder },
                            onOpenSettings = { settingsOpen = true },
                        )
                    }
                    VerticalDivider(color = colors.outlineVariant.copy(alpha = 0.6f))
                }

                if (compact) {
                    val selected = state.selectedNote
                    if (selected != null) {
                        NoteEditorPane(
                            note = selected,
                            folders = state.data.folders,
                            showBackButton = true,
                            onBack = viewModel::closeNote,
                            onSave = { content ->
                                viewModel.saveNote(selected.id, content)
                            },
                            onTogglePin = { pinned -> viewModel.setPinned(selected.id, pinned) },
                            onArchive = { viewModel.archive(selected.id) },
                            onUnarchive = { viewModel.unarchive(selected.id) },
                            onTrash = { viewModel.moveToTrash(selected.id) },
                            onRestore = { viewModel.restoreFromTrash(selected.id) },
                            onDeleteForever = { viewModel.deleteForever(selected.id) },
                            onMoveToFolder = { folderId -> viewModel.moveToFolder(selected.id, folderId) },
                            onShare = { note -> shareTarget = note },
                            onSetReminder = { at -> viewModel.setReminder(selected.id, at) },
onDuplicate = { draft ->
                                viewModel.duplicateNote(selected.id, strings.copySuffix, draft)
                            },
                        )
                    } else {
                        NoteListPane(
                            state = state,
                            showFoldersButton = true,
                            onOpenFolders = { scope.launch { drawerState.open() } },
                            onSelectNote = selectNote,
                            onNewNote = newNote,
                            onNewNoteTemplateWithTitle = { template, title ->
                                viewModel.addNote(template, title)
                            },
                            onOpenCommandPalette = { commandPaletteOpen = true },
                            showBottomBar = true,
                            onQueryChange = viewModel::setQuery,
                            onSortChange = viewModel::setSort,
                            onArchive = { viewModel.archive(it.id) },
                            onUnarchive = { viewModel.unarchive(it.id) },
                            onTrash = { viewModel.moveToTrash(it.id) },
                            onPin = { note, pinned -> viewModel.setPinned(note.id, pinned) },
                            onRestore = { viewModel.restoreFromTrash(it.id) },
                            onDeleteForever = { viewModel.deleteForever(it.id) },
                            onShare = { note -> shareTarget = note },
                            onEmptyTrash = { confirmEmptyTrash = true },
                            onSelectTag = { viewModel.selectTag(it) },
                            onDuplicate = duplicateNote,
                            onMoveNote = { note, up -> viewModel.moveNote(note.id, up) },
                            searchFocusRequest = searchRequest,
                        )
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .width(if (expanded) 372.dp else 336.dp)
                            .fillMaxHeight(),
                    ) {
                        NoteListPane(
                            state = state,
                            showFoldersButton = !expanded,
                            onOpenFolders = { scope.launch { drawerState.open() } },
                            onSelectNote = selectNote,
                            onNewNote = newNote,
                            onNewNoteTemplateWithTitle = { template, title ->
                                viewModel.addNote(template, title)
                            },
                            onOpenCommandPalette = { commandPaletteOpen = true },
                            onQueryChange = viewModel::setQuery,
                            onSortChange = viewModel::setSort,
                            onArchive = { viewModel.archive(it.id) },
                            onUnarchive = { viewModel.unarchive(it.id) },
                            onTrash = { viewModel.moveToTrash(it.id) },
                            onPin = { note, pinned -> viewModel.setPinned(note.id, pinned) },
                            onRestore = { viewModel.restoreFromTrash(it.id) },
                            onDeleteForever = { viewModel.deleteForever(it.id) },
                            onShare = { note -> shareTarget = note },
                            onEmptyTrash = { confirmEmptyTrash = true },
                            onSelectTag = { viewModel.selectTag(it) },
                            onDuplicate = duplicateNote,
                            onMoveNote = { note, up -> viewModel.moveNote(note.id, up) },
                            searchFocusRequest = searchRequest,
                        )
                    }
                    VerticalDivider(color = colors.outlineVariant.copy(alpha = 0.6f))
                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        val selected = state.selectedNote
                        if (selected != null) {
                            NoteEditorPane(
                                note = selected,
                                folders = state.data.folders,
                                showBackButton = false,
                                onBack = viewModel::closeNote,
                                onSave = { content ->
                                    viewModel.saveNote(selected.id, content)
                                },
                                onTogglePin = { pinned -> viewModel.setPinned(selected.id, pinned) },
                                onArchive = { viewModel.archive(selected.id) },
                                onUnarchive = { viewModel.unarchive(selected.id) },
                                onTrash = { viewModel.moveToTrash(selected.id) },
                                onRestore = { viewModel.restoreFromTrash(selected.id) },
                                onDeleteForever = { viewModel.deleteForever(selected.id) },
                                onMoveToFolder = { folderId ->
                                    viewModel.moveToFolder(selected.id, folderId)
                                },
                                onShare = { note -> shareTarget = note },
                                onSetReminder = { at -> viewModel.setReminder(selected.id, at) },
onDuplicate = { draft ->
                                viewModel.duplicateNote(selected.id, strings.copySuffix, draft)
                            },
                            )
                        } else {
                            EditorPlaceholder(
                                showHint = true,
                            )
                        }
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .imePadding()
                .navigationBarsPadding()
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 10.dp,
                    bottom = if (liftSnackbar) 92.dp else 10.dp,
                ),
        ) { data ->
            Snackbar(
                snackbarData = data,
                shape = RoundedCornerShape(16.dp),
                containerColor = colors.inverseSurface,
                contentColor = colors.inverseOnSurface,
                actionColor = colors.inversePrimary,
                dismissActionContentColor = colors.inverseOnSurface,
            )
        }

        // Back closes the open note / clears search on phones, and closes the drawer.
        AppBackHandler(enabled = compact && state.selectedNoteId != null) {
            viewModel.closeNote()
        }
        AppBackHandler(enabled = compact && state.selectedNoteId == null && state.query.isNotEmpty()) {
            focusManager.clearFocus()
            viewModel.clearSearch()
        }
        AppBackHandler(enabled = drawerState.isOpen && !expanded) {
            scope.launch { drawerState.close() }
        }
    }

    if (state.onboardingVisible) {
        OnboardingDialog(onDismiss = viewModel::markOnboardingSeen)
    }

    when (val target = folderDialog) {
        is FolderDialogTarget.Create -> FolderNameDialog(
            title = strings.newFolder,
            confirmLabel = strings.create,
            onDismiss = { folderDialog = null },
            onConfirm = { name -> viewModel.createFolder(name) },
        )
        is FolderDialogTarget.Rename -> FolderNameDialog(
            title = strings.renameFolder,
            confirmLabel = strings.save,
            initialName = target.folder.name,
            onDismiss = { folderDialog = null },
            onConfirm = { name -> viewModel.renameFolder(target.folder.id, name) },
        )
        null -> Unit
    }

    folderPendingDelete?.let { folder ->
        ConfirmDialog(
            title = strings.deleteFolderTitle(folder.name),
            message = strings.deleteFolderMessage,
            confirmLabel = strings.deleteFolder,
            destructive = true,
            onDismiss = { folderPendingDelete = null },
            onConfirm = { viewModel.deleteFolder(folder.id) },
        )
    }

    if (confirmEmptyTrash) {
        val trashCount = state.data.notes.count { it.isTrashed }
        ConfirmDialog(
            title = strings.emptyTrashDialogTitle,
            message = strings.emptyTrashDialogMessage(trashCount),
            confirmLabel = strings.emptyTrashConfirm,
            destructive = true,
            onDismiss = { confirmEmptyTrash = false },
            onConfirm = { viewModel.emptyTrash() },
        )
    }

    if (settingsOpen) {
        SettingsDialog(
            settings = settings,
            onThemeModeChange = onThemeModeChange,
            onThemeChange = onThemeChange,
            onFontChange = onFontChange,
            onLanguageChange = onLanguageChange,
            onTextScaleChange = onTextScaleChange,
            onExportBackup = {
                backupSupport?.exportBackup(
                    json = viewModel.exportBackupJson(),
                    suggestedName = "papernotes-backup-${System.currentTimeMillis()}.json",
                    onError = viewModel::reportBackupExportFailure,
                )
            },
            onImportBackup = {
                backupSupport?.importBackup(
                    onLoaded = { raw ->
                        if (raw != null) viewModel.importBackup(raw)
                    },
                    onError = viewModel::reportBackupFailure,
                )
            },
            onDismiss = { settingsOpen = false },
        )
    }

    if (commandPaletteOpen) {
        CommandPaletteDialog(
            notes = state.data.notes.filterNot { it.isTrashed },
            onDismiss = { commandPaletteOpen = false },
            onSelectNote = { id -> selectNote(id) },
            onNewNote = { template, title ->
                focusManager.clearFocus()
                viewModel.addNote(template, title)
            },
            onOpenFolders = { scope.launch { drawerState.open() } },
            onOpenSettings = { settingsOpen = true },
        )
    }

    shareTarget?.let { note ->
        ShareNoteDialog(
            note = note,
            folderName = state.data.folderName(note.folderId),
            onDismiss = { shareTarget = null },
        )
    }
}
