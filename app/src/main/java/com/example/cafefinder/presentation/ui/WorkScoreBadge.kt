package com.example.cafefinder.presentation.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WorkScoreBadge(score: Int) {
    val color = when {
        score >= 90 -> Color(0xFF654A3F)
        score >= 80 -> Color(0xFF8D6E63)
        score >= 70 -> Color(0xFFFFB300)
        else        -> Color(0xFFEF5350)
    }
    Surface(color = color, shape = CircleShape) {
        Text(
            text = "$score",
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}