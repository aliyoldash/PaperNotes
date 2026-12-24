package com.papernotes.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.papernotes.data.settings.AppFont
import com.papernotes.data.settings.AppTextScale
import com.papernotes.data.settings.AppTheme
import com.papernotes.data.settings.ThemeMode

private val PaperShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

/** Resolves a user appearance mode into a concrete light/dark decision. */
@Composable
fun ThemeMode.isDark(): Boolean = when (this) {
    ThemeMode.System -> isSystemInDarkTheme()
    ThemeMode.Light -> false
    ThemeMode.Dark -> true
}

@Composable
fun PaperNotesTheme(
    themeMode: ThemeMode = ThemeMode.System,
    theme: AppTheme = AppTheme.Default,
    font: AppFont = AppFont.Default,
    textScale: AppTextScale = AppTextScale.Default,
    content: @Composable () -> Unit,
) {
    val darkTheme = themeMode.isDark()
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides androidDensity(density, textScale.scale),
    ) {
        MaterialTheme(
            colorScheme = colorSchemeFor(theme, darkTheme),
            typography = paperTypography(font),
            shapes = PaperShapes,
            content = content,
        )
    }
}

@Suppress("FunctionName")
private fun androidDensity(
    density: androidx.compose.ui.unit.Density,
    scale: Float,
): androidx.compose.ui.unit.Density =
    androidx.compose.ui.unit.Density(density.density, density.fontScale * scale)
