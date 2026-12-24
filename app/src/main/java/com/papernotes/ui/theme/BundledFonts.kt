package com.papernotes.ui.theme

import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.papernotes.R
import com.papernotes.data.settings.AppFont

internal val Serif = FontFamily.Serif
internal val Sans = FontFamily.SansSerif

@OptIn(ExperimentalTextApi::class)
private fun variableFamily(
    resId: Int,
    weights: List<Pair<FontWeight, Int>>,
): FontFamily = FontFamily(
    weights.map { (weight, axis) ->
        Font(
            resId = resId,
            weight = weight,
            variationSettings = FontVariation.Settings(FontVariation.weight(axis)),
        )
    },
)

private val InterFont = variableFamily(
    R.font.inter_variable,
    listOf(
        FontWeight.Normal to 400,
        FontWeight.Medium to 500,
        FontWeight.SemiBold to 600,
        FontWeight.Bold to 700,
    ),
)

private val LoraFont = variableFamily(
    R.font.lora_variable,
    listOf(
        FontWeight.Normal to 400,
        FontWeight.Medium to 500,
        FontWeight.SemiBold to 600,
        FontWeight.Bold to 700,
    ),
)

private val JetBrainsMonoFont = variableFamily(
    R.font.jetbrainsmono_variable,
    listOf(
        FontWeight.Normal to 400,
        FontWeight.Medium to 500,
        FontWeight.SemiBold to 600,
        FontWeight.Bold to 700,
    ),
)

private val PoppinsFont = FontFamily(
    Font(R.font.poppins_regular, weight = FontWeight.Normal),
    Font(R.font.poppins_medium, weight = FontWeight.Medium),
    Font(R.font.poppins_semibold, weight = FontWeight.SemiBold),
    Font(R.font.poppins_bold, weight = FontWeight.Bold),
)

/** The concrete family used to draw UI text and preview font cards. */
fun fontFamilyFor(font: AppFont): FontFamily = when (font) {
    AppFont.Default -> Sans
    AppFont.Inter -> InterFont
    AppFont.Lora -> LoraFont
    AppFont.Poppins -> PoppinsFont
    AppFont.JetBrainsMono -> JetBrainsMonoFont
}
