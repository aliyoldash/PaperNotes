package com.papernotes.ui.media

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.ImageBitmap

/** A compressed image selected by the user, ready to be stored inline in a note. */
data class PickedImage(
    val base64: String,
    val mime: String,
)

/**
 * Platform hook for choosing and rendering note images. Images are copied into
 * the note as compressed base64 so they stay offline and travel with backups.
 */
interface ImageSupport {
    fun pickImage(onResult: (PickedImage?) -> Unit)
    fun decodeImage(base64: String): ImageBitmap?
}

val LocalImageSupport = staticCompositionLocalOf<ImageSupport?> { null }
