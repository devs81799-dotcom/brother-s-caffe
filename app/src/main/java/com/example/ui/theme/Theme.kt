package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = SophisticatedGold,
    secondary = Slate400,
    tertiary = EmeraldGreen,
    background = DeepCharcoal,
    surface = DarkSurface,
    surfaceVariant = BrightSurface,
    error = CrimsonAccent,
    onPrimary = DeepCharcoal,
    onSecondary = Slate100,
    onTertiary = DeepCharcoal,
    onBackground = Slate100,
    onSurface = Slate100,
    onSurfaceVariant = Slate400
)

private val LightColorScheme = lightColorScheme(
    primary = SophisticatedGold,
    secondary = Slate500,
    tertiary = EmeraldGreen,
    background = WarmGoldCream,
    surface = MarbleSurface,
    surfaceVariant = WarmGoldCream,
    error = CrimsonAccent,
    onPrimary = Color.White,
    onSecondary = RichCharcoalText,
    onTertiary = Color.White,
    onBackground = RichCharcoalText,
    onSurface = RichCharcoalText,
    onSurfaceVariant = Slate500
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Enforce our custom Sophisticated Dark theme strictly!
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
