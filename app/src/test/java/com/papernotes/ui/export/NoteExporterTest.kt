package com.papernotes.ui.export

import com.papernotes.data.ChecklistItem
import com.papernotes.data.Note
import com.papernotes.data.NoteImage
import com.papernotes.data.TableRow
import com.papernotes.data.TextItem
import com.papernotes.data.settings.AppLanguage
import com.papernotes.ui.i18n.ArabicStrings
import com.papernotes.ui.i18n.EnglishStrings
import com.papernotes.ui.i18n.TurkishStrings
import com.papernotes.ui.i18n.stringsFor
import java.time.Instant
import java.time.ZoneId
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NoteExporterTest {

    private val utc = ZoneId.of("UTC")
    private val updatedAt = Instant.parse("2026-12-23T10:15:00Z").toEpochMilli()

    private val note = Note(
        id = "n1",
        title = "Market list",
        body = "Peaches\nOat milk",
        checklist = listOf(
            ChecklistItem("c1", "Peaches", isDone = true),
            ChecklistItem("c2", "Bread", isDone = false),
            ChecklistItem("c3", "   "),
        ),
        createdAt = 1_000L,
        updatedAt = updatedAt,
    )

    private fun export(format: NoteExportFormat, note: Note = this.note) =
        NoteExporter.export(
            note = note,
            folderName = "Personal",
            format = format,
            strings = EnglishStrings,
            zone = utc,
        )

    @Test
    fun `plain text includes metadata body and checklist state`() {
        val output = export(NoteExportFormat.PlainText)
        assertEquals("txt", output.format.extension)
        assertEquals("text/plain", output.mimeType)
        assertEquals("Market list.txt", output.fileName)
        assertTrue(output.content.startsWith("Title: Market list"))
        assertTrue(output.content.contains("Folder: Personal"))
        assertTrue(output.content.contains("Updated: December 23, 2026 at 10:15 AM"))
        assertTrue(output.content.contains("Peaches\nOat milk"))
        assertTrue(output.content.contains("Checklist"))
        assertTrue(output.content.contains("[x] Peaches"))
        assertTrue(output.content.contains("[ ] Bread"))
        assertFalse(output.content.contains("[ ]    "))
    }

    @Test
    fun `markdown uses headings and task list markers`() {
        val output = export(NoteExportFormat.Markdown)
        assertEquals("Market list.md", output.fileName)
        assertTrue(output.content.startsWith("# Market list"))
        assertTrue(output.content.contains("**Folder:** Personal"))
        assertTrue(output.content.contains("## Checklist"))
        assertTrue(output.content.contains("- [x] Peaches"))
        assertTrue(output.content.contains("- [ ] Bread"))
    }

    @Test
    fun `csv emits one spreadsheet row per checklist item with rfc quoting`() {
        val tricky = note.copy(
            title = "Market, \"fresh\"",
            body = "Line one\nLine two",
        )
        val output = export(NoteExportFormat.Csv, tricky)
        assertEquals("csv", output.format.extension)
        assertEquals("text/csv", output.mimeType)
        val lines = output.content.split("\r\n")
        assertEquals("Title,Body,Folder,Updated,Item,Done", lines.first())
        // Title and body each contain special characters, so they are quoted.
        assertTrue(lines[1].startsWith("\"Market, \"\"fresh\"\"\""))
        assertTrue(lines[1].contains("\"Line one\nLine two\""))
        assertTrue(lines[1].endsWith(",TRUE"))
        assertTrue(lines[2].endsWith(",FALSE"))
        assertEquals(3, lines.size)
    }

    @Test
    fun `csv keeps a single row when there is no checklist`() {
        val output = export(
            NoteExportFormat.Csv,
            note.copy(checklist = emptyList()),
        )
        val lines = output.content.split("\r\n")
        assertEquals(2, lines.size)
        assertTrue(lines[1].endsWith(",Personal,\"December 23, 2026 at 10:15 AM\",,"))
    }

    @Test
    fun `html escapes user content and includes checklist table`() {
        val tricky = note.copy(title = "<b>Title</b>", body = "1 < 2 & \"quoted\"")
        val output = export(NoteExportFormat.Html, tricky)
        assertEquals("text/html", output.mimeType)
        assertTrue(output.content.contains("<title>&lt;b&gt;Title&lt;/b&gt;</title>"))
        assertTrue(output.content.contains("1 &lt; 2 &amp; &quot;quoted&quot;"))
        assertFalse(output.content.contains("<b>Title</b>"))
        assertTrue(output.content.contains("<table>"))
        assertTrue(output.content.contains("&#10003;"))
        assertTrue(output.content.contains("&#9744;"))
    }

    @Test
    fun `rtl catalogs produce right-to-left html`() {
        val output = NoteExporter.export(
            note = note,
            folderName = null,
            format = NoteExportFormat.Html,
            strings = ArabicStrings,
            zone = utc,
        )
        assertTrue(output.content.contains("dir=\"rtl\""))
        assertTrue(output.content.contains("lang=\"ar\""))
        assertTrue(output.content.contains("text-align: right"))
        assertTrue(output.content.contains(ArabicStrings.allNotes))
    }

    @Test
    fun `json is valid and keeps checklist booleans`() {
        val output = export(NoteExportFormat.Json)
        assertEquals("application/json", output.mimeType)
        val root = Json.parseToJsonElement(output.content).jsonObject
        assertEquals("Market list", root["title"]?.jsonPrimitive?.content)
        assertEquals("Peaches\nOat milk", root["body"]?.jsonPrimitive?.content)
        assertEquals("Personal", root["folder"]?.jsonPrimitive?.content)
        assertEquals("2026-12-23T10:15:00Z", root["updatedAt"]?.jsonPrimitive?.content)
        val items = root["checklist"]?.jsonArray ?: emptyList()
        assertEquals(2, items.size)
        val first = items[0].jsonObject
        assertEquals("Peaches", first["text"]?.jsonPrimitive?.content)
        assertTrue(first["done"]?.jsonPrimitive?.boolean == true)
        val second = items[1].jsonObject
        assertFalse(second["done"]?.jsonPrimitive?.boolean == true)
    }

    private val structuredNote = note.copy(
        checklist = emptyList(),
        bullets = listOf(TextItem("b1", "First bullet"), TextItem("b2", "Second bullet")),
        numbered = listOf(TextItem("n1", "Wash"), TextItem("n2", "Slice")),
        tableRows = listOf(
            TableRow("r1", listOf("Item", "Qty", "Note")),
            TableRow("r2", listOf("Peach, ripe", "3", "a \"b\"")),
            TableRow("r3", listOf("Bread", "1", "<toast>")),
        ),
    )

    @Test
    fun `plain text renders bullets numbered list and table`() {
        val output = export(NoteExportFormat.PlainText, structuredNote)
        assertTrue(output.content.contains("Bulleted list"))
        assertTrue(output.content.contains("• First bullet"))
        assertTrue(output.content.contains("Numbered list"))
        assertTrue(output.content.contains("1. Wash"))
        assertTrue(output.content.contains("2. Slice"))
        assertTrue(output.content.contains("Table"))
        assertTrue(output.content.contains("Item | Qty | Note"))
        assertTrue(output.content.contains("Peach, ripe | 3 | a \"b\""))
    }

    @Test
    fun `markdown renders lists and a pipe table`() {
        val output = export(NoteExportFormat.Markdown, structuredNote)
        assertTrue(output.content.contains("## Bulleted list"))
        assertTrue(output.content.contains("- First bullet"))
        assertTrue(output.content.contains("## Numbered list"))
        assertTrue(output.content.contains("2. Slice"))
        assertTrue(output.content.contains("## Table"))
        assertTrue(output.content.contains("| Item | Qty | Note |"))
        assertTrue(output.content.contains("| --- | --- | --- |"))
        assertTrue(output.content.contains("| Peach, ripe | 3 | a \"b\" |"))
    }

    @Test
    fun `csv renders in-app table rows as a spreadsheet`() {
        val output = export(NoteExportFormat.Csv, structuredNote)
        val lines = output.content.split("\r\n")
        assertEquals(3, lines.size)
        assertEquals("Item,Qty,Note", lines[0])
        assertEquals("\"Peach, ripe\",3,\"a \"\"b\"\"\"", lines[1])
        assertEquals("Bread,1,<toast>", lines[2])
    }

    @Test
    fun `html renders lists and escapes table cells`() {
        val output = export(NoteExportFormat.Html, structuredNote)
        assertTrue(output.content.contains("<ul>"))
        assertTrue(output.content.contains("<li>First bullet</li>"))
        assertTrue(output.content.contains("<ol>"))
        assertTrue(output.content.contains("<li>Wash</li>"))
        assertTrue(output.content.contains("<th>Item</th><th>Qty</th><th>Note</th>"))
        assertTrue(output.content.contains("<td>&lt;toast&gt;</td>"))
        assertFalse(output.content.contains("<toast>"))
    }

    @Test
    fun `json includes bullets numbered items and table`() {
        val output = export(NoteExportFormat.Json, structuredNote)
        val root = Json.parseToJsonElement(output.content).jsonObject
        assertEquals(2, root["bullets"]?.jsonArray?.size)
        assertEquals("First bullet", root["bullets"]?.jsonArray?.first()?.jsonObject?.get("text")?.jsonPrimitive?.content)
        assertEquals(2, root["numbered"]?.jsonArray?.size)
        val table = root["table"]?.jsonArray ?: emptyList()
        assertEquals(3, table.size)
        assertEquals("Peach, ripe", table[1].jsonArray[0].jsonPrimitive.content)
        assertEquals("<toast>", table[2].jsonArray[2].jsonPrimitive.content)
    }

    @Test
    fun `export labels and dates follow the selected language`() {
        val output = NoteExporter.export(
            note = note,
            folderName = "Kişisel",
            format = NoteExportFormat.Csv,
            strings = TurkishStrings,
            zone = utc,
        )
        assertTrue(output.content.startsWith("Başlık,Metin,Klasör,Güncellendi,Öğe,Tamamlandı"))
        assertTrue(output.content.contains("23 Aralık 2026 10:15"))
    }

    @Test
    fun `every bundled language exports every format with matching direction`() {
        AppLanguage.entries.forEach { language ->
            val strings = stringsFor(language)
            NoteExportFormat.entries.forEach { format ->
                val output = NoteExporter.export(
                    note = note,
                    folderName = "Personal",
                    format = format,
                    strings = strings,
                    zone = utc,
                )
                assertTrue("${language.tag} $format content is blank", output.content.isNotBlank())
                assertTrue(
                    "${language.tag} $format filename is wrong",
                    output.fileName.endsWith(".${format.extension}"),
                )
            }
            val html = NoteExporter.export(
                note = note,
                folderName = "Personal",
                format = NoteExportFormat.Html,
                strings = strings,
                zone = utc,
            ).content
            assertTrue(html.contains("lang=\"${strings.locale.toLanguageTag()}\""))
            if (strings.isRtl) {
                assertTrue("${language.tag} HTML should be right-to-left", html.contains("dir=\"rtl\""))
            } else {
                assertTrue("${language.tag} HTML should be left-to-right", html.contains("dir=\"ltr\""))
            }
        }
    }

    @Test
    fun `file names are sanitized for all formats`() {
        assertEquals("note.csv", NoteExporter.fileName("   ", NoteExportFormat.Csv))
        val name = NoteExporter.fileName("Q1/Q2: plan? *\"<>|\n", NoteExportFormat.Html)
        assertTrue(name.endsWith(".html"))
        assertFalse(name.contains('/'))
        assertFalse(name.contains(':'))
        assertFalse(name.contains('?'))
        assertFalse(name.contains('\n'))
        assertTrue(name.contains("Q1_Q2"))
    }

    private val richNote = note.copy(
        body = "## Plan\n\n**Bold** and *italic* with ~~old~~ text",
        tags = listOf("home", "ideas"),
        images = listOf(
            NoteImage(
                id = "i1",
                dataBase64 = "aGVsbG8=",
                mime = "image/png",
                caption = "Desk setup",
                createdAt = 5L,
            ),
            NoteImage(
                id = "i2",
                dataBase64 = "d29ybGQ=",
                mime = "image/jpeg",
                caption = "",
                createdAt = 6L,
            ),
        ),
    )

    @Test
    fun `tags and images are included in every export format`() {
        val text = export(NoteExportFormat.PlainText, richNote).content
        assertTrue(text.contains("Tags: home, ideas"))
        assertTrue(text.contains("Images"))
        assertTrue(text.contains("[Desk setup]"))
        assertTrue(text.contains("[1 image]"))

        val markdown = export(NoteExportFormat.Markdown, richNote).content
        assertTrue(markdown.contains("**Tags:** home, ideas"))
        assertTrue(markdown.contains("## Images"))
        assertTrue(markdown.contains("![Desk setup](data:image/png;base64,aGVsbG8=)"))
        assertTrue(markdown.contains("![1 image](data:image/jpeg;base64,d29ybGQ=)"))

        val csv = export(NoteExportFormat.Csv, richNote).content
        assertTrue(csv.contains("(Tags) home, ideas"))
        assertTrue(csv.contains("[Images] Desk setup"))

        val html = export(NoteExportFormat.Html, richNote).content
        assertTrue(html.contains("class=\"tag\">home</span>"))
        assertTrue(html.contains("<h2>Plan</h2>"))
        assertTrue(html.contains("<strong>Bold</strong>"))
        assertTrue(html.contains("<em>italic</em>"))
        assertTrue(html.contains("<del>old</del>"))
        assertTrue(html.contains("<figure><img src=\"data:image/png;base64,aGVsbG8=\""))

        val json = Json.parseToJsonElement(export(NoteExportFormat.Json, richNote).content).jsonObject
        assertEquals(2, json["tags"]?.jsonArray?.size)
        assertEquals("home", json["tags"]?.jsonArray?.first()?.jsonPrimitive?.content)
        val images = json["images"]?.jsonArray ?: emptyList()
        assertEquals(2, images.size)
        assertEquals("Desk setup", images[0].jsonObject["caption"]?.jsonPrimitive?.content)
        assertEquals("aGVsbG8=", images[0].jsonObject["dataBase64"]?.jsonPrimitive?.content)
        assertEquals("image/png", images[0].jsonObject["mime"]?.jsonPrimitive?.content)
    }

    @Test
    fun `csv extras follow a table without breaking row escaping`() {
        val tableWithExtras = structuredNote.copy(
            tags = listOf("project"),
            images = listOf(NoteImage("i1", "eA==", "image/png", "Header", 1L)),
        )
        val lines = export(NoteExportFormat.Csv, tableWithExtras).content.split("\r\n")
        assertEquals(5, lines.size)
        assertEquals("Item,Qty,Note", lines[0])
        assertEquals("Tags," + "project", lines[3])
        assertEquals("Images,Header", lines[4])
    }
}
