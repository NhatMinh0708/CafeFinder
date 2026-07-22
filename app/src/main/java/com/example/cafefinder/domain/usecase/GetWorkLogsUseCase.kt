package com.example.cafefinder.domain.usecase

import com.example.cafefinder.domain.model.WorkLog
import com.example.cafefinder.domain.repository.CafeRepository

class GetWorkLogsUseCase(private val repository: CafeRepository) {
    operator fun invoke(): List<WorkLog> = repository.getWorkLogs()
}