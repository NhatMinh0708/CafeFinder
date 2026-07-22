package com.example.cafefinder.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cafefinder.domain.model.Cafe
import com.example.cafefinder.presentation.viewmodel.CafeViewModel

private val filters = listOf("All", "Best WiFi", "Quietest", "Open Now", "Nearest")

@Composable
fun ListScreen(viewModel: CafeViewModel, onCafeClick: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {

        // Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Cafés Near You", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Icon(
                imageVector = androidx.compose.material.icons.Icons.Filled.Tune,
                contentDescription = "Filter",
                tint = Color.Gray
            )
        }

        // Filter chips
        LazyRow(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filters) { filter ->
                FilterChip(
                    selected = viewModel.selectedFilter == filter,
                    onClick = { viewModel.selectedFilter = filter },
                    label = { Text(filter) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF009688),
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        // Cafe list
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(viewModel.filteredCafes) { cafe ->
                CafeListItem(cafe = cafe, onClick = { onCafeClick(cafe.id) })
            }
        }
    }
}

@Composable
fun CafeListItem(cafe: Cafe, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Color placeholder for image
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(cafe.placeholderColor())
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(cafe.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text("${cafe.address}, ${cafe.district}", fontSize = 12.sp, color = Color.Gray)
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("⚡ ${cafe.wifiSpeed} Mbps", fontSize = 11.sp)
                    Text("🔌 ${cafe.outlets}", fontSize = 11.sp)
                    Text("🔈 ${cafe.noiseLevel.label}", fontSize = 11.sp)
                }
                Text("${cafe.distanceKm} km away", fontSize = 11.sp, color = Color.Gray)
            }
            //WorkScoreBadge(score = cafe.workScore)
        }
    }
}

fun Cafe.placeholderColor() = when (id % 5) {
    0 -> Color(0xFF4CAF50)
    1 -> Color(0xFF2196F3)
    2 -> Color(0xFF9C27B0)
    3 -> Color(0xFFFF5722)
    else -> Color(0xFF009688)
}