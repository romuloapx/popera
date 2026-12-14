package com.popera.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PoperaDarkColorScheme = darkColorScheme(
    primary = PoperaCoral,
    onPrimary = Color.White,
    primaryContainer = PoperaCoralDark,
    onPrimaryContainer = Color.White,
    secondary = PoperaCyan,
    onSecondary = PoperaNight,
    secondaryContainer = PoperaSurfaceElevatedDark,
    onSecondaryContainer = PoperaCyan,
    tertiary = PoperaGold,
    onTertiary = PoperaNight,
    background = PoperaNight,
    onBackground = PoperaTextPrimaryDark,
    surface = PoperaSurfaceDark,
    onSurface = PoperaTextPrimaryDark,
    surfaceVariant = PoperaSurfaceElevatedDark,
    onSurfaceVariant = PoperaTextSecondaryDark,
    outline = PoperaOutlineDark
)

private val PoperaLightColorScheme = lightColorScheme(
    primary = PoperaCoralDark,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD9E0),
    onPrimaryContainer = Color(0xFF400011),
    secondary = PoperaCyanDark,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD6F5FF),
    onSecondaryContainer = Color(0xFF003547),
    tertiary = PoperaViolet,
    onTertiary = Color.White,
    background = PoperaCream,
    onBackground = PoperaTextPrimaryLight,
    surface = PoperaSurfaceLight,
    onSurface = PoperaTextPrimaryLight,
    surfaceVariant = PoperaSurfaceElevatedLight,
    onSurfaceVariant = PoperaTextSecondaryLight,
    outline = PoperaOutlineLight
)

@Composable
fun PoperaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) PoperaDarkColorScheme else PoperaLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = PoperaTypography,
        shapes = PoperaShapes,
        content = content
    )
}
