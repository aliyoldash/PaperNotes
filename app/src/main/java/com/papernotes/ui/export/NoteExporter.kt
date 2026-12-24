package com.papernotes.ui.export

import com.papernotes.data.ChecklistItem
import com.papernotes.data.Note
import com.papernotes.data.TableRow
import com.papernotes.data.TextItem
import com.papernotes.ui.i18n.Strings
import com.papernotes.ui.util.Markdown
import com.papernotes.ui.util.formatExportDateTime
import java.time.Instant
import java.time.ZoneId
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

/** Formats a note can be exported and shared in. */
enum class NoteExportFormat(
    val extension: String,
    val mimeType: String,
) {
    PlainText("txt", "text/plain"),
    Markdown("md", "text/markdown"),
    Csv("csv", "text/csv"),
    Html("html", "text/html"),
    Json("json", "application/json"),
}

/** A rendered note ready to be written to a file or handed to the Android share sheet. */
data class ExportedNote(
    val format: NoteExportFormat,
    val fileName: String,
    val subject: String,
    val content: String,
) {
    val mimeType: String
        get() = format.mimeType
}

/**
 * Pure, Java-only export renderers. Keeping them free of Android classes lets
 * the exact output (including spreadsheet escaping and escaping for HTML/JSON)
 * be covered by fast JVM tests.
 */
object NoteExporter {

    private val prettyJson = Json { prettyPrint = true }

    fun export(
        note: Note,
        folderName: String?,
        format: NoteExportFormat,
        strings: Strings,
        zone: ZoneId = ZoneId.systemDefault(),
    ): ExportedNote {
        val title = note.title.ifBlank { strings.untitledNote }
        val folder = folderName ?: strings.allNotes
        val checklist = note.checklist.filter { it.text.isNotBlank() }
        val bullets = note.bullets.filter { it.text.isNotBlank() }
        val numbered = note.numbered.filter { it.text.isNotBlank() }
        val tableRows = note.tableRows.filter { row -> row.cells.any { it.isNotBlank() } }
        val updated = formatExportDateTime(note.updatedAt, strings, zone)
        val content = when (format) {
            NoteExportFormat.PlainText ->
                plainText(note, title, folder, updated, checklist, bullets, numbered, tableRows, strings)
            NoteExportFormat.Markdown ->
                markdown(note, title, folder, updated, checklist, bullets, numbered, tableRows, strings)
            NoteExportFormat.Csv ->
                csv(note, title, folder, updated, checklist, bullets, numbered, tableRows, strings)
            NoteExportFormat.Html ->
                html(note, title, folder, updated, checklist, bullets, numbered, tableRows, strings)
            NoteExportFormat.Json -> json(note, title, folder, checklist, bullets, numbered, tableRows)
        }
        return ExportedNote(
            format = format,
            fileName = fileName(title, format),
            subject = title,
            content = content,
        )
    }

    private fun plainText(
        note: Note,
        title: String,
        folder: String,
        updated: String,
        checklist: List<ChecklistItem>,
        bullets: List<TextItem>,
        numbered: List<TextItem>,
        tableRows: List<TableRow>,
        strings: Strings,
    ): String = buildString {
        appendLine("${strings.exportTitleLabel}: $title")
        appendLine("${strings.exportFolderLabel}: $folder")
        appendLine("${strings.exportUpdatedLabel}: $updated")
        if (note.tags.isNotEmpty()) {
            appendLine("${strings.tagsSection}: ${note.tags.joinToString(", ")}")
        }
        val body = note.body.trim()
        if (body.isNotEmpty()) {
            appendLine()
            appendLine(body)
        }
        if (checklist.isNotEmpty()) {
            appendLine()
            appendLine(strings.editorChecklistHeader)
            checklist.forEach { item ->
                append(if (item.isDone) "[x] " else "[ ] ")
                appendLine(item.text)
            }
        }
        if (bullets.isNotEmpty()) {
            appendLine()
            appendLine(strings.editorBulletsHeader)
            bullets.forEach { item -> appendLine("• ${item.text}") }
        }
        if (numbered.isNotEmpty()) {
            appendLine()
            appendLine(strings.editorNumberedHeader)
            numbered.forEachIndexed { index, item -> appendLine("${index + 1}. ${item.text}") }
        }
        if (tableRows.isNotEmpty()) {
            appendLine()
            appendLine(strings.editorTableHeader)
            tableRows.forEach { row -> appendLine(row.cells.joinToString(" | ")) }
        }
        if (note.images.isNotEmpty()) {
            appendLine()
            appendLine(strings.imagesHeader)
            note.images.forEach { image ->
                val caption = image.caption.ifBlank { strings.imageSummary(1) }
                appendLine("[$caption]")
            }
        }
    }.trimEnd()

    private fun markdown(
        note: Note,
        title: String,
        folder: String,
        updated: String,
        checklist: List<ChecklistItem>,
        bullets: List<TextItem>,
        numbered: List<TextItem>,
        tableRows: List<TableRow>,
        strings: Strings,
    ): String = buildString {
        appendLine("# $title")
        appendLine()
        appendLine("**${strings.exportFolderLabel}:** $folder  ")
        appendLine("**${strings.exportUpdatedLabel}:** $updated")
        if (note.tags.isNotEmpty()) {
            appendLine("**${strings.tagsSection}:** ${note.tags.joinToString(", ")}")
        }
        val body = note.body.trim()
        if (body.isNotEmpty()) {
            appendLine()
            appendLine(body)
        }
        if (checklist.isNotEmpty()) {
            appendLine()
            appendLine("## ${strings.editorChecklistHeader}")
            appendLine()
            checklist.forEach { item ->
                append("- [")
                append(if (item.isDone) "x" else " ")
                append("] ")
                appendLine(item.text)
            }
        }
        if (bullets.isNotEmpty()) {
            appendLine()
            appendLine("## ${strings.editorBulletsHeader}")
            appendLine()
            bullets.forEach { item -> appendLine("- ${item.text}") }
        }
        if (numbered.isNotEmpty()) {
            appendLine()
            appendLine("## ${strings.editorNumberedHeader}")
            appendLine()
            numbered.forEachIndexed { index, item -> appendLine("${index + 1}. ${item.text}") }
        }
        if (tableRows.isNotEmpty()) {
            val columns = tableRows.maxOf { it.cells.size }.coerceAtLeast(1)
            fun cell(value: String) = value
                .replace("|", "\\|")
                .replace("\n", " ")
                .trim()
            appendLine()
            appendLine("## ${strings.editorTableHeader}")
            appendLine()
            val header = tableRows.first()
            appendLine(
                (0 until columns).joinToString(" | ", prefix = "| ", postfix = " |") { index ->
                    cell(header.cells.getOrElse(index) { "" })
                },
            )
            appendLine((0 until columns).joinToString(" | ", prefix = "| ", postfix = " |") { "---" })
            tableRows.drop(1).forEach { row ->
                appendLine(
                    (0 until columns).joinToString(" | ", prefix = "| ", postfix = " |") { index ->
                        cell(row.cells.getOrElse(index) { "" })
                    },
                )
            }
        }
        if (note.images.isNotEmpty()) {
            appendLine()
            appendLine("## ${strings.imagesHeader}")
            appendLine()
            note.images.forEach { image ->
                val caption = image.caption.ifBlank { strings.imageSummary(1) }.replace("]", "\\]")
                appendLine("![$caption](data:${image.mime};base64,${image.dataBase64})")
            }
        }
    }.trimEnd()

    private fun csv(
        note: Note,
        title: String,
        folder: String,
        updated: String,
        checklist: List<ChecklistItem>,
        bullets: List<TextItem>,
        numbered: List<TextItem>,
        tableRows: List<TableRow>,
        strings: Strings,
    ): String {
        if (tableRows.isNotEmpty()) {
            val table = tableRows.joinToString("\r\n") { row ->
                row.cells.joinToString(",") { csvEscape(it) }
            }
            val extras = buildList {
                if (note.tags.isNotEmpty()) add(listOf(strings.tagsSection, note.tags.joinToString(", ")))
                note.images.forEach { image ->
                    val caption = image.caption.ifBlank { strings.imageSummary(1) }
                    add(listOf(strings.imagesHeader, caption))
                }
            }
            return if (extras.isEmpty()) {
                table
            } else {
                table + "\r\n" + extras.joinToString("\r\n") { row ->
                    row.joinToString(",") { csvEscape(it) }
                }
            }
        }
        val rows = buildList {
            add(
                listOf(
                    strings.exportTitleLabel,
                    strings.exportBodyLabel,
                    strings.exportFolderLabel,
                    strings.exportUpdatedLabel,
                    strings.exportItemLabel,
                    strings.exportDoneLabel,
                ),
            )
            val items = checklist.map { it.text to (if (it.isDone) "TRUE" else "FALSE") } +
                bullets.map { it.text to "" } +
                numbered.map { it.text to "" } +
                (if (note.tags.isEmpty()) emptyList() else listOf(
                    "(${strings.tagsSection}) ${note.tags.joinToString(", ")}" to "",
                )) +
                note.images.map {
                    "[${strings.imagesHeader}] ${it.caption}" to ""
                }
            if (items.isEmpty()) {
                add(listOf(title, note.body, folder, updated, "", ""))
            } else {
                items.forEach { (text, done) ->
                    add(listOf(title, note.body, folder, updated, text, done))
                }
            }
        }
        return rows.joinToString("\r\n") { row -> row.joinToString(",") { csvEscape(it) } }
    }

