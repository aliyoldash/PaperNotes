package com.papernotes.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isAltPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type

/**
 * Tracks the active Android-style back handlers so the desktop window can map
 * Escape or Alt+Left onto the same navigation behaviour.
 */
class BackDispatcher {
    private val handlers = mutableStateListOf<() -> Unit>()

    internal fun add(handler: () -> Unit) {
        handlers.add(handler)
    }

    internal fun remove(handler: () -> Unit) {
        handlers.remove(handler)
    }

    fun dispatch(): Boolean {
        val handler = handlers.lastOrNull() ?: return false
        handler()
        return true
    }
}

val LocalBackDispatcher = staticCompositionLocalOf<BackDispatcher?> { null }

/** Whether this key event should trigger back navigation on desktop. */
fun KeyEvent.isBackNavigation(): Boolean =
    type == KeyEventType.KeyDown &&
        (key == Key.Escape || (isAltPressed && key == Key.DirectionLeft))

@Composable
fun AppBackHandler(enabled: Boolean, onBack: () -> Unit) {
    val dispatcher = LocalBackDispatcher.current ?: return
    val currentOnBack by rememberUpdatedState(onBack)

    DisposableEffect(dispatcher, enabled) {
        if (!enabled) return@DisposableEffect onDispose {}
        val entry: () -> Unit = { currentOnBack() }
        dispatcher.add(entry)
        onDispose { dispatcher.remove(entry) }
    }
}
