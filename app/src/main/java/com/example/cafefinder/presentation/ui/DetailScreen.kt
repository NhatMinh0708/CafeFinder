package com.example.cafefinder.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cafefinder.presentation.viewmodel.CafeViewModel

@Composable
fun DetailScreen(cafeId: Int, viewModel: CafeViewModel, onBack: () -> Unit) {
    val cafe = viewModel.getCafeById(cafeId) ?: return

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {

        // Hero
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(Brush.verticalGradient(listOf(Color(0xFF009688), Color(0xFF26A69A))))
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.align(Alignment.TopStart).padding(8.dp)
                    .background(Color.White.copy(alpha = 0.3f), CircleShape)
            ) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            IconButton(
                onClick = {},
                modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)
                    .background(Color.White.copy(alpha = 0.3f), CircleShape)
            ) {
                Icon(Icons.Filled.BookmarkBorder, contentDescription = "Save", tint = Color.White)
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {

            // Name + rating
            Text(cafe.name, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("${cafe.address}, ${cafe.district}", fontSize = 14.sp, color = Color.Gray)
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                repeat(5) {
                    Icon(Icons.Filled.Star, contentDescription = null,
                        tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                }
                Text(" ${cafe.rating} (${cafe.reviewCount} reviews)", fontSize = 13.sp, color = Color.Gray)
            }

            Spacer(Modifier.height(16.dp))

            // Work Score card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5F3)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Work Score", fontSize = 14.sp, color = Color(0xFF009688), fontWeight = FontWeight.Medium)
                    Text("${cafe.workScore}", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Color(0xFF009688))
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AssistChip(onClick = {}, label = { Text("⚡ ${cafe.wifiSpeed}M") })
                        AssistChip(onClick = {}, label = { Text("🔌 ${cafe.outlets} outlets") })
                        AssistChip(onClick = {}, label = { Text("🔈 ${cafe.noiseLevel.label}") })
                    }
                    AssistChip(onClick = {}, label = { Text("💵 ${cafe.priceRange.label}") })
                }
            }

            Spacer(Modifier.height(16.dp))

            // Action buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(onClick = {}, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.BookmarkBorder, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Save")
                }
                OutlinedButton(onClick = { viewModel.checkIn(cafe) }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Check In")
                }
                OutlinedButton(onClick = {}, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Directions")
                }
            }

            Spacer(Modifier.height(16.dp))

            // Info
            Text("Opening Hours", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.AccessTime, contentDescription = null,
                    tint = Color.Gray, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text(cafe.openHours, fontSize = 14.sp, color = Color.Gray)
                Spacer(Modifier.width(8.dp))
                Text(
                    if (cafe.isOpen) "Open" else "Closed",
                    color = if (cafe.isOpen) Color(0xFF009688) else Color.Red,
                    fontSize = 13.sp, fontWeight = FontWeight.Medium
                )
            }

            Spacer(Modifier.height(80.dp))
        }
    }

    // Bottom Check In button
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
        Button(
            onClick = { viewModel.checkIn(cafe); onBack() },
            modifier = Modifier.fillMaxWidth().padding(16.dp).height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF009688)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Filled.LocationOn, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Check In Now", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}