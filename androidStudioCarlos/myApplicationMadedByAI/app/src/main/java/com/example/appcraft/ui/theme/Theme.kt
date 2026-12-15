package com.example.appcraft.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/**
 * ============================================================================
 * TEMA ESTILO APPLE / IOS (Cupertino Design System)
 * ============================================================================
 * Define los colores oficiales de la interfaz de usuario de Apple (iOS System Colors):
 * - Fondos grises claros característicos de iOS (`#F2F2F7`)
 * - Azul sistema iOS (`#007AFF`)
 * - Tarjetas blancas limpias con bordes sutiles y esquinas redondeadas
 * ============================================================================
 */

private val IOSLightColorScheme = lightColorScheme(
    primary = Color(0xFF007AFF),          // iOS System Blue
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE5F1FF),
    onPrimaryContainer = Color(0xFF0040DD),
    secondary = Color(0xFF34C759),        // iOS System Green
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE3FCEF),
    onSecondaryContainer = Color(0xFF006622),
    background = Color(0xFFF2F2F7),       // iOS Grouped Background Gray
    onBackground = Color(0xFF000000),
    surface = Color(0xFFFFFFFF),          // iOS Grouped TableView Cell Background
    onSurface = Color(0xFF000000),
    surfaceVariant = Color(0xFFE5E5EA),
    onSurfaceVariant = Color(0xFF8E8E93)  // iOS System Gray
)

private val IOSDarkColorScheme = darkColorScheme(
    primary = Color(0xFF0A84FF),          // iOS Dark System Blue
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF003884),
    onPrimaryContainer = Color(0xFFD6E4FF),
    secondary = Color(0xFF30D158),        // iOS Dark System Green
    onSecondary = Color(0xFF000000),
    secondaryContainer = Color(0xFF004D1A),
    onSecondaryContainer = Color(0xFFD1FAD7),
    background = Color(0xFF000000),       // iOS Dark Pure Black Background
    onBackground = Color(0xFFFFFFFF),
    surface = Color(0xFF1C1C1E),          // iOS Dark Grouped Cell
    onSurface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFF2C2C2E),
    onSurfaceVariant = Color(0xFF8E8E93)
)

@Composable
fun AppCraftTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Desactivado para forzar el aspecto nativo Apple iOS
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) IOSDarkColorScheme else IOSLightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val windowInsetsController = WindowCompat.getInsetsController(window, view)
            windowInsetsController.isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
