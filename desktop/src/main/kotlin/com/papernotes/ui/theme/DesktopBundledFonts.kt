package com.papernotes.ui.theme

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.Font
import com.papernotes.data.settings.AppFont

internal val Serif = FontFamily.Serif
internal val Sans = FontFamily.SansSerif

private fun family(prefix: String): FontFamily = FontFamily(
    Font(resource = "fonts/${prefix}_regular.ttf", weight = FontWeight.Normal),
    Font(resource = "fonts/${prefix}_medium.ttf", weight = FontWeight.Medium),
    Font(resource = "fonts/${prefix}_semibold.ttf", weight = FontWeight.SemiBold),
    Font(resource = "fonts/${prefix}_bold.ttf", weight = FontWeight.Bold),
)

private val InterFont = family("inter")
private val LoraFont = family("lora")
private val PoppinsFont = family("poppins")
private val JetBrainsMonoFont = family("jetbrainsmono")

/** The concrete family used to draw UI text and preview font cards. */
fun fontFamilyFor(font: AppFont): FontFamily = when (font) {
    AppFont.Default -> Sans
    AppFont.Inter -> InterFont
    AppFont.Lora -> LoraFont
    AppFont.Poppins -> PoppinsFont
    AppFont.JetBrainsMono -> JetBrainsMonoFont
}
