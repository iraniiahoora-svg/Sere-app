package com.sere.app

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF5EB5F7),
    onPrimary = Color(0xFF00263F),
    background = Color(0xFF17212B),
    onBackground = Color(0xFFF1F5F9),
    surface = Color(0xFF17212B),
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = Color(0xFF232E3C),
    onSurfaceVariant = Color(0xFF8D9BAA),
    surfaceContainer = Color(0xFF1C2733),
    surfaceContainerHigh = Color(0xFF2B3948),
    secondaryContainer = Color(0xFF22384D),
    onSecondaryContainer = Color(0xFF5EB5F7)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF3390EC),
    onPrimary = Color.White,
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF111111),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF111111),
    surfaceVariant = Color(0xFFF1F3F5),
    onSurfaceVariant = Color(0xFF6B7785),
    surfaceContainer = Color(0xFFF7F8FA),
    surfaceContainerHigh = Color(0xFFEDEFF2),
    secondaryContainer = Color(0xFFDCEBFB),
    onSecondaryContainer = Color(0xFF3390EC)
)

@Composable
fun SereTheme(dark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (dark) DarkColors else LightColors,
        content = content
    )
}
