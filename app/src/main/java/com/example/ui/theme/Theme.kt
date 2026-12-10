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
    heroStart = Navy900,
    heroEnd = Navy700,
    onHero = PureWhite,
    onHeroMuted = Navy100,
    tealAccent = Teal600,
    tealSurface = Teal50,
    onTealSurface = Teal700,
    success = Emerald600,
    successSurface = Emerald50,
    warning = Amber600,
    warningSurface = Amber50,
    danger = Crimson600,
    dangerSurface = Crimson50,
    cardBorder = Slate200,
    formulaSurface = Slate100
)

private val DarkExtendedColors = BhelExtendedColors(
    heroStart = Navy900,
    heroEnd = Navy800,
    onHero = PureWhite,
    onHeroMuted = Slate300,
    tealAccent = Teal400,
    tealSurface = TealDarkContainer,
    onTealSurface = Teal300,
    success = Emerald400,
    successSurface = EmeraldDarkContainer,
    warning = Amber400,
    warningSurface = AmberDarkContainer,
    danger = Crimson400,
    dangerSurface = CrimsonDarkContainer,
    cardBorder = Slate700,
    formulaSurface = Navy950
)

val LocalBhelColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = Navy900,
    onPrimary = PureWhite,
    primaryContainer = Navy50,
    onPrimaryContainer = Navy900,
    secondary = Teal600,
    onSecondary = PureWhite,
    secondaryContainer = Teal100,
    onSecondaryContainer = Teal700,
    tertiary = Navy600,
    onTertiary = PureWhite,
    tertiaryContainer = Navy100,
    onTertiaryContainer = Navy900,
    background = Slate50,
    onBackground = Navy950,
    surface = PureWhite,
    onSurface = Navy950,
    surfaceVariant = Slate100,
    onSurfaceVariant = Slate500,
    surfaceContainerLowest = PureWhite,
    surfaceContainerLow = Slate50,
    surfaceContainer = Slate100,
    surfaceContainerHigh = Slate200,
    outline = Slate300,
    outlineVariant = Slate200,
    error = Crimson600,
    onError = PureWhite,
    errorContainer = Crimson50,
    onErrorContainer = Crimson600
)

private val DarkColorScheme = darkColorScheme(
    primary = Teal400,
    onPrimary = Navy950,
    primaryContainer = TealDarkContainer,
    onPrimaryContainer = Teal300,
    secondary = Teal500,
    onSecondary = Navy950,
    secondaryContainer = Navy800,
    onSecondaryContainer = Teal300,
    tertiary = Navy100,
    onTertiary = Navy950,
    tertiaryContainer = Navy700,
    onTertiaryContainer = PureWhite,
    background = Navy950,
    onBackground = Slate50,
    surface = Slate900,
    onSurface = Slate50,
    surfaceVariant = Slate800,
    onSurfaceVariant = Slate300,
    surfaceContainerLowest = Navy950,
    surfaceContainerLow = Slate900,
    surfaceContainer = Slate800,
    surfaceContainerHigh = Navy800,
    outline = Slate600,
    outlineVariant = Slate700,
    error = Crimson400,
    onError = Navy950,
    errorContainer = CrimsonDarkContainer,
    onErrorContainer = Crimson400
)

val BhelShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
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
