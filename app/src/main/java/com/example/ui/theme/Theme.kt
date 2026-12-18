package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class BhelExtendedColors(
    val heroStart: Color,
    val heroEnd: Color,
    val onHero: Color,
    val onHeroMuted: Color,
    val tealAccent: Color,
    val tealSurface: Color,
    val onTealSurface: Color,
    val success: Color,
    val successSurface: Color,
    val warning: Color,
    val warningSurface: Color,
    val danger: Color,
    val dangerSurface: Color,
    val cardBorder: Color,
    val formulaSurface: Color
)

private val LightExtendedColors = BhelExtendedColors(
    heroStart = Indigo900,
    heroEnd = Indigo700,
    onHero = PureWhite,
    onHeroMuted = Indigo100,
    tealAccent = Sage700,
    tealSurface = Sage50,
    onTealSurface = Sage800,
    success = Emerald600,
    successSurface = Emerald50,
    warning = Amber600,
    warningSurface = Amber50,
    danger = Crimson600,
    dangerSurface = Crimson50,
    cardBorder = Stone200,
    formulaSurface = Stone100
)

private val DarkExtendedColors = BhelExtendedColors(
    heroStart = Stone800,
    heroEnd = Indigo900,
    onHero = PureWhite,
    onHeroMuted = Indigo200,
    tealAccent = Sage400,
    tealSurface = SageDarkContainer,
    onTealSurface = Sage300,
    success = Emerald400,
    successSurface = EmeraldDarkContainer,
    warning = Amber400,
    warningSurface = AmberDarkContainer,
    danger = Crimson400,
    dangerSurface = CrimsonDarkContainer,
    cardBorder = Stone700,
    formulaSurface = NightCanvas
)

val LocalBhelColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = Indigo900,
    onPrimary = PureWhite,
    primaryContainer = Indigo50,
    onPrimaryContainer = Indigo900,
    secondary = Sage700,
    onSecondary = PureWhite,
    secondaryContainer = Sage100,
    onSecondaryContainer = Sage800,
    tertiary = Indigo600,
    onTertiary = PureWhite,
    tertiaryContainer = Indigo100,
    onTertiaryContainer = Indigo900,
    background = Ivory50,
    onBackground = Indigo950,
    surface = PureWhite,
    onSurface = Indigo950,
    surfaceVariant = Stone100,
    onSurfaceVariant = Stone500,
    surfaceContainerLowest = PureWhite,
    surfaceContainerLow = Ivory50,
    surfaceContainer = Stone100,
    surfaceContainerHigh = Stone200,
    outline = Stone300,
    outlineVariant = Stone200,
    error = Crimson600,
    onError = PureWhite,
    errorContainer = Crimson50,
    onErrorContainer = Crimson600
)

private val DarkColorScheme = darkColorScheme(
    primary = Sage400,
    onPrimary = NightCanvas,
    primaryContainer = SageDarkContainer,
    onPrimaryContainer = Sage300,
    secondary = Indigo600,
    onSecondary = PureWhite,
    secondaryContainer = Stone800,
    onSecondaryContainer = Indigo200,
    tertiary = Indigo100,
    onTertiary = Indigo950,
    tertiaryContainer = Indigo800,
    onTertiaryContainer = PureWhite,
    background = NightCanvas,
    onBackground = Ivory50,
    surface = Stone900,
    onSurface = Ivory50,
    surfaceVariant = Stone800,
    onSurfaceVariant = Stone300,
    surfaceContainerLowest = NightCanvas,
    surfaceContainerLow = Stone900,
    surfaceContainer = Stone800,
    surfaceContainerHigh = Stone700,
    outline = Stone600,
    outlineVariant = Stone700,
    error = Crimson400,
    onError = NightCanvas,
    errorContainer = CrimsonDarkContainer,
    onErrorContainer = Crimson400
)

val BhelShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(26.dp)
)

object BhelTheme {
    val extendedColors: BhelExtendedColors
        @Composable get() = LocalBhelColors.current
}

@Composable
fun BhelPrepTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalBhelColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = BhelShapes,
            content = content
        )
    }
}
