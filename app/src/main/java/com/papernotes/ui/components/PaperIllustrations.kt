package com.papernotes.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp

/**
 * A small stack of paper sheets with a sun-yellow corner, drawn locally so the
 * app never needs bundled artwork or a network request.
 */
@Composable
fun PaperSheetsIllustration(
    modifier: Modifier = Modifier,
    paper: Color = MaterialTheme.colorScheme.surface,
    accent: Color = MaterialTheme.colorScheme.primary,
    ink: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    line: Color = MaterialTheme.colorScheme.outlineVariant,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sheetW = w * 0.58f
        val sheetH = h * 0.74f
        val left = (w - sheetW) / 2f
        val top = (h - sheetH) / 2f
        val radius = CornerRadius(18.dp.toPx(), 18.dp.toPx())

        // Back sheets peeking out.
        rotate(9f, pivot = Offset(w / 2f, h / 2f)) {
            drawRoundRect(
                color = paper,
                topLeft = Offset(left + 10.dp.toPx(), top - 4.dp.toPx()),
                size = Size(sheetW, sheetH),
                cornerRadius = radius,
            )
            drawRoundRect(
                color = line,
                topLeft = Offset(left + 10.dp.toPx(), top - 4.dp.toPx()),
                size = Size(sheetW, sheetH),
                cornerRadius = radius,
                style = Stroke(width = 1.5.dp.toPx()),
            )
        }
        rotate(-7f, pivot = Offset(w / 2f, h / 2f)) {
            drawRoundRect(
                color = paper,
                topLeft = Offset(left - 8.dp.toPx(), top + 2.dp.toPx()),
                size = Size(sheetW, sheetH),
                cornerRadius = radius,
            )
            drawRoundRect(
                color = line,
                topLeft = Offset(left - 8.dp.toPx(), top + 2.dp.toPx()),
                size = Size(sheetW, sheetH),
                cornerRadius = radius,
                style = Stroke(width = 1.5.dp.toPx()),
            )
        }

        // Front sheet.
        drawRoundRect(
            color = Color.Black.copy(alpha = 0.07f),
            topLeft = Offset(left + 3.dp.toPx(), top + 7.dp.toPx()),
            size = Size(sheetW, sheetH),
            cornerRadius = radius,
        )
        drawRoundRect(
            color = paper,
            topLeft = Offset(left, top),
            size = Size(sheetW, sheetH),
            cornerRadius = radius,
        )
        drawRoundRect(
            color = ink.copy(alpha = 0.35f),
            topLeft = Offset(left, top),
            size = Size(sheetW, sheetH),
            cornerRadius = radius,
            style = Stroke(width = 1.5.dp.toPx()),
        )

        // Yellow bookmark tab.
        val tabW = sheetW * 0.30f
        drawRoundRect(
            color = accent,
            topLeft = Offset(left + 16.dp.toPx(), top + 18.dp.toPx()),
            size = Size(tabW, 9.dp.toPx()),
            cornerRadius = CornerRadius(4.5.dp.toPx(), 4.5.dp.toPx()),
        )

        // Checklist rows.
        val rowStart = top + 46.dp.toPx()
        val rowGap = 22.dp.toPx()
        for (index in 0 until 4) {
            val y = rowStart + index * rowGap
            if (y + 10.dp.toPx() > top + sheetH - 8.dp.toPx()) break
            val boxSize = 11.dp.toPx()
            if (index < 2) {
                drawRoundRect(
                    color = accent,
                    topLeft = Offset(left + 18.dp.toPx(), y),
                    size = Size(boxSize, boxSize),
                    cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
                )
                val tick = Path().apply {
                    moveTo(left + 18.dp.toPx() + boxSize * 0.22f, y + boxSize * 0.55f)
                    lineTo(left + 18.dp.toPx() + boxSize * 0.44f, y + boxSize * 0.78f)
                    lineTo(left + 18.dp.toPx() + boxSize * 0.82f, y + boxSize * 0.25f)
                }
                drawPath(
                    tick,
                    color = Color(0xFF3A2C00),
                    style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round),
                )
            } else {
                drawRoundRect(
                    color = ink.copy(alpha = 0.55f),
                    topLeft = Offset(left + 18.dp.toPx(), y),
                    size = Size(boxSize, boxSize),
                    cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
                    style = Stroke(width = 1.6.dp.toPx()),
                )
            }
            val lineWidth = when (index) {
                0 -> sheetW * 0.48f
                1 -> sheetW * 0.38f
                2 -> sheetW * 0.52f
                else -> sheetW * 0.30f
            }
            drawLine(
                color = if (index < 2) ink.copy(alpha = 0.32f) else ink.copy(alpha = 0.55f),
                start = Offset(left + 18.dp.toPx() + boxSize + 10.dp.toPx(), y + boxSize / 2f),
                end = Offset(left + 18.dp.toPx() + boxSize + 10.dp.toPx() + lineWidth, y + boxSize / 2f),
                strokeWidth = 4.dp.toPx(),
                cap = StrokeCap.Round,
            )
        }

        // A tiny sun in the corner.
        drawCircle(
            color = accent.copy(alpha = 0.28f),
            radius = 16.dp.toPx(),
            center = Offset(w * 0.84f, h * 0.16f),
        )
        drawCircle(
            color = accent,
            radius = 7.dp.toPx(),
            center = Offset(w * 0.84f, h * 0.16f),
        )
    }
}

/** Compact brand mark used in the sidebar and empty panes. */
@Composable
fun BrandMark(modifier: Modifier = Modifier) {
    val accent = MaterialTheme.colorScheme.primary
    val ink = MaterialTheme.colorScheme.onPrimary
    Canvas(modifier = modifier.size(34.dp)) {
        val side = size.minDimension
        drawRoundRect(
            color = accent,
            size = Size(side, side),
            cornerRadius = CornerRadius(side * 0.30f, side * 0.30f),
        )
        val left = side * 0.27f
        val top = side * 0.20f
        val w = side * 0.46f
        val h = side * 0.60f
        drawRoundRect(
            color = ink,
            topLeft = Offset(left, top),
            size = Size(w, h),
            cornerRadius = CornerRadius(side * 0.07f, side * 0.07f),
        )
        val lineColor = accent.copy(alpha = 0.95f)
        for (i in 0 until 3) {
            val y = top + h * (0.30f + i * 0.20f)
            drawLine(
                color = lineColor,
                start = Offset(left + w * 0.2f, y),
                end = Offset(left + w * (if (i == 2) 0.60f else 0.80f), y),
                strokeWidth = side * 0.055f,
                cap = StrokeCap.Round,
            )
        }
    }
}
