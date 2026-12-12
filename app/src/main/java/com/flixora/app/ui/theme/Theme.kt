package com.flixora.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val FlixoraColorScheme = darkColorScheme(
    primary = FlixoraRed,
    onPrimary = FlixoraWhite,
    secondary = FlixoraDarkRed,
    background = FlixoraBlack,
    onBackground = FlixoraWhite,
    surface = FlixoraSurface,
    onSurface = FlixoraWhite
)

@Composable
fun FlixoraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FlixoraColorScheme,
        content = content
    )
}
