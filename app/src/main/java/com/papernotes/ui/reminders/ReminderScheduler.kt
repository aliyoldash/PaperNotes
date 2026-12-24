package com.papernotes.ui.reminders

import androidx.compose.runtime.staticCompositionLocalOf

/** Platform hook for local note reminders (no network involved). */
interface ReminderScheduler {
    fun schedule(noteId: String, title: String, at: Long)
    fun cancel(noteId: String)
}

val LocalReminderScheduler = staticCompositionLocalOf<ReminderScheduler?> { null }
