package com.example.cafefinder.domain.model

data class Cafe(
    val id: Int,
    val name: String,
    val address: String,
    val district: String,
    val rating: Float,
    val reviewCount: Int,
    val wifiSpeed: Int,
    val outlets: Int,
    val noiseLevel: NoiseLevel,
    val priceRange: PriceRange,
    val workScore: Int,
    val isOpen: Boolean,
    val openHours: String,
    val distanceKm: Float
)

enum class NoiseLevel(val label: String) {
    VERY_QUIET("Very Quiet"),
    QUIET("Quiet"),
    MODERATE("Moderate"),
    LOUD("Loud")
}

enum class PriceRange(val label: String) {
    CHEAP("đ"),
    MODERATE("đđ"),
    EXPENSIVE("đđđ")
}