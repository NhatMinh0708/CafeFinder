package com.example.cafefinder.presentation.viewmodel

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.cafefinder.data.repository.CafeRepositoryImpl
import com.example.cafefinder.domain.model.Cafe
import com.example.cafefinder.domain.model.WorkLog
import com.example.cafefinder.domain.usecase.AddWorkLogUseCase
import com.example.cafefinder.domain.usecase.GetCafeByIdUseCase
import com.example.cafefinder.domain.usecase.GetCafesUseCase
import com.example.cafefinder.domain.usecase.GetWorkLogsUseCase

class CafeViewModel : ViewModel() {

    private val repository = CafeRepositoryImpl()

    // UseCases
    private val getCafesUseCase = GetCafesUseCase(repository)
    private val getCafeByIdUseCase = GetCafeByIdUseCase(repository)
    private val getWorkLogsUseCase = GetWorkLogsUseCase(repository)
    private val addWorkLogUseCase = AddWorkLogUseCase(repository)

    // State
    private val _cafes = mutableStateListOf<Cafe>()
    val cafes: List<Cafe> get() = _cafes

    private val _workLogs = mutableStateListOf<WorkLog>()
    val workLogs: List<WorkLog> get() = _workLogs

    var selectedFilter by mutableStateOf("All")

    val filteredCafes by derivedStateOf {
        when (selectedFilter) {
            "Best WiFi"  -> _cafes.sortedByDescending { it.wifiSpeed }
            "Quietest"   -> _cafes.sortedBy { it.noiseLevel.ordinal }
            "Open Now"   -> _cafes.filter { it.isOpen }
            "Nearest"    -> _cafes.sortedBy { it.distanceKm }
            else         -> _cafes.toList()
        }
    }

    val totalMinutesThisWeek by derivedStateOf { _workLogs.take(3).sumOf { it.durationMinutes } }

    init {
        _cafes.addAll(getCafesUseCase())
        _workLogs.addAll(getWorkLogsUseCase())
    }

    fun getCafeById(id: Int): Cafe? = getCafeByIdUseCase(id)

    fun checkIn(cafe: Cafe) {
        val log = WorkLog(
            id = _workLogs.size + 1,
            cafeId = cafe.id,
            cafeName = cafe.name,
            cafeAddress = "${cafe.address}, ${cafe.district}",
            checkInTime = "Just now",
            durationMinutes = 0
        )
        addWorkLogUseCase(log)
        _workLogs.add(0, log)
    }
}