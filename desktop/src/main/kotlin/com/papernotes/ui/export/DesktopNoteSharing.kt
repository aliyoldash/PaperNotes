package com.papernotes.ui.export

import java.awt.FileDialog
import java.awt.Frame
import java.io.File

/**
 * Desktop share/export: asks for a destination with the native save dialog and
 * writes the rendered note there. Returns true when saved, or when the user
 * cancels the dialog (treated like dismissing the share sheet).
 */
fun saveExportedNote(exported: ExportedNote, owner: Frame?): Boolean = runCatching {
    val dialog = FileDialog(owner, "Save note", FileDialog.SAVE)
    dialog.file = exported.fileName
    dialog.isVisible = true
    val fileName = dialog.file ?: return@runCatching true
    val directory = dialog.directory ?: return@runCatching true
    File(directory, fileName).writeText(exported.content, Charsets.UTF_8)
    true
}.getOrDefault(false)
