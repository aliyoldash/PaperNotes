package com.papernotes.ui.components

import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DragHandle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.papernotes.ui.i18n.LocalStrings
import kotlin.math.abs

/**
 * Compact drag handle used by note cards, list items and table rows. Dragging
 * past a small threshold moves the item one slot at a time so reordering works
 * with touch and mouse without a third-party drag-and-drop library.
 */
@Composable
fun DragReorderHandle(
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalStrings.current
    val threshold = with(LocalDensity.current) { 26.dp.toPx() }
    val moveUp by rememberUpdatedState(onMoveUp)
    val moveDown by rememberUpdatedState(onMoveDown)
    Surface(
        modifier = modifier.size(30.dp),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
    ) {
        Box(
            modifier = Modifier
                .pointerInput(threshold) {
                    var accumulated = 0f
                    detectDragGestures(
                        onDragStart = { accumulated = 0f },
                        onDragEnd = { accumulated = 0f },
                        onDragCancel = { accumulated = 0f },
                    ) { change, dragAmount ->
                        change.consume()
                        accumulated += dragAmount.y
                        while (accumulated >= threshold) {
                            accumulated -= threshold
                            moveDown()
                        }
                        while (accumulated <= -threshold) {
                            accumulated += threshold
                            moveUp()
                        }
                    }
                }
                .padding(4.dp),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.DragHandle,
                contentDescription = strings.reorderDrag,
                modifier = Modifier.size(18.dp),
            )
        }
    }
}
