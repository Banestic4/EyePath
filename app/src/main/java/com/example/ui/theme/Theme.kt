package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.dp

private val EyePathDarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    tertiary = EyePathBlue,
    onTertiary = OnSuccess,
    background = MidnightNavy,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceContainer,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainer = DarkSurfaceCard,
    surfaceContainerHigh = DarkSurfaceContainer,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    error = DangerRed,
    onError = OnDanger,
    errorContainer = DangerContainer,
    onErrorContainer = OnDangerContainer,
)

val EyePathShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

val LocalHighContrast = compositionLocalOf { true }

@Composable
fun EyePathTheme(
    textScale: Float = 1.0f,
    highContrast: Boolean = true,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalHighContrast provides highContrast) {
        MaterialTheme(
            colorScheme = EyePathDarkColorScheme,
            typography = createEyePathTypography(textScale),
            shapes = EyePathShapes,
            content = content,
        )
    }
}
