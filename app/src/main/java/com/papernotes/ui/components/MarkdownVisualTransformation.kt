package com.papernotes.ui.components

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.sp

/**
 * Renders light Markdown markers in place while editing: heading lines become
 * larger and bold, `**bold**`, `*italic*` and `~~strike~~` style their inner
 * text. The raw characters and offsets stay identical so the cursor remains
 * exact on every platform.
 */
class MarkdownVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val raw = text.text
        val styled = buildAnnotatedString {
            append(raw)
            apply(raw, this)
        }
        return TransformedText(styled, OffsetMapping.Identity)
    }

    private fun apply(raw: String, builder: AnnotatedString.Builder) {
        Regex("(?m)^(#{1,3})\\s+.*$").findAll(raw).forEach { match ->
            val level = match.groupValues[1].length
            val style = when (level) {
                1 -> SpanStyle(fontSize = 26.sp, fontWeight = FontWeight.Bold)
                2 -> SpanStyle(fontSize = 22.sp, fontWeight = FontWeight.Bold)
                else -> SpanStyle(fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            }
            if (match.range.first < match.range.last + 1) {
                builder.addStyle(style, match.range.first, match.range.last + 1)
            }
        }
        Regex("\\*\\*(.+?)\\*\\*").findAll(raw).forEach { match ->
            val start = match.groups[1]?.range?.first ?: return@forEach
            val end = (match.groups[1]?.range?.last ?: return@forEach) + 1
            builder.addStyle(SpanStyle(fontWeight = FontWeight.Bold), start, end)
        }
        Regex("~~(.+?)~~").findAll(raw).forEach { match ->
            val start = match.groups[1]?.range?.first ?: return@forEach
            val end = (match.groups[1]?.range?.last ?: return@forEach) + 1
            builder.addStyle(SpanStyle(textDecoration = TextDecoration.LineThrough), start, end)
        }
        Regex("(?<!\\*)\\*([^*\\n]+)\\*(?!\\*)").findAll(raw).forEach { match ->
            val start = match.groups[1]?.range?.first ?: return@forEach
            val end = (match.groups[1]?.range?.last ?: return@forEach) + 1
            builder.addStyle(SpanStyle(fontStyle = FontStyle.Italic), start, end)
        }
    }
}
