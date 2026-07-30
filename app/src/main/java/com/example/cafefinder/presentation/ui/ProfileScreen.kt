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
fun ProfileScreen(viewModel: CafeViewModel) {
    val totalMinutes = viewModel.totalMinutesThisWeek
    val uniqueCafes  = viewModel.workLogs.map { it.cafeId }.distinct().size

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color(0xFF654A3F), Color(0xFF8D6E63))))
                .padding(top = 48.dp, bottom = 24.dp)
        ) {
            IconButton(
                onClick = {},
                modifier = Modifier.align(Alignment.TopEnd).padding(8.dp)
                    .background(Color.White.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(Icons.Filled.Edit, contentDescription = null, tint = Color.White,
                    modifier = Modifier.size(16.dp))
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color.White.copy(alpha = 0.3f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Person, contentDescription = null,
                        tint = Color.White, modifier = Modifier.size(40.dp))
                }
                Spacer(Modifier.height(12.dp))
                Text("Nhat Minh", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("nhm@rmit.edu.vn", color = Color.White.copy(alpha = 0.7f), fontSize = 13.sp)
                Spacer(Modifier.height(8.dp))
                Surface(color = Color.White.copy(alpha = 0.2f), shape = RoundedCornerShape(50)) {
                    Text("🏙️ District 1 Regular", color = Color.White, fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).offset(y = (-16).dp),
            shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                listOf(
                    "47" to "Check-ins",
                    "$uniqueCafes" to "Cafés visited",
                    "${totalMinutes / 60}h" to "Hours worked"
                ).forEachIndexed { i, (value, label) ->
                    Column(
                        modifier = Modifier.weight(1f).padding(vertical = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold,
                            color = Color(0xFF654A3F))
                        Text(label, fontSize = 11.sp, color = Color.Gray)
                    }
                    if (i < 2) Divider(modifier = Modifier.width(1.dp).height(48.dp)
                        .align(Alignment.CenterVertically), color = Color(0xFFF0F0F0))
                }
            }
        }

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Badges", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        listOf("☕" to "Regular", "⚡" to "WiFi Hunter",
                            "🔥" to "5-Day Streak", "🏆" to "Top Worker")
                            .forEach { (emoji, label) ->
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Surface(
                                        color = Color(0xFFEFEBE9),
                                        shape = CircleShape,
                                        modifier = Modifier.size(52.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center,
                                            modifier = Modifier.fillMaxSize()) {
                                            Text(emoji, fontSize = 22.sp)
                                        }
                                    }
                                    Spacer(Modifier.height(4.dp))
                                    Text(label, fontSize = 10.sp, color = Color.Gray)
                                }
                            }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Favorite Café", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                    Spacer(Modifier.height(10.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(48.dp)
                            .background(Color(0xFF654A3F), RoundedCornerShape(10.dp)))
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("The Workshop Saigon", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Visited 18 times · 52h total", fontSize = 11.sp, color = Color.Gray)
                        }
                        WorkScoreBadge(score = 92)
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Card(shape = RoundedCornerShape(16.dp)) {
                Column {
                    listOf(
                        Triple(Icons.Filled.Bookmark,    "Saved Cafés",   "8"),
                        Triple(Icons.Filled.Star,  "My Reviews",    "5"),
                        Triple(Icons.Filled.ThumbUp, "Achievements",  "4"),
                        Triple(Icons.Filled.Settings,    "Settings",      "")
                    ).forEachIndexed { i, (icon, label, count) ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(icon, contentDescription = null,
                                tint = Color(0xFF654A3F), modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(12.dp))
                            Text(label, modifier = Modifier.weight(1f), fontSize = 14.sp)
                            if (count.isNotEmpty()) {
                                Surface(color = Color(0xFFEFEBE9), shape = RoundedCornerShape(50)) {
                                    Text(count, color = Color(0xFF654A3F), fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                                }
                                Spacer(Modifier.width(8.dp))
                            }
                            Icon(Icons.Filled.ChevronRight, contentDescription = null,
                                tint = Color.LightGray, modifier = Modifier.size(18.dp))
                        }
                        if (i < 3) HorizontalDivider(color = Color(0xFFF5F5F5))
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            TextButton(
                onClick = {},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Sign Out", color = Color(0xFFEF5350), fontSize = 14.sp,
                    fontWeight = FontWeight.Medium)
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}