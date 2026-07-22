package com.example.cafefinder.domain.repository

import com.example.cafefinder.domain.model.Cafe
import com.example.cafefinder.domain.model.WorkLog

interface CafeRepository {
    fun getCafes(): List<Cafe>
    fun getCafeById(id: Int): Cafe?
    fun getWorkLogs(): List<WorkLog>
    fun addWorkLog(workLog: WorkLog)
}