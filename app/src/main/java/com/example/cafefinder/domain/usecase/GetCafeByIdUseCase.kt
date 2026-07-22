package com.example.cafefinder.domain.usecase

import com.example.cafefinder.domain.model.Cafe
import com.example.cafefinder.domain.repository.CafeRepository

class GetCafeByIdUseCase(private val repository: CafeRepository) {
    operator fun invoke(id: Int): Cafe? = repository.getCafeById(id)
}