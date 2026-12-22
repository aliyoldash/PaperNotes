package com.papernotes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CreateNewFolder
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.DriveFileRenameOutline
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.papernotes.data.Folder
import com.papernotes.data.NoteCollection
import com.papernotes.data.NotesData
import com.papernotes.data.NotesLogic
import com.papernotes.ui.i18n.LocalStrings

@Composable
fun FolderSidebar(
    data: NotesData,
    collection: NoteCollection,
    onSelectCollection: (NoteCollection) -> Unit,
    onCreateFolder: () -> Unit,
    onRenameFolder: (Folder) -> Unit,
    onDeleteFolder: (Folder) -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
    onClose: (() -> Unit)? = null,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    Surface(
        modifier = modifier.fillMaxHeight(),
        color = colors.surfaceContainerLow,
    ) {
        Column(modifier = Modifier.fillMaxHeight()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 8.dp, top = 18.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BrandMark()
                Spacer(Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.appName,
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = strings.appTagline,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (onClose != null) {
                    IconButton(onClick = onClose) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = strings.closeFolders,
                            tint = colors.onSurfaceVariant,
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                item(key = "label-library") {
                    SectionLabel(strings.library)
                }
                item(key = "all") {
                    SidebarRow(
                        label = strings.allNotes,
                        icon = Icons.Rounded.Description,
                        selected = collection == NoteCollection.All,
                        count = NotesLogic.count(data, NoteCollection.All),
                        onClick = { onSelectCollection(NoteCollection.All) },
                    )
                }

                item(key = "label-folders") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 12.dp, end = 4.dp, top = 14.dp, bottom = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        SectionLabel(strings.folders, modifier = Modifier.weight(1f))
                        IconButton(
                            onClick = onCreateFolder,
                            modifier = Modifier.size(32.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CreateNewFolder,
                                contentDescription = strings.newFolder,
                                tint = colors.onSurfaceVariant,
                                modifier = Modifier.size(19.dp),
                            )
                        }
                    }
                }

                if (data.folders.isEmpty()) {
                    item(key = "no-folders") {
                        Text(
                            text = strings.noFoldersHint,
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        )
                    }
                }

                items(data.folders, key = { it.id }) { folder ->
                    val count = NotesLogic.count(data, NoteCollection.InFolder(folder.id))
                    FolderRow(
                        folder = folder,
                        selected = collection == NoteCollection.InFolder(folder.id),
                        count = count,
                        onClick = { onSelectCollection(NoteCollection.InFolder(folder.id)) },
                        onRename = { onRenameFolder(folder) },
                        onDelete = { onDeleteFolder(folder) },
                    )
                }

                item(key = "label-other") {
                    SectionLabel(
                        text = strings.other,
                        modifier = Modifier.padding(top = 14.dp),
                    )
                }
                item(key = "archive") {
                    SidebarRow(
                        label = strings.archive,
                        icon = Icons.Rounded.Archive,
                        selected = collection == NoteCollection.Archive,
                        count = NotesLogic.count(data, NoteCollection.Archive),
                        onClick = { onSelectCollection(NoteCollection.Archive) },
                    )
                }
                item(key = "trash") {
                    SidebarRow(
                        label = strings.trash,
                        icon = Icons.Rounded.DeleteOutline,
                        selected = collection == NoteCollection.Trash,
                        count = NotesLogic.count(data, NoteCollection.Trash),
                        onClick = { onSelectCollection(NoteCollection.Trash) },
                    )
                }
            }

            HorizontalDivider(color = colors.outlineVariant.copy(alpha = 0.7f))
            Box(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)) {
                SidebarRow(
                    label = strings.settings,
                    icon = Icons.Rounded.Settings,
                    selected = false,
                    count = 0,
                    onClick = onOpenSettings,
                )
            }
            HorizontalDivider(color = colors.outlineVariant.copy(alpha = 0.7f))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lock,
                    contentDescription = null,
                    tint = colors.onSurfaceVariant,
                    modifier = Modifier.size(16.dp),
                )
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        text = strings.savedOnDevice,
                        style = MaterialTheme.typography.labelLarge,
                        color = colors.onSurface,
                    )
                    val activeCount = data.notes.count { !it.isTrashed }
                    Text(
                        text = strings.activeNotesLine(activeCount),
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String, modifier: Modifier = Modifier) {
    val strings = LocalStrings.current
    Text(
        text = text.uppercase(strings.locale),
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f),
        modifier = modifier.padding(start = 12.dp, top = 10.dp, bottom = 4.dp),
    )
}

@Composable
private fun SidebarRow(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    count: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailing: (@Composable () -> Unit)? = null,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(44.dp),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) colors.primaryContainer else Color.Transparent,
        contentColor = if (selected) colors.onPrimaryContainer else colors.onSurface,
    ) {
        Row(
            modifier = Modifier.padding(start = 12.dp, end = if (trailing == null) 12.dp else 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant,
            )
            Spacer(Modifier.width(11.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (trailing != null) {
                trailing()
            } else if (count > 0) {
                Text(
                    text = count.toString(),
                    style = MaterialTheme.typography.labelMedium,
                    color = if (selected) {
                        colors.onPrimaryContainer.copy(alpha = 0.8f)
                    } else {
                        colors.onSurfaceVariant
                    },
                )
            }
        }
    }
}

@Composable
private fun FolderRow(
    folder: Folder,
    selected: Boolean,
    count: Int,
    onClick: () -> Unit,
    onRename: () -> Unit,
    onDelete: () -> Unit,
) {
    var menuOpen by remember { mutableStateOf(false) }
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    Box {
        Surface(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth().height(44.dp).clip(RoundedCornerShape(14.dp)),
            shape = RoundedCornerShape(14.dp),
            color = if (selected) colors.primaryContainer else Color.Transparent,
            contentColor = if (selected) colors.onPrimaryContainer else colors.onSurface,
        ) {
            Row(
                modifier = Modifier.padding(start = 12.dp, end = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = if (selected) Icons.Rounded.FolderOpen else Icons.Rounded.Folder,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant,
                )
                Spacer(Modifier.width(11.dp))
                Text(
                    text = folder.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (count > 0) {
                    Text(
                        text = count.toString(),
                        style = MaterialTheme.typography.labelMedium,
                        color = if (selected) {
                            colors.onPrimaryContainer.copy(alpha = 0.8f)
                        } else {
                            colors.onSurfaceVariant
                        },
                    )
                }
                IconButton(
                    onClick = { menuOpen = true },
                    modifier = Modifier.size(34.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MoreHoriz,
                        contentDescription = strings.optionsFor(folder.name),
                        modifier = Modifier.size(18.dp),
                        tint = if (selected) {
                            colors.onPrimaryContainer.copy(alpha = 0.8f)
                        } else {
                            colors.onSurfaceVariant
                        },
                    )
                }
            }
        }
        DropdownMenu(
            expanded = menuOpen,
            onDismissRequest = { menuOpen = false },
            containerColor = colors.surfaceContainerHigh,
        ) {
            DropdownMenuItem(
                text = { Text(strings.renameFolder) },
                leadingIcon = {
                    Icon(Icons.Rounded.DriveFileRenameOutline, contentDescription = null)
                },
                onClick = {
                    menuOpen = false
                    onRename()
                },
            )
            DropdownMenuItem(
                text = { Text(strings.deleteFolder) },
                leadingIcon = {
                    Icon(
                        Icons.Rounded.DeleteOutline,
                        contentDescription = null,
                        tint = colors.error,
                    )
                },
                onClick = {
                    menuOpen = false
                    onDelete()
                },
            )
        }
    }
}
