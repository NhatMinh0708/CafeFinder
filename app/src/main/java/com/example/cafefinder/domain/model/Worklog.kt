package com.example.cafefinder.domain.model

data class WorkLog(
    val id: Int,
    val cafeId: Int,
    val cafeName: String,
    val cafeAddress: String,
    val checkInTime: String,
    val durationMinutes: Int
) {
    val durationFormatted: String
        get() {
            val h = durationMinutes / 60
            val m = durationMinutes % 60
            return if (h > 0) "${h}h ${m}m" else "${m}m"
        }
}