package com.salvah.neara.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val NearaGreen = Color(0xFF16C172)
val NearaGreen2 = Color(0xFF22D35E)
val NearaDark = Color(0xFF0D1117)
val NearaNavy = Color(0xFF1A2230)
val NearaLightBg = Color(0xFFF6F8F7)

private val Light = lightColorScheme(primary = NearaGreen, secondary = NearaGreen2, background = NearaLightBg, surface = Color.White, onPrimary = Color.White, onSurface = Color(0xFF101418))
private val Dark = darkColorScheme(primary = NearaGreen, secondary = NearaGreen2, background = NearaDark, surface = NearaNavy, onPrimary = Color.Black, onSurface = Color.White)

@Composable
fun NearaTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) Dark else Light, content = content)
}
