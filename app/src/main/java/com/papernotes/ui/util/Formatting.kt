package com.papernotes.ui.util

import com.papernotes.ui.i18n.EnglishStrings
import com.papernotes.ui.i18n.Strings
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun formatRelativeTime(
    epochMillis: Long,
    now: Long = System.currentTimeMillis(),
    strings: Strings = EnglishStrings,
    zone: ZoneId = ZoneId.systemDefault(),
): String {
    val moment = Instant.ofEpochMilli(epochMillis).atZone(zone)
    val current = Instant.ofEpochMilli(now).atZone(zone)
    val diff = (now - epochMillis).coerceAtLeast(0)
    return when {
        diff < 60_000 -> strings.justNow
        moment.toLocalDate() == current.toLocalDate() && diff < 60 * 60_000 ->
            strings.minutesAgo(diff / 60_000)
        moment.toLocalDate() == current.toLocalDate() ->
            formatter(strings.clockPattern, strings).format(moment)
        moment.toLocalDate() == current.toLocalDate().minusDays(1) -> strings.yesterday
        moment.year == current.year ->
            formatter(strings.shortDatePattern, strings).format(moment)
        else -> formatter(strings.fullDatePattern, strings).format(moment)
    }
}

fun formatEditedLine(
    epochMillis: Long,
    strings: Strings = EnglishStrings,
    zone: ZoneId = ZoneId.systemDefault(),
): String = strings.editedLine(formatDateTime(epochMillis, strings, zone))

fun formatTrashedLine(
    epochMillis: Long,
    strings: Strings = EnglishStrings,
    zone: ZoneId = ZoneId.systemDefault(),
): String = strings.deletedLine(formatDateTime(epochMillis, strings, zone))

fun formatDateTime(
    epochMillis: Long,
    strings: Strings = EnglishStrings,
    zone: ZoneId = ZoneId.systemDefault(),
): String =
    formatter(strings.dateTimePattern, strings)
        .format(Instant.ofEpochMilli(epochMillis).atZone(zone))

fun formatExportDateTime(
    epochMillis: Long,
    strings: Strings,
    zone: ZoneId = ZoneId.systemDefault(),
): String = formatDateTime(epochMillis, strings, zone)

private fun formatter(pattern: String, strings: Strings): DateTimeFormatter =
    DateTimeFormatter.ofPattern(pattern, strings.locale)
