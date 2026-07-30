package com.example.cafefinder.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cafefinder.domain.model.WorkLog
import com.example.cafefinder.presentation.viewmodel.CafeViewModel

@Composable
fun WorkLogScreen(viewModel: CafeViewModel) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Week", "Month", "All Time")

    val totalMinutes = viewModel.totalMinutesThisWeek
    val totalH = totalMinutes / 60
    val totalM = totalMinutes % 60

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Work Log", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tabs.forEachIndexed { i, tab ->
                FilterChip(
                    selected = selectedTab == i,
                    onClick = { selectedTab = i },
                    label = { Text(tab) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF654A3F),
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF654A3F)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("↗ This Week", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
                Spacer(Modifier.height(4.dp))
                Text("${totalH}h ${totalM}m", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Bold)
                Text("+2h 15m from last week", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
            }
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Star, contentDescription = null,
                            tint = Color(0xFF654A3F), modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Favorite Spot", fontSize = 11.sp, color = Color.Gray)
                    }
                    Text("The Workshop", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
            Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.LocalFireDepartment, contentDescription = null,
                            tint = Color(0xFFFF5722), modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Streak", fontSize = 11.sp, color = Color.Gray)
                    }
                    Text("5 days 🔥", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Text("Recent Check-ins", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
        Spacer(Modifier.height(8.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(viewModel.workLogs) { log ->
                WorkLogItem(log = log)
            }
        }
    }
}

@Composable
fun WorkLogItem(log: WorkLog) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(0xFF654A3F), RoundedCornerShape(8.dp))
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(log.cafeName, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(log.cafeAddress, fontSize = 11.sp, color = Color.Gray)
                Text(log.checkInTime, fontSize = 11.sp, color = Color.Gray)
            }
            Text(
                log.durationFormatted,
                color = Color(0xFF654A3F),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}