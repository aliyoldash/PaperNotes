package com.papernotes.ui.export

import android.app.Activity
import android.content.ClipData
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import androidx.core.content.FileProvider
import java.io.File

/**
 * Writes an exported note to app cache storage and opens the Android share
 * sheet. Sharing a real file means spreadsheet apps such as Google Sheets can
 * open CSV exports directly, while messenger and mail apps also receive the
 * same content as text.
 */
fun shareExportedNote(context: Context, exported: ExportedNote): Boolean = runCatching {
    val shareDir = File(context.cacheDir, "shared_notes").apply {
        mkdirs()
        listFiles()?.forEach { it.delete() }
    }
    val file = File(shareDir, exported.fileName)
    file.writeText(exported.content, Charsets.UTF_8)

    val uri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        file,
    )
    val send = Intent(Intent.ACTION_SEND).apply {
        type = exported.mimeType
        putExtra(Intent.EXTRA_SUBJECT, exported.subject)
        putExtra(Intent.EXTRA_TITLE, exported.subject)
        putExtra(Intent.EXTRA_TEXT, exported.content)
        putExtra(Intent.EXTRA_STREAM, uri)
        clipData = ClipData.newUri(context.contentResolver, exported.fileName, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    val chooser = Intent.createChooser(send, exported.subject)
    if (context.findActivity() == null) {
        chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    context.startActivity(chooser)
}.isSuccess

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