    private fun html(
        note: Note,
        title: String,
        folder: String,
        updated: String,
        checklist: List<ChecklistItem>,
        bullets: List<TextItem>,
        numbered: List<TextItem>,
        tableRows: List<TableRow>,
        strings: Strings,
    ): String {
        val isRtl = strings.isRtl
        val language = strings.locale.toLanguageTag()
        val direction = if (isRtl) "rtl" else "ltr"
        val align = if (isRtl) "right" else "left"
        val escapedTitle = htmlEscape(title)
        val escapedBody = Markdown.toHtml(note.body.trim()) { htmlEscape(it) }
        val checklistHtml = if (checklist.isEmpty()) {
            ""
        } else {
            val rows = checklist.joinToString("\n") { item ->
                val mark = if (item.isDone) "&#10003;" else "&#9744;"
                "        <tr><td>${htmlEscape(item.text)}</td><td class=\"done\">$mark</td></tr>"
            }
            """
            <h2>${htmlEscape(strings.editorChecklistHeader)}</h2>
            <table>
              <thead><tr><th>${htmlEscape(strings.exportItemLabel)}</th><th>${htmlEscape(strings.exportDoneLabel)}</th></tr></thead>
              <tbody>
$rows
              </tbody>
            </table>
            """.trimIndent()
        }
        val bulletsHtml = if (bullets.isEmpty()) {
            ""
        } else {
            val rows = bullets.joinToString("\n") { item -> "    <li>${htmlEscape(item.text)}</li>" }
            """
            <h2>${htmlEscape(strings.editorBulletsHeader)}</h2>
            <ul>
$rows
            </ul>
            """.trimIndent()
        }
        val numberedHtml = if (numbered.isEmpty()) {
            ""
        } else {
            val rows = numbered.joinToString("\n") { item -> "    <li>${htmlEscape(item.text)}</li>" }
            """
            <h2>${htmlEscape(strings.editorNumberedHeader)}</h2>
            <ol>
$rows
            </ol>
            """.trimIndent()
        }
        val tableHtml = if (tableRows.isEmpty()) {
            ""
        } else {
            val columns = tableRows.maxOf { it.cells.size }.coerceAtLeast(1)
            fun rowHtml(row: TableRow, header: Boolean): String {
                val tag = if (header) "th" else "td"
                val cells = (0 until columns).joinToString("") { index ->
                    "<$tag>${htmlEscape(row.cells.getOrElse(index) { "" })}</$tag>"
                }
                return "        <tr>$cells</tr>"
            }
            val head = rowHtml(tableRows.first(), header = true)
            val bodyRows = tableRows.drop(1).joinToString("\n") { row -> rowHtml(row, header = false) }
            """
            <h2>${htmlEscape(strings.editorTableHeader)}</h2>
            <table>
              <thead>
$head
              </thead>
              <tbody>
$bodyRows
              </tbody>
            </table>
            """.trimIndent()
        }
        val tagsHtml = if (note.tags.isEmpty()) {
            ""
        } else {
            val chips = note.tags.joinToString(" ") { tag ->
                "<span class=\"tag\">${htmlEscape(tag)}</span>"
            }
            "<p class=\"tags\">${htmlEscape(strings.tagsSection)}: $chips</p>"
        }
        val imagesHtml = if (note.images.isEmpty()) {
            ""
        } else {
            val figures = note.images.joinToString("\n") { image ->
                val caption = htmlEscape(image.caption.ifBlank { strings.imageSummary(1) })
                "<figure><img src=\"data:${htmlEscape(image.mime)};base64,${htmlEscape(image.dataBase64)}\" alt=\"$caption\"><figcaption>$caption</figcaption></figure>"
            }
            "<h2>${htmlEscape(strings.imagesHeader)}</h2>\n$figures"
        }
        return """
<!DOCTYPE html>
<html lang="$language" dir="$direction">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>$escapedTitle</title>
  <style>
    body { font-family: Georgia, "Times New Roman", serif; color: #2c261c; background: #fffcf5; margin: 0; padding: 32px; line-height: 1.6; text-align: $align; }
    main { max-width: 720px; margin: 0 auto; }
    h1 { margin: 0 0 8px; font-size: 2rem; }
    h2 { margin: 28px 0 10px; font-size: 1.25rem; }
    .meta { color: #6e6453; font-size: 0.9rem; margin: 0 0 22px; }
    .meta span { margin-inline-end: 16px; }
    .body { white-space: normal; font-size: 1.05rem; }
    table { width: 100%; border-collapse: collapse; margin-top: 8px; }
    th, td { border: 1px solid #e4d9c5; padding: 8px 10px; text-align: $align; }
    th { background: #f7f1e5; }
    td.done { width: 72px; text-align: center; }
    .tags { color: #6e6453; font-size: 0.9rem; }
    .tag { display: inline-block; background: #f7f1e5; border-radius: 999px; padding: 1px 8px; margin-inline-end: 4px; }
    figure { margin: 18px 0; }
    figure img { max-width: 100%; border-radius: 10px; }
    figcaption { color: #6e6453; font-size: 0.85rem; margin-top: 4px; }
    .body h1 { font-size: 1.6rem; }
    .body h2 { font-size: 1.3rem; }
  </style>
</head>
<body>
  <main>
    <h1>$escapedTitle</h1>
    <p class="meta"><span>${htmlEscape(strings.exportFolderLabel)}: ${htmlEscape(folder)}</span><span>${htmlEscape(strings.exportUpdatedLabel)}: ${htmlEscape(updated)}</span></p>
    <div class="body">$escapedBody</div>
    $tagsHtml
    $imagesHtml
    $checklistHtml
    $bulletsHtml
    $numberedHtml
    $tableHtml
  </main>
</body>
</html>
        """.trimIndent()
    }

