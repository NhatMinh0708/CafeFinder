package com.example.cafefinder.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cafefinder.domain.model.Cafe
import com.example.cafefinder.presentation.viewmodel.CafeViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun MapScreen(viewModel: CafeViewModel, onCafeClick: (Int) -> Unit) {
    val centerPosition = LatLng(10.7769, 106.7009)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(centerPosition, 14f)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(12.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Search cafés in District 1...") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.LightGray
                )
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState
            ) {
                viewModel.cafes.forEach { cafe ->
                    val mockLat = 10.7769 + (cafe.id % 5 * 0.002)
                    val mockLng = 106.7009 + (cafe.id % 3 * 0.003)
                    val position = LatLng(mockLat, mockLng)

                    Marker(
                        state = MarkerState(position = position),
                        title = cafe.name,
                        snippet = "⚡ ${cafe.wifiSpeed}M | 🔈 ${cafe.noiseLevel.label}",
                        onInfoWindowClick = {
                            onCafeClick(cafe.id)
                        }
                    )
                }
            }

            Button(
                onClick = {},
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF654A3F))
            ) {
                Icon(Icons.Filled.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("I'm Working Here")
            }
        }

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(viewModel.cafes.take(4)) { cafe ->
                CafeMapCard(cafe = cafe, onClick = { onCafeClick(cafe.id) })
            }
        }
    }
}

@Composable
fun CafeMapCard(cafe: Cafe, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(cafe.name, fontWeight = FontWeight.Bold, fontSize = 14.sp,
                    modifier = Modifier.weight(1f))
                WorkScoreBadge(score = cafe.workScore)
            }
            Spacer(Modifier.height(4.dp))
            Text("${cafe.distanceKm} km • ${if (cafe.isOpen) "Open now" else "Closed"}",
                fontSize = 12.sp, color = Color.Gray)
            Spacer(Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("⚡ ${cafe.wifiSpeed}M", fontSize = 11.sp)
                Text("🔌 ${cafe.outlets}", fontSize = 11.sp)
                Text("🔈 ${cafe.noiseLevel.label}", fontSize = 11.sp)
            }
        }
    }
}