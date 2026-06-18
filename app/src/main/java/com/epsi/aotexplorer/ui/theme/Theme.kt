package com.epsi.aotexplorer.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = SurveyGreenLight,
    onPrimary = androidx.compose.ui.graphics.Color(0xFF0A1A12),
    secondary = Steel,
    background = DarkBackground,
    onBackground = Parchment,
    surface = DarkSurface,
    onSurface = Parchment,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = androidx.compose.ui.graphics.Color(0xFFB9C2BC),
    error = DeceasedRed
)

private val LightColors = lightColorScheme(
    primary = SurveyGreen,
    onPrimary = Parchment,
    secondary = Steel,
    background = Parchment,
    onBackground = androidx.compose.ui.graphics.Color(0xFF1A1C1A),
    surface = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    onSurface = androidx.compose.ui.graphics.Color(0xFF1A1C1A),
    surfaceVariant = androidx.compose.ui.graphics.Color(0xFFE7E3D8),
    onSurfaceVariant = androidx.compose.ui.graphics.Color(0xFF4A4E49),
    error = DeceasedRed
)

/**
 * Thème de l'application. Le mode sombre suit le réglage système.
 * La couleur dynamique (Android 12+) est volontairement désactivée pour
 * conserver l'identité visuelle « Bataillon d'exploration ».
 */
@Composable
fun AoTExplorerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
