package com.example.weather.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = SkyBlue,
    onPrimary = Color.White,
    secondary = DarkBlue,
    background = LightBackground,
    surface = Color.White,
    onSurface = Color(0xFF111111),
    error = ErrorRed
)

private val DarkColors = darkColorScheme(
    primary = SkyBlue,
    secondary = DarkBlue,
    error = ErrorRed
)

@Composable
fun WeatherTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = WeatherTypography,
        content = content
    )
}
