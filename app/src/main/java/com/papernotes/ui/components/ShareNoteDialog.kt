package com.papernotes.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Article
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.DataObject
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.papernotes.data.Note
import com.papernotes.ui.export.NoteExportFormat
import com.papernotes.ui.export.NoteExporter
import com.papernotes.ui.export.shareExportedNote
import com.papernotes.ui.i18n.LocalStrings

/**
 * Lets the user pick an export format (plain text, Markdown, CSV, HTML or JSON)
 * and hand the rendered note to the system share sheet. CSV is written as a
 * real .csv file so spreadsheet apps such as Google Sheets can open it.
 */
@Composable
fun ShareNoteDialog(
    note: Note,
    folderName: String?,
    onDismiss: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val context = LocalContext.current
    var selectedFormat by remember(note.id) { mutableStateOf(NoteExportFormat.PlainText) }
    var shareFailed by remember(note.id) { mutableStateOf(false) }
    val nothingToShare = note.title.isBlank() &&
        note.body.isBlank() &&
        note.checklist.none { it.text.isNotBlank() }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnClickOutside = true,
        ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 20.dp, vertical = 24.dp),
            contentAlignment = Alignment.Center,
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(max = 500.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                color = colors.surface,
                shadowElevation = 10.dp,
            ) {
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 22.dp, vertical = 20.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = colors.primaryContainer,
                            contentColor = colors.onPrimaryContainer,
                            modifier = Modifier.size(40.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Share,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.shareDialogTitle,
                                style = MaterialTheme.typography.headlineSmall,
                                color = colors.onSurface,
                            )
                            Text(
                                text = strings.shareDialogSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.onSurfaceVariant,
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = strings.cancel,
                                tint = colors.onSurfaceVariant,
                            )
                        }
                    }

                    Spacer(Modifier.height(18.dp))
                    NoteExportFormat.entries.forEach { format ->
                        FormatOption(
                            format = format,
                            selected = selectedFormat == format,
                            onSelect = {
                                selectedFormat = format
                                shareFailed = false
                            },
                        )
                        Spacer(Modifier.height(8.dp))
                    }

                    if (nothingToShare) {
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = strings.msgNothingToShare,
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.error,
                            modifier = Modifier.padding(horizontal = 2.dp),
                        )
                    } else if (shareFailed) {
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = strings.msgShareFailed,
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.error,
                            modifier = Modifier.padding(horizontal = 2.dp),
                        )
                    }

                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TextButton(
                            onClick = onDismiss,
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                                horizontal = 14.dp,
                                vertical = 10.dp,
                            ),
                        ) {
                            Text(strings.cancel)
                        }
                        Spacer(Modifier.width(8.dp))
                        Button(
                            onClick = {
                                val exported = NoteExporter.export(
                                    note = note,
                                    folderName = folderName,
                                    format = selectedFormat,
                                    strings = strings,
                                )
                                if (shareExportedNote(context, exported)) {
                                    onDismiss()
                                } else {
                                    shareFailed = true
                                }
                            },
                            enabled = !nothingToShare,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.primary,
                                contentColor = colors.onPrimary,
                            ),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                                horizontal = 18.dp,
                                vertical = 11.dp,
                            ),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Share,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(Modifier.width(7.dp))
                            Text(
                                text = strings.shareNote,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FormatOption(
    format: NoteExportFormat,
    selected: Boolean,
    onSelect: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val strings = LocalStrings.current
    val (title, detail, icon) = when (format) {
        NoteExportFormat.PlainText -> Triple(
            strings.shareFormatPlainText,
            strings.shareFormatPlainTextDetail,
            Icons.Rounded.Description,
        )
        NoteExportFormat.Markdown -> Triple(
            strings.shareFormatMarkdown,
            strings.shareFormatMarkdownDetail,
            Icons.AutoMirrored.Rounded.Article,
        )
        NoteExportFormat.Csv -> Triple(
            strings.shareFormatCsv,
            strings.shareFormatCsvDetail,
            Icons.Rounded.TableChart,
        )
        NoteExportFormat.Html -> Triple(
            strings.shareFormatHtml,
            strings.shareFormatHtmlDetail,
            Icons.Rounded.Code,
        )
        NoteExportFormat.Json -> Triple(
            strings.shareFormatJson,
            strings.shareFormatJsonDetail,
            Icons.Rounded.DataObject,
        )
    }
    Surface(
        onClick = onSelect,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = if (selected) colors.primaryContainer else colors.surfaceContainerLow,
        contentColor = if (selected) colors.onPrimaryContainer else colors.onSurface,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) colors.primary else colors.outlineVariant.copy(alpha = 0.85f),
        ),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (selected) colors.primary else colors.surfaceContainerHigh,
                contentColor = if (selected) colors.onPrimary else colors.onSurfaceVariant,
                modifier = Modifier.size(38.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(19.dp),
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                )
                Text(
                    text = detail,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (selected) {
                        colors.onPrimaryContainer.copy(alpha = 0.78f)
                    } else {
                        colors.onSurfaceVariant
                    },
                    textAlign = TextAlign.Start,
                )
            }
            RadioButton(
                selected = selected,
                onClick = null,
                colors = RadioButtonDefaults.colors(
                    selectedColor = colors.primary,
                    unselectedColor = colors.outline,
                ),
            )
        }
    }
}
