package com.papernotes.ui.util

/**
 * Small, dependency-free Markdown helpers used by the editor preview, note
 * cards and the HTML exporter. Only the lightweight inline syntax offered by
 * the editor toolbar is understood: headings, bold, italic and strikethrough.
 */
object Markdown {

    fun stripInline(text: String): String = text
        .replace(Regex("~~(.+?)~~"), "$1")
        .replace(Regex("\\*\\*(.+?)\\*\\*"), "$1")
        .replace(Regex("\\*(.+?)\\*"), "$1")
        .replace(Regex("^#{1,3}\\s+"), "")

    fun strip(text: String): String = text.lineSequence()
        .joinToString("\n") { stripInline(it) }

    fun toHtml(text: String, escape: (String) -> String): String {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return ""
        return buildString {
            trimmed.split('\n').forEachIndexed { index, rawLine ->
                val line = rawLine.trimEnd()
                if (index > 0) append('\n')
                when {
                    line.startsWith("## ") ->
                        append("<h2>").append(inline(escape(line.removePrefix("## ")))).append("</h2>")
                    line.startsWith("# ") ->
                        append("<h1>").append(inline(escape(line.removePrefix("# ")))).append("</h1>")
                    line.isBlank() -> append("<br>")
                    line.startsWith("- ") ->
                        append("<div class=\"bullet\">• ").append(inline(escape(line.removePrefix("- ")))).append("</div>")
                    else -> append("<p>").append(inline(escape(line))).append("</p>")
                }
            }
        }
    }

    private fun inline(escaped: String): String = escaped
        .replace(Regex("~~(.+?)~~"), "<del>$1</del>")
        .replace(Regex("\\*\\*(.+?)\\*\\*"), "<strong>$1</strong>")
        .replace(Regex("\\*(.+?)\\*"), "<em>$1</em>")
}
