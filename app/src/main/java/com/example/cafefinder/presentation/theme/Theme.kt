package com.example.cafefinder.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val Teal600  = Color(0xFF009688)
private val Teal800  = Color(0xFF00695C)
private val Teal200  = Color(0xFF80CBC4)
private val BgLight  = Color(0xFFF8F9FA)
private val OnSurface = Color(0xFF1C1B1F)


private val LightColors = lightColorScheme(
    primary          = Teal600,
    onPrimary        = Color.White,
    primaryContainer = Teal200,
    secondary        = Teal800,
    onSecondary      = Color.White,
    background       = BgLight,
    surface          = BgLight,
    onBackground     = OnSurface,
    onSurface        = OnSurface,
)

private val AppTypography = Typography(
    headlineLarge = TextStyle(fontSize = 28.sp, fontWeight = FontWeight.Bold),
    headlineMedium = TextStyle(fontSize = 22.sp, fontWeight = FontWeight.Bold),
    titleLarge  = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.SemiBold),
    titleMedium = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Medium),
    bodyLarge   = TextStyle(fontSize = 14.sp),
    bodyMedium  = TextStyle(fontSize = 13.sp),
    labelSmall  = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Medium),
)

@Composable
fun CafeFinderTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography  = AppTypography,
        content     = content
    )
}