package com.papernotes.ui.media

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.ImageBitmap

/** A picked or recorded attachment already copied into the app's private storage. */
data class PickedAttachment(
    val id: String,
    val kind: String,
    val fileName: String,
    val mime: String,
    val sizeBytes: Long,
    val durationMs: Long = 0L,
)

/**
 * Platform hook for file-backed note attachments (images, documents, voice notes).
 * Binaries live in the app data folder under attachments/<id>; notes only keep metadata.
 */
interface AttachmentSupport {
    fun pickImage(onResult: (PickedAttachment?) -> Unit)
    fun pickFile(onResult: (PickedAttachment?) -> Unit)
    fun startRecording(onStarted: (Boolean) -> Unit)
    fun stopRecording(onResult: (PickedAttachment?) -> Unit)
    fun openAttachment(id: String, mime: String): Boolean
    fun loadImage(id: String): ImageBitmap?
    fun deleteAttachment(id: String)
}

val LocalAttachmentSupport = staticCompositionLocalOf<AttachmentSupport?> { null }
