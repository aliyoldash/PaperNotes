package com.papernotes.ui.util

import com.papernotes.ui.i18n.EnglishStrings
import com.papernotes.ui.i18n.TurkishStrings
import java.time.Instant
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Test

class FormattingTest {

    private val utc = ZoneId.of("UTC")

    private fun at(iso: String): Long = Instant.parse(iso).toEpochMilli()

    @Test
    fun `English relative time matches the original wording`() {
        val now = at("2026-12-21T19:25:00Z")
        assertEquals("Just now", formatRelativeTime(at("2026-12-21T19:24:40Z"), now, EnglishStrings, utc))
        assertEquals("5 min ago", formatRelativeTime(at("2026-12-21T19:20:00Z"), now, EnglishStrings, utc))
        assertEquals("5:20 PM", formatRelativeTime(at("2026-12-21T17:20:00Z"), now, EnglishStrings, utc))
        assertEquals("Yesterday", formatRelativeTime(at("2026-12-20T19:20:00Z"), now, EnglishStrings, utc))
        assertEquals("Dec 1", formatRelativeTime(at("2026-12-01T10:00:00Z"), now, EnglishStrings, utc))
        assertEquals("December 21, 2025", formatRelativeTime(at("2025-12-21T10:00:00Z"), now, EnglishStrings, utc))
    }

    @Test
    fun `Turkish relative time uses Turkish words and 24-hour clock`() {
        val now = at("2026-12-21T19:25:00Z")
        assertEquals("Az önce", formatRelativeTime(at("2026-12-21T19:24:40Z"), now, TurkishStrings, utc))
        assertEquals("5 dk önce", formatRelativeTime(at("2026-12-21T19:20:00Z"), now, TurkishStrings, utc))
        assertEquals("17:20", formatRelativeTime(at("2026-12-21T17:20:00Z"), now, TurkishStrings, utc))
        assertEquals("Dün", formatRelativeTime(at("2026-12-20T19:20:00Z"), now, TurkishStrings, utc))
        assertEquals("1 Ara", formatRelativeTime(at("2026-12-01T10:00:00Z"), now, TurkishStrings, utc))
        assertEquals("21 Aralık 2025", formatRelativeTime(at("2025-12-21T10:00:00Z"), now, TurkishStrings, utc))
    }

    @Test
    fun `edited and deleted lines are localized`() {
        val moment = at("2026-12-21T19:20:00Z")
        assertEquals(
            "Edited December 21, 2026 at 7:20 PM",
            formatEditedLine(moment, EnglishStrings, utc),
        )
        assertEquals(
            "Deleted December 21, 2026 at 7:20 PM",
            formatTrashedLine(moment, EnglishStrings, utc),
        )
        assertEquals(
            "Düzenlendi: 21 Aralık 2026 19:20",
            formatEditedLine(moment, TurkishStrings, utc),
        )
        assertEquals(
            "Silindi: 21 Aralık 2026 19:20",
            formatTrashedLine(moment, TurkishStrings, utc),
        )
    }
}
