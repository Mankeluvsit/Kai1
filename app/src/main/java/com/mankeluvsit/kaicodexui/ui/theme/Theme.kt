package com.mankeluvsit.kaicodexui.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Kai-CodexUI Brand Colors
val KaiPrimary = Color(0xFF1A1A2E)
val KaiSecondary = Color(0xFF16213E)
val KaiAccent = Color(0xFF0F3460)
val KaiHighlight = Color(0xFFE94560)
val KaiSuccess = Color(0xFF00D9A5)
val KaiWarning = Color(0xFFFFB830)
val KaiError = Color(0xFFFF4757)

private val DarkColorScheme = darkColorScheme(
    primary = KaiHighlight,
    onPrimary = Color.White,
    primaryContainer = KaiAccent,
    onPrimaryContainer = Color.White,
    secondary = KaiSuccess,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF004D40),
    onSecondaryContainer = Color.White,
    tertiary = KaiWarning,
    onTertiary = Color.Black,
    background = KaiPrimary,
    onBackground = Color(0xFFE8E8E8),
    surface = KaiSecondary,
    onSurface = Color(0xFFE8E8E8),
    surfaceVariant = KaiAccent,
    onSurfaceVariant = Color(0xFFB8B8B8),
    error = KaiError,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0F3460),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD1E4FF),
    onPrimaryContainer = Color(0xFF001D36),
    secondary = Color(0xFF00897B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFB2DFDB),
    onSecondaryContainer = Color(0xFF00251A),
    tertiary = Color(0xFFFF8F00),
    onTertiary = Color.White,
    background = Color(0xFFF8F9FA),
    onBackground = Color(0xFF1A1A2E),
    surface = Color.White,
    onSurface = Color(0xFF1A1A2E),
    surfaceVariant = Color(0xFFE7E0EC),
    onSurfaceVariant = Color(0xFF49454F),
    error = KaiError,
    onError = Color.White
)

@Composable
fun KaiCodexUiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
