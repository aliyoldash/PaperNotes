package com.papernotes.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.FormatListNumbered
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.RestoreFromTrash
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.automirrored.rounded.Sort
import androidx.compose.material.icons.rounded.Unarchive
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.papernotes.data.Note
import com.papernotes.data.NoteCollection
import com.papernotes.data.NoteSort
import com.papernotes.data.NoteTemplate
import com.papernotes.data.NotesLogic
import com.papernotes.ui.NotesUiState
import com.papernotes.ui.i18n.LocalStrings
import com.papernotes.ui.i18n.collectionSubtitle
import com.papernotes.ui.i18n.collectionTitle
import com.papernotes.ui.util.formatRelativeTime

@Composable
fun NoteListPane(
    state: NotesUiState,
    showFoldersButton: Boolean,
    onOpenFolders: () -> Unit,
    onSelectNote: (String) -> Unit,
    onNewNote: () -> Unit,
    onNewNoteTemplate: (NoteTemplate) -> Unit = { onNewNote() },
    onQueryChange: (String) -> Unit,
    onSortChange: (NoteSort) -> Unit,
    onArchive: (Note) -> Unit,
    onUnarchive: (Note) -> Unit,
    onTrash: (Note) -> Unit,
    onPin: (Note, Boolean) -> Unit,
    onRestore: (Note) -> Unit,
    onDeleteForever: (Note) -> Unit,
    onShare: (Note) -> Unit,
    onEmptyTrash: () -> Unit,
    onSelectTag: (String?) -> Unit = {},
    onDuplicate: (Note) -> Unit = {},
    onMoveNote: (Note, Boolean) -> Unit = { _, _ -> },
    onNewNoteTemplateWithTitle: (NoteTemplate, String?) -> Unit = { template, _ -> onNewNoteTemplate(template) },
    onOpenCommandPalette: () -> Unit = {},
    showBottomBar: Boolean = false,
    searchFocusRequest: Int = 0,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val notes = state.visibleNotes
    val isTrash = state.collection == NoteCollection.Trash
    val isArchive = state.collection == NoteCollection.Archive
    val canCreate = !isTrash && !isArchive
    val tags = remember(state.data.notes) { NotesLogic.allTags(state.data.notes) }
    var localSearchRequest by remember { mutableStateOf(0) }
    val templateList = listOf(
        NoteTemplate.Blank,
        NoteTemplate.Shopping,
        NoteTemplate.Meeting,
        NoteTemplate.Journal,
        NoteTemplate.Project,
    )
    fun templateLabel(template: NoteTemplate): String = when (template) {
        NoteTemplate.Blank -> strings.newNote
        NoteTemplate.Shopping -> strings.templateShopping
        NoteTemplate.Meeting -> strings.templateMeeting
        NoteTemplate.Journal -> strings.templateJournal
        NoteTemplate.Project -> strings.templateProject
    }
    fun templateIcon(template: NoteTemplate) = when (template) {
        NoteTemplate.Blank -> Icons.Rounded.Description
        NoteTemplate.Shopping -> Icons.Rounded.Checklist
        NoteTemplate.Meeting -> Icons.Rounded.FormatListNumbered
        NoteTemplate.Journal -> Icons.AutoMirrored.Rounded.FormatListBulleted
        NoteTemplate.Project -> Icons.Rounded.TableChart
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.surfaceContainerLow),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(start = if (showFoldersButton) 6.dp else 20.dp, end = 8.dp, top = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (showFoldersButton) {
                    IconButton(onClick = onOpenFolders) {
                        Icon(
                            imageVector = Icons.Rounded.Menu,
                            contentDescription = strings.openFolders,
                            tint = colors.onSurface,
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = state.collectionTitle(strings),
                        style = MaterialTheme.typography.headlineSmall,
                        color = colors.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = state.collectionSubtitle(strings),
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                IconButton(onClick = onOpenCommandPalette) {
                    Icon(
                        imageVector = Icons.Rounded.Bolt,
                        contentDescription = strings.commandPalette,
                        tint = colors.onSurfaceVariant,
                    )
                }
                SortMenu(current = state.sort, onSortChange = onSortChange)
                if (isTrash && state.data.notes.any { it.isTrashed }) {
                    IconButton(onClick = onEmptyTrash) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteSweep,
                            contentDescription = strings.emptyTrash,
                            tint = colors.error,
                        )
                    }
                }
            }

            SearchField(
                query = state.query,
                onQueryChange = onQueryChange,
                focusRequest = searchFocusRequest + localSearchRequest,
            )

            if (!isTrash && !isArchive && tags.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(start = 20.dp, end = 20.dp, bottom = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    tags.forEach { (tag, count) ->
                        val selected = state.tagFilter?.equals(tag, ignoreCase = true) == true
                        Surface(
                            onClick = { onSelectTag(if (selected) null else tag) },
                            shape = RoundedCornerShape(50),
                            color = if (selected) colors.primaryContainer else colors.surface,
                            contentColor = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant,
                            border = BorderStroke(
                                1.dp,
                                if (selected) colors.primary else colors.outlineVariant.copy(alpha = 0.75f),
                            ),
                        ) {
                            Text(
                                text = "#$tag · $count",
                                style = MaterialTheme.typography.labelMedium,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                maxLines = 1,
                            )
                        }
                    }
                }
            }

            if (state.isSearching) {
                val count = notes.size
                Text(
                    text = strings.searchResults(count, state.query.trim()),
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 4.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            if (notes.isEmpty()) {
                EmptyListState(
                    state = state,
                    onNewNote = onNewNote,
                    onClearSearch = { onQueryChange("") },
                    modifier = Modifier.weight(1f),
                )
            } else {
                val pinnedAllowed = !state.isSearching &&
                    (state.collection == NoteCollection.All ||
                        state.collection is NoteCollection.InFolder)
                val showFolderChip = state.collection !is NoteCollection.InFolder
                val pinned = if (pinnedAllowed) notes.filter { it.isPinned } else emptyList()
                val rest = if (pinnedAllowed) notes.filterNot { it.isPinned } else notes
                val now = remember(notes) { System.currentTimeMillis() }

                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentPadding = PaddingValues(
                        start = 20.dp,
                        end = 20.dp,
                        top = 6.dp,
                        bottom = if (canCreate) {
                            if (showBottomBar) 184.dp else 112.dp
                        } else if (showBottomBar) 80.dp else 32.dp,
                    ),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (pinned.isNotEmpty()) {
                        item(key = "header-pinned") {
                            ListSectionHeader(strings.pinnedSection)
                        }
                        items(pinned, key = { "pinned-${it.id}" }) { note ->
                            NoteCard(
                                note = note,
                                collection = state.collection,
                                selected = note.id == state.selectedNoteId,
                                folderName = if (showFolderChip) state.data.folderName(note.folderId) else null,
                                now = now,
                                onClick = { onSelectNote(note.id) },
                                onArchive = { onArchive(note) },
                                onUnarchive = { onUnarchive(note) },
                                onTrash = { onTrash(note) },
                                onPin = { pinnedNow -> onPin(note, pinnedNow) },
                                onRestore = { onRestore(note) },
                                onDeleteForever = { onDeleteForever(note) },
                                onShare = { onShare(note) },
                                onDuplicate = { onDuplicate(note) },
                                onMoveUp = { onMoveNote(note, true) },
                                onMoveDown = { onMoveNote(note, false) },
                                reorderEnabled = !isTrash,
                            )
                        }
                        if (rest.isNotEmpty()) {
                            item(key = "header-notes") {
                                ListSectionHeader(strings.notesSection, modifier = Modifier.padding(top = 6.dp))
                            }
                        }
                    }
                    items(rest, key = { "note-${it.id}" }) { note ->
                        NoteCard(
                            note = note,
                            collection = state.collection,
                            selected = note.id == state.selectedNoteId,
                            folderName = if (showFolderChip) state.data.folderName(note.folderId) else null,
                            now = now,
                            onClick = { onSelectNote(note.id) },
                            onArchive = { onArchive(note) },
                            onUnarchive = { onUnarchive(note) },
                            onTrash = { onTrash(note) },
                            onPin = { pinnedNow -> onPin(note, pinnedNow) },
                            onRestore = { onRestore(note) },
                            onDeleteForever = { onDeleteForever(note) },
                            onShare = { onShare(note) },
                            onDuplicate = { onDuplicate(note) },
                            onMoveUp = { onMoveNote(note, true) },
                            onMoveDown = { onMoveNote(note, false) },
                            reorderEnabled = !isTrash,
                        )
                    }
                }
            }
            if (showBottomBar) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = colors.surface,
                    tonalElevation = 2.dp,
                    shadowElevation = 3.dp,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        BottomBarItem(Icons.Rounded.Search, strings.actionSearch) {
                            localSearchRequest++
                        }
                        BottomBarItem(Icons.Rounded.Folder, strings.actionFolders, onOpenFolders)
                        BottomBarItem(Icons.Rounded.Bolt, strings.actionCommands, onOpenCommandPalette)
                    }
                }
            }
        }

        if (canCreate) {
            var menuOpen by remember { mutableStateOf(false) }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .navigationBarsPadding()
                    .padding(end = 20.dp, bottom = if (showBottomBar) 78.dp else 20.dp),
                horizontalAlignment = Alignment.End,
            ) {
                AnimatedVisibility(
                    visible = menuOpen,
                    enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 }),
                    exit = fadeOut() + slideOutVertically(targetOffsetY = { it / 2 }),
                ) {
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        templateList.forEach { template ->
                            ListFabOption(templateIcon(template), templateLabel(template)) {
                                menuOpen = false
                                onNewNoteTemplateWithTitle(template, templateLabel(template))
                            }
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                val rotation by animateFloatAsState(
                    targetValue = if (menuOpen) 45f else 0f,
                    animationSpec = tween(durationMillis = 200),
                    label = "listFabRotation",
                )
                ExtendedFloatingActionButton(
                    onClick = { menuOpen = !menuOpen },
                    shape = RoundedCornerShape(18.dp),
                    containerColor = colors.primary,
                    contentColor = colors.onPrimary,
                    elevation = FloatingActionButtonDefaults.elevation(
                        defaultElevation = 5.dp,
                        pressedElevation = 2.dp,
                    ),
                    icon = {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = if (menuOpen) strings.cancel else strings.newNote,
                            modifier = Modifier.rotate(rotation),
                        )
                    },
                    text = {
                        Text(
                            text = strings.newNote,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                        )
                    },
                )
            }
        }
    }
}

