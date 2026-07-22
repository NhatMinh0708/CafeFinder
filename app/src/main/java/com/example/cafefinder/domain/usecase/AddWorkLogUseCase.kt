package com.example.cafefinder.domain.usecase

import com.example.cafefinder.domain.model.WorkLog
import com.example.cafefinder.domain.repository.CafeRepository

class AddWorkLogUseCase(private val repository: CafeRepository) {
    operator fun invoke(workLog: WorkLog) = repository.addWorkLog(workLog)
}