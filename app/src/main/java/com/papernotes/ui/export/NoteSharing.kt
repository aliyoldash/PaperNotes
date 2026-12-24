package com.papernotes.ui.export

import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Platform hook used by the share dialog to hand an exported note to the
 * operating system (Android share sheet, desktop save dialog, ...).
 */
val LocalNoteSharing = staticCompositionLocalOf<(ExportedNote) -> Boolean> {
    { false }
}
