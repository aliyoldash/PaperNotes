package com.papernotes.ui.backup

import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Platform hook for exporting/importing a full notebook JSON backup through a
 * native save/open dialog. The UI passes JSON text in both directions.
 */
interface BackupSupport {
    fun exportBackup(json: String, suggestedName: String, onError: () -> Unit = {})
    fun importBackup(onLoaded: (String?) -> Unit, onError: () -> Unit = {})
}

val LocalBackupSupport = staticCompositionLocalOf<BackupSupport?> { null }