@Composable
private fun BottomBarItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = androidx.compose.ui.graphics.Color.Transparent,
        contentColor = colors.onSurfaceVariant,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(imageVector = icon, contentDescription = label, modifier = Modifier.size(21.dp))
            Spacer(Modifier.height(2.dp))
            Text(text = label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
    }
}

@Composable
private fun ListFabOption(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = colors.surfaceContainerHigh,
        contentColor = colors.onSurface,
        shadowElevation = 2.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = colors.primary)
            Spacer(Modifier.width(8.dp))
            Text(text = label, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun SearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    focusRequest: Int = 0,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(focusRequest) {
        if (focusRequest > 0) {
            runCatching { focusRequester.requestFocus() }
        }
    }
    val trailing: (@Composable () -> Unit)? = if (query.isNotEmpty()) {
        {
            IconButton(onClick = { onQueryChange("") }) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = strings.clearSearch,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    } else {
        null
    }
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .focusRequester(focusRequester)
            .padding(horizontal = 20.dp, vertical = 10.dp),
        placeholder = {
            Text(
                text = strings.searchNotes,
                style = MaterialTheme.typography.bodyMedium,
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
            )
        },
        trailingIcon = trailing,
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        textStyle = MaterialTheme.typography.bodyMedium,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = colors.surface,
            unfocusedContainerColor = colors.surface,
            focusedBorderColor = colors.primary,
            unfocusedBorderColor = colors.outlineVariant,
            cursorColor = colors.primary,
            focusedLeadingIconColor = colors.onSurfaceVariant,
            unfocusedLeadingIconColor = colors.onSurfaceVariant,
            focusedTrailingIconColor = colors.onSurfaceVariant,
            unfocusedTrailingIconColor = colors.onSurfaceVariant,
            focusedPlaceholderColor = colors.onSurfaceVariant,
            unfocusedPlaceholderColor = colors.onSurfaceVariant,
        ),
    )
}

