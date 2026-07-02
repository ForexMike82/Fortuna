package com.example.gymgoalmini.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gymgoalmini.repository.WorkoutRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.*

class WorkoutViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = WorkoutRepository(application.applicationContext)

    val allLogs = repo.getAllLogs()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // Today's logs
    private val todayDate = Date()
    val todayLogs = repo.getLogsForDay(todayDate)
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addLog(exerciseName: String, weight: Float, reps: Int) {
        viewModelScope.launch {
            repo.addLog(exerciseName, weight, reps)
        }
    }
}
