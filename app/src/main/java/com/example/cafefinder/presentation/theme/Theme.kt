package com.example.cafefinder.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val BrownPrimary    = Color(0xFF654A3F)
private val BrownSecondary  = Color(0xFF8D6E63)
private val CreamBackground = Color(0xFFFFF3E0)
private val BgLight         = Color(0xFFF8F9FA)
private val OnSurface       = Color(0xFF1C1B1F)

private val LightColors = lightColorScheme(
    primary          = BrownPrimary,
    onPrimary        = Color.White,
    primaryContainer = BrownSecondary,
    secondary        = BrownSecondary,
    onSecondary      = Color.White,
    background       = CreamBackground,
    surface          = BgLight,
    onBackground     = OnSurface,
    onSurface        = OnSurface,
)

private val AppTypography = Typography(
    headlineLarge  = TextStyle(fontSize = 28.sp, fontWeight = FontWeight.Bold),
    headlineMedium = TextStyle(fontSize = 22.sp, fontWeight = FontWeight.Bold),
    titleLarge   = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.SemiBold),
    titleMedium  = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Medium),
    bodyLarge    = TextStyle(fontSize = 14.sp),
    bodyMedium   = TextStyle(fontSize = 13.sp),
    labelSmall   = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Medium),
)

@Composable
fun CafeFinderTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography  = AppTypography,
        content     = content
    )
}