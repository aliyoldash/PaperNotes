package com.papernotes.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Warm, sunlit paper palette.
val Ivory = Color(0xFFF7F1E5)
val IvoryDeep = Color(0xFFEFE6D4)
val PaperWhite = Color(0xFFFFFCF5)
val Ink = Color(0xFF2C261C)
val InkSoft = Color(0xFF6E6453)
val Hairline = Color(0xFFE4D9C5)
val Sunflower = Color(0xFFE9B91F)
val SunflowerSoft = Color(0xFFFCE38A)
val SunflowerInk = Color(0xFF3A2C00)

val NightPaper = Color(0xFF1C1812)
val NightSurface = Color(0xFF221E17)
val NightInk = Color(0xFFEFE6D6)
val NightInkSoft = Color(0xFFCFC3AD)
val NightHairline = Color(0xFF4C4437)
val NightSunflower = Color(0xFFF4C945)

val LightPaperColors = lightColorScheme(
    primary = Sunflower,
    onPrimary = SunflowerInk,
    primaryContainer = SunflowerSoft,
    onPrimaryContainer = Color(0xFF2F2300),
    secondary = Color(0xFF75633A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF0E2BD),
    onSecondaryContainer = Color(0xFF2A2107),
    tertiary = Color(0xFF66734C),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFDDE7BD),
    onTertiaryContainer = Color(0xFF1D250B),
    background = Ivory,
    onBackground = Ink,
    surface = PaperWhite,
    onSurface = Ink,
    surfaceVariant = IvoryDeep,
    onSurfaceVariant = InkSoft,
    surfaceTint = Sunflower,
    inverseSurface = Color(0xFF363028),
    inverseOnSurface = Color(0xFFF8F0E1),
    inversePrimary = NightSunflower,
    outline = Color(0xFFB7A98F),
    outlineVariant = Hairline,
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFFFCF5),
    surfaceDim = Color(0xFFE7DDCB),
    surfaceContainerLowest = Color(0xFFFFFEFA),
    surfaceContainerLow = Color(0xFFFBF5EA),
    surfaceContainer = Color(0xFFF5EEE0),
    surfaceContainerHigh = Color(0xFFF0E7D6),
    surfaceContainerHighest = Color(0xFFE9DFCB),
    error = Color(0xFFB3261E),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
)

val DarkPaperColors = darkColorScheme(
    primary = NightSunflower,
    onPrimary = Color(0xFF3B2F00),
    primaryContainer = Color(0xFF584400),
    onPrimaryContainer = Color(0xFFFFE28A),
    secondary = Color(0xFFD6C59D),
    onSecondary = Color(0xFF3A2F12),
    secondaryContainer = Color(0xFF52462A),
    onSecondaryContainer = Color(0xFFF2E3BD),
    tertiary = Color(0xFFBCCB97),
    onTertiary = Color(0xFF283315),
    tertiaryContainer = Color(0xFF3E4A29),
    onTertiaryContainer = Color(0xFFD8E6B3),
    background = NightPaper,
    onBackground = NightInk,
    surface = NightSurface,
    onSurface = NightInk,
    surfaceVariant = Color(0xFF3D362A),
    onSurfaceVariant = NightInkSoft,
    surfaceTint = NightSunflower,
    inverseSurface = Color(0xFFEFE6D6),
    inverseOnSurface = Color(0xFF332D23),
    inversePrimary = Color(0xFF745B00),
    outline = Color(0xFF978B77),
    outlineVariant = NightHairline,
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF3E372B),
    surfaceDim = Color(0xFF1C1812),
    surfaceContainerLowest = Color(0xFF17140F),
    surfaceContainerLow = Color(0xFF242019),
    surfaceContainer = Color(0xFF29241C),
    surfaceContainerHigh = Color(0xFF332D23),
    surfaceContainerHighest = Color(0xFF3E372B),
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC),
)
