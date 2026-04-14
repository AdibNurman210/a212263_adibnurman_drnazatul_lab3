package com.example.a212263_adibnurman_drnazatul_lab3.ui.theme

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

// 1. Definisikan warna untuk Dark Mode
private val DarkColorScheme = darkColorScheme(
    primary = BrandPrimary,      // Biru Gelap dari Color.kt
    secondary = BrandAccent,     // Teal dari Color.kt
    tertiary = Purple80,
    background = Color(0xFF121212), // Hitam/Kelabu gelap untuk background
    surface = Color(0xFF1E1E1E),    // Warna kad dalam dark mode
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White
)

// 2. Definisikan warna untuk Light Mode (Kekalkan sebagai backup)
private val LightColorScheme = lightColorScheme(
    primary = BrandPrimary,
    secondary = BrandAccent,
    tertiary = Purple40,
    background = BgColor,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F)
)

@Composable
fun Lab3Theme(
    // Ubah default ini kepada 'true' jika mahu sentiasa Dark Mode
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    // Memilih scheme berdasarkan parameter darkTheme
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Menukar warna status bar di atas phone
            window.statusBarColor = colorScheme.primary.toArgb()
            // Menentukan ikon status bar (bateri/jam) jadi putih atau hitam
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}