package com.example.cafefinder.domain.usecase

import com.example.cafefinder.domain.model.Cafe
import com.example.cafefinder.domain.repository.CafeRepository

class GetCafesUseCase(private val repository: CafeRepository) {
    operator fun invoke(): List<Cafe> = repository.getCafes()
}