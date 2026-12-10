package com.example.lab2pam.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val TealPrimary = Color(0xFF00A8A8)
val TealDark = Color(0xFF007E7E)
val TealLight = Color(0xFFE0F2F1)
val BackgroundLight = Color(0xFFF8F9FA)
val TextPrimary = Color(0xFF212121)
val TextSecondary = Color(0xFF757575)

private val LightColorScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = Color.White,
    primaryContainer = TealLight,
    onPrimaryContainer = TealDark,
    background = BackgroundLight,
    surface = Color.White,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary
)

@Composable
fun Lab2PamTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