@Composable
private fun SortMenu(
    current: NoteSort,
    onSortChange: (NoteSort) -> Unit,
) {
    var open by remember { mutableStateOf(false) }
    val strings = LocalStrings.current
    Box {
        IconButton(onClick = { open = true }) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.Sort,
                contentDescription = strings.sortNotes,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        DropdownMenu(
            expanded = open,
            onDismissRequest = { open = false },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        ) {
            SortOption(strings.sortByUpdated, NoteSort.Updated, current) {
                open = false
                onSortChange(it)
            }
            SortOption(strings.sortByCreated, NoteSort.Created, current) {
                open = false
                onSortChange(it)
            }
            SortOption(strings.sortByTitle, NoteSort.Title, current) {
                open = false
                onSortChange(it)
            }
            SortOption(strings.sortByManual, NoteSort.Manual, current) {
                open = false
                onSortChange(it)
            }
        }
    }
}

@Composable
private fun SortOption(
    label: String,
    value: NoteSort,
    current: NoteSort,
    onSelect: (NoteSort) -> Unit,
) {
    val strings = LocalStrings.current
    DropdownMenuItem(
        text = {
            Text(
                text = label,
                fontWeight = if (value == current) FontWeight.SemiBold else FontWeight.Normal,
            )
        },
        leadingIcon = {
            if (value == current) {
                Icon(Icons.Rounded.Check, contentDescription = strings.selected)
            } else {
                Spacer(Modifier.size(24.dp))
            }
        },
        onClick = { onSelect(value) },
    )
}