    private fun json(
        note: Note,
        title: String,
        folder: String,
        checklist: List<ChecklistItem>,
        bullets: List<TextItem>,
        numbered: List<TextItem>,
        tableRows: List<TableRow>,
    ): String {
        val root = buildJsonObject {
            put("title", title)
            put("body", note.body)
            put("folder", folder)
            put("updatedAt", Instant.ofEpochMilli(note.updatedAt).toString())
            put("updatedAtMillis", note.updatedAt)
            put("checklist", buildJsonArray {
                checklist.forEach { item ->
                    add(buildJsonObject {
                        put("text", item.text)
                        put("done", item.isDone)
                    })
                }
            })
            put("bullets", buildJsonArray {
                bullets.forEach { item ->
                    add(buildJsonObject { put("text", item.text) })
                }
            })
            put("numbered", buildJsonArray {
                numbered.forEach { item ->
                    add(buildJsonObject { put("text", item.text) })
                }
            })
            put("table", buildJsonArray {
                tableRows.forEach { row ->
                    add(buildJsonArray {
                        row.cells.forEach { cell -> add(kotlinx.serialization.json.JsonPrimitive(cell)) }
                    })
                }
            })
            put("tags", buildJsonArray {
                note.tags.forEach { tag -> add(kotlinx.serialization.json.JsonPrimitive(tag)) }
            })
            put("images", buildJsonArray {
                note.images.forEach { image ->
                    add(buildJsonObject {
                        put("id", image.id)
                        put("mime", image.mime)
                        put("caption", image.caption)
                        put("createdAt", image.createdAt)
                        put("dataBase64", image.dataBase64)
                    })
                }
            })
        }
        return prettyJson.encodeToString(
            kotlinx.serialization.json.JsonObject.serializer(),
            root,
        )
    }

    internal fun csvEscape(value: String): String =
        if (value.any { it == ',' || it == '"' || it == '\n' || it == '\r' }) {
            "\"" + value.replace("\"", "\"\"") + "\""
        } else {
            value
        }

    internal fun htmlEscape(value: String): String = buildString(value.length) {
        value.forEach { ch ->
            when (ch) {
                '&' -> append("&amp;")
                '<' -> append("&lt;")
                '>' -> append("&gt;")
                '"' -> append("&quot;")
                '\'' -> append("&#39;")
                else -> append(ch)
            }
        }
    }

    internal fun fileName(title: String, format: NoteExportFormat): String {
        val cleaned = title
            .replace(Regex("[\\\\/:*?\"<>|\\p{Cntrl}]"), "_")
            .replace(Regex("\\s+"), " ")
            .trim()
            .trim('.')
            .take(60)
            .trim()
            .ifBlank { "note" }
        return "$cleaned.${format.extension}"
    }
}
