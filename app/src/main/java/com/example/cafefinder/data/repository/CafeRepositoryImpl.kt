package com.example.cafefinder.data.repository

import com.example.cafefinder.data.datasource.CafeFakeDataSource
import com.example.cafefinder.domain.model.Cafe
import com.example.cafefinder.domain.model.WorkLog
import com.example.cafefinder.domain.repository.CafeRepository

class CafeRepositoryImpl : CafeRepository {
    override fun getCafes(): List<Cafe> = CafeFakeDataSource.cafes
    override fun getCafeById(id: Int): Cafe? = CafeFakeDataSource.cafes.find { it.id == id }
    override fun getWorkLogs(): List<WorkLog> = CafeFakeDataSource.workLogs
    override fun addWorkLog(workLog: WorkLog) { CafeFakeDataSource.workLogs.add(workLog) }
}