package com.example.cafefinder.data.datasource

import com.example.cafefinder.domain.model.Cafe
import com.example.cafefinder.domain.model.NoiseLevel
import com.example.cafefinder.domain.model.PriceRange
import com.example.cafefinder.domain.model.WorkLog

object CafeFakeDataSource {

    val cafes = listOf(
        Cafe(
            id = 1, name = "The Workshop Saigon",
            address = "27 Đinh Tiên Hoàng", district = "District 1",
            rating = 4.8f, reviewCount = 234,
            wifiSpeed = 100, outlets = 12, noiseLevel = NoiseLevel.VERY_QUIET,
            priceRange = PriceRange.MODERATE, workScore = 92,
            isOpen = true, openHours = "8:00 - 22:00", distanceKm = 0.3f
        ),
        Cafe(
            id = 2, name = "Shin Coffee",
            address = "72 Pasteur", district = "District 1",
            rating = 4.5f, reviewCount = 180,
            wifiSpeed = 80, outlets = 8, noiseLevel = NoiseLevel.QUIET,
            priceRange = PriceRange.CHEAP, workScore = 88,
            isOpen = true, openHours = "7:00 - 21:00", distanceKm = 0.5f
        ),
        Cafe(
            id = 3, name = "Oi Café",
            address = "45 Nguyễn Huệ", district = "District 1",
            rating = 4.3f, reviewCount = 156,
            wifiSpeed = 75, outlets = 10, noiseLevel = NoiseLevel.MODERATE,
            priceRange = PriceRange.MODERATE, workScore = 85,
            isOpen = true, openHours = "8:00 - 23:00", distanceKm = 0.8f
        ),
        Cafe(
            id = 4, name = "Cộng Cà Phê",
            address = "34 Lê Lợi", district = "District 1",
            rating = 4.1f, reviewCount = 320,
            wifiSpeed = 50, outlets = 6, noiseLevel = NoiseLevel.MODERATE,
            priceRange = PriceRange.CHEAP, workScore = 78,
            isOpen = false, openHours = "7:30 - 22:30", distanceKm = 1.0f
        ),
        Cafe(
            id = 5, name = "The Coffee House",
            address = "91 Hai Bà Trưng", district = "District 1",
            rating = 4.4f, reviewCount = 210,
            wifiSpeed = 65, outlets = 9, noiseLevel = NoiseLevel.QUIET,
            priceRange = PriceRange.CHEAP, workScore = 82,
            isOpen = true, openHours = "7:00 - 22:00", distanceKm = 1.2f
        ),
        Cafe(
            id = 6, name = "Phúc Long Coffee",
            address = "10 Đinh Lễ", district = "District 1",
            rating = 4.2f, reviewCount = 190,
            wifiSpeed = 60, outlets = 5, noiseLevel = NoiseLevel.LOUD,
            priceRange = PriceRange.CHEAP, workScore = 70,
            isOpen = true, openHours = "6:30 - 22:00", distanceKm = 1.5f
        )
    )

    val workLogs = mutableListOf(
        WorkLog(
            id = 1, cafeId = 1, cafeName = "The Workshop Saigon",
            cafeAddress = "27 Đinh Tiên Hoàng, District 1",
            checkInTime = "Today, 9:30 AM", durationMinutes = 225
        ),
        WorkLog(
            id = 2, cafeId = 2, cafeName = "Shin Coffee",
            cafeAddress = "72 Pasteur, District 1",
            checkInTime = "Yesterday, 2:15 PM", durationMinutes = 140
        ),
        WorkLog(
            id = 3, cafeId = 1, cafeName = "The Workshop Saigon",
            cafeAddress = "27 Đinh Tiên Hoàng, District 1",
            checkInTime = "Dec 20, 10:00 AM", durationMinutes = 255
        )
    )
}