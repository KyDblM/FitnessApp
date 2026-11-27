package com.example.fitapp.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Orange40,
    onPrimary = White,

    secondary = Orange80,
    onSecondary = White,

    background = Beige90,
    onBackground = Gray10,

    surface = Gray80,
    onSurface = Gray10,
    onSurfaceVariant = Gray50,

    error = Orange40
)

private val LightColorScheme = lightColorScheme(
    primary = Orange40,
    onPrimary = White,

    secondary = Orange80,
    onSecondary = White,

    background = Beige90,
    onBackground = Gray10,

    surface = Gray80,
    onSurface = Gray10,
    onSurfaceVariant = Gray50,

    error = Orange40
)

@Composable
fun FitAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}