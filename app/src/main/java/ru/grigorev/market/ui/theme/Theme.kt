package ru.grigorev.market.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = MarketGreen,
    onPrimary = MarketSurface,

    primaryContainer = MarketGreenSoft,
    onPrimaryContainer = MarketGreenDark,

    secondary = MarketMutedText,
    onSecondary = MarketSurface,

    background = MarketBackground,
    onBackground = MarketText,

    surface = MarketSurface,
    onSurface = MarketText,

    surfaceVariant = MarketSurfaceVariant,
    onSurfaceVariant = MarketMutedText,

    outline = MarketOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = MarketDarkPrimary,
    onPrimary = MarketDarkOnPrimary,

    primaryContainer = MarketDarkPrimaryContainer,
    onPrimaryContainer = MarketDarkOnPrimaryContainer,

    secondary = MarketDarkSecondary,
    onSecondary = MarketDarkOnSecondary,

    background = MarketDarkBackground,
    onBackground = MarketDarkText,

    surface = MarketDarkSurface,
    onSurface = MarketDarkText,

    surfaceVariant = MarketDarkSurfaceVariant,
    onSurfaceVariant = MarketDarkMutedText,

    outline = MarketDarkOutline
)

@Composable
fun MOSiPLBMARKETTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = MarketShapes,
        content = content
    )
}