@Composable
private fun ListSectionHeader(text: String, modifier: Modifier = Modifier) {
    val strings = LocalStrings.current
    Text(
        text = text.uppercase(strings.locale),
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(start = 4.dp, top = 2.dp, bottom = 0.dp),
    )
}

@Composable
private fun NoteCard(
    note: Note,
    collection: NoteCollection,
    selected: Boolean,
    folderName: String?,
    now: Long,
    onClick: () -> Unit,
    onArchive: () -> Unit,
    onUnarchive: () -> Unit,
    onTrash: () -> Unit,
    onPin: (Boolean) -> Unit,
    onRestore: () -> Unit,
    onDeleteForever: () -> Unit,
    onShare: () -> Unit,
    onDuplicate: () -> Unit,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    reorderEnabled: Boolean,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    var menuOpen by remember { mutableStateOf(false) }
    val isTrash = collection == NoteCollection.Trash
    val isArchive = collection == NoteCollection.Archive

    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = if (selected) colors.primaryContainer.copy(alpha = 0.55f) else colors.surface,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) colors.primary else colors.outlineVariant.copy(alpha = 0.75f),
        ),
        shadowElevation = 0.dp,
        tonalElevation = 0.dp,
    ) {
        Column(
            modifier = Modifier.padding(start = 16.dp, top = 13.dp, end = 4.dp, bottom = 13.dp),
        ) {
            Row(verticalAlignment = Alignment.Top) {
                if (reorderEnabled) {
                    DragReorderHandle(
                        onMoveUp = onMoveUp,
                        onMoveDown = onMoveDown,
                        modifier = Modifier.padding(end = 8.dp, top = 1.dp),
                    )
                }
                Text(
                    text = note.title.ifBlank { strings.untitledNote },
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f).padding(top = 3.dp),
                )
                if (note.isPinned) {
                    Icon(
                        imageVector = Icons.Rounded.PushPin,
                        contentDescription = strings.pinnedLabel,
                        tint = colors.primary,
                        modifier = Modifier
                            .padding(top = 7.dp, start = 6.dp)
                            .size(15.dp),
                    )
                }
                Box {
                    IconButton(
                        onClick = { menuOpen = true },
                        modifier = Modifier.size(34.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MoreVert,
                            contentDescription = strings.noteOptions,
                            modifier = Modifier.size(19.dp),
                            tint = colors.onSurfaceVariant,
                        )
                    }
                    DropdownMenu(
                        expanded = menuOpen,
                        onDismissRequest = { menuOpen = false },
                        containerColor = colors.surfaceContainerHigh,
                    ) {
                        NoteMenuItem(strings.shareNote, Icons.Rounded.Share) {
                            menuOpen = false
                            onShare()
                        }
                        if (!isTrash) {
                            NoteMenuItem(strings.duplicateNote, Icons.Rounded.Add) {
                                menuOpen = false
                                onDuplicate()
                            }
                            NoteMenuItem(strings.moveUp, Icons.Rounded.ArrowUpward) {
                                menuOpen = false
                                onMoveUp()
                            }
                            NoteMenuItem(strings.moveDown, Icons.Rounded.ArrowDownward) {
                                menuOpen = false
                                onMoveDown()
                            }
                        }
                        if (isTrash) {
                            NoteMenuItem(strings.restore, Icons.Rounded.RestoreFromTrash) {
                                menuOpen = false
                                onRestore()
                            }
                            NoteMenuItem(
                                label = strings.deleteForever,
                                icon = Icons.Rounded.DeleteForever,
                                tint = colors.error,
                            ) {
                                menuOpen = false
                                onDeleteForever()
                            }
                        } else {
                            if (isArchive) {
                                NoteMenuItem(strings.unarchive, Icons.Rounded.Unarchive) {
                                    menuOpen = false
                                    onUnarchive()
                                }
                            } else {
                                NoteMenuItem(
                                    label = if (note.isPinned) strings.unpinNote else strings.pinToTop,
                                    icon = Icons.Rounded.PushPin,
                                ) {
                                    menuOpen = false
                                    onPin(!note.isPinned)
                                }
                                NoteMenuItem(strings.archiveAction, Icons.Rounded.Archive) {
                                    menuOpen = false
                                    onArchive()
                                }
                            }
                            NoteMenuItem(
                                label = strings.moveToTrash,
                                icon = Icons.Rounded.DeleteOutline,
                                tint = colors.error,
                            ) {
                                menuOpen = false
                                onTrash()
                            }
                        }
                    }
                }
            }

            val preview = note.preview
            if (preview.isNotBlank()) {
                Text(
                    text = preview,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(start = 0.dp, end = 14.dp, top = 3.dp),
                )
            }

            if (note.tags.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.padding(end = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    note.tags.take(4).forEach { tag ->
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = colors.surfaceContainerHigh,
                            contentColor = colors.onSurfaceVariant,
                        ) {
                            Text(
                                text = "#$tag",
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                maxLines = 1,
                            )
                        }
                    }
                    if (note.tags.size > 4) {
                        Text(
                            text = "+${note.tags.size - 4}",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.onSurfaceVariant,
                        )
                    }
                }
            }

            if (note.checklistTotal > 0) {
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.padding(end = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ChecklistBar(
                        done = note.checklistDone,
                        total = note.checklistTotal,
                        modifier = Modifier.width(72.dp),
                    )
                    Spacer(Modifier.width(9.dp))
                    Text(
                        text = strings.checklistProgress(note.checklistDone, note.checklistTotal),
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.onSurfaceVariant,
                    )
                }
            }
            val bulletCount = note.bullets.count { it.text.isNotBlank() }
            val numberedCount = note.numbered.count { it.text.isNotBlank() }
            val tableRows = note.tableRows.filter { row -> row.cells.any { it.isNotBlank() } }
            if (bulletCount > 0) {
                Spacer(Modifier.height(8.dp))
                NoteSummaryRow(
                    icon = Icons.AutoMirrored.Rounded.FormatListBulleted,
                    text = strings.bulletsSummary(bulletCount),
                )
            }
            if (numberedCount > 0) {
                Spacer(Modifier.height(6.dp))
                NoteSummaryRow(
                    icon = Icons.Rounded.FormatListNumbered,
                    text = strings.numberedSummary(numberedCount),
                )
            }
            if (tableRows.isNotEmpty()) {
                Spacer(Modifier.height(6.dp))
                NoteSummaryRow(
                    icon = Icons.Rounded.TableChart,
                    text = strings.tableSummary(
                        tableRows.size,
                        tableRows.maxOf { it.cells.size }.coerceAtLeast(1),
                    ),
                )
            }
            if (note.images.isNotEmpty()) {
                Spacer(Modifier.height(6.dp))
                NoteSummaryRow(
                    icon = Icons.Rounded.Image,
                    text = strings.imageSummary(note.images.size),
                )
            }

            Spacer(Modifier.height(11.dp))
            Row(
                modifier = Modifier.padding(end = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (folderName != null) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(colors.surfaceContainerHigh)
                            .padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Folder,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = colors.onSurfaceVariant,
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = folderName,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                }
                Spacer(Modifier.weight(1f))
                val time = when {
                    isTrash -> note.trashedAt ?: note.updatedAt
                    else -> note.updatedAt
                }
                Text(
                    text = formatRelativeTime(time, now, strings),
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.onSurfaceVariant.copy(alpha = 0.9f),
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun NoteSummaryRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.padding(end = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(14.dp),
            tint = colors.secondary,
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = colors.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun NoteMenuItem(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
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

/** Thin paper-yellow progress bar shared by list cards and the editor. */
@Composable
fun ChecklistBar(
    done: Int,
    total: Int,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val fraction = if (total <= 0) 0f else (done.toFloat() / total.toFloat()).coerceIn(0f, 1f)
    Box(
        modifier = modifier
            .height(5.dp)
            .clip(CircleShape)
            .background(colors.outlineVariant.copy(alpha = 0.6f)),
    ) {
        if (fraction > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(fraction)
                    .clip(CircleShape)
                    .background(colors.primary),
            )
        }
    }
}

@Composable
private fun EmptyListState(
    state: NotesUiState,
    onNewNote: () -> Unit,
    onClearSearch: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val query = state.query.trim()
    val title: String
    val message: String
    val actionLabel: String?
    when {
        state.isSearching -> {
            title = strings.emptySearchTitle
            message = strings.emptySearchMessage(query)
            actionLabel = strings.clearSearch
        }
        state.collection == NoteCollection.Trash -> {
            title = strings.emptyTrashTitle
            message = strings.emptyTrashMessage
            actionLabel = null
        }
        state.collection == NoteCollection.Archive -> {
            title = strings.emptyArchiveTitle
            message = strings.emptyArchiveMessage
            actionLabel = null
        }
        state.collection is NoteCollection.InFolder -> {
            title = strings.emptyFolderTitle
            message = strings.emptyFolderMessage(state.collectionTitle(strings))
            actionLabel = strings.writeNote
        }
        else -> {
            title = strings.emptyLibraryTitle
            message = strings.emptyLibraryMessage
            actionLabel = strings.createNote
        }
    }

    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 32.dp, vertical = 24.dp)
                .widthIn(max = 360.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            PaperSheetsIllustration(modifier = Modifier.size(width = 190.dp, height = 150.dp))
            Spacer(Modifier.height(14.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = colors.onSurface,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            if (actionLabel != null && state.isSearching) {
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = onClearSearch,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.primary,
                        contentColor = colors.onPrimary,
                    ),
                    contentPadding = PaddingValues(horizontal = 22.dp, vertical = 12.dp),
                ) {
                    if (!state.isSearching) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                    }
                    Text(
                        text = actionLabel,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}
