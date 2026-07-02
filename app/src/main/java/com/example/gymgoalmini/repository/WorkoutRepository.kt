package com.example.gymgoalmini.repository

import android.content.Context
import com.example.gymgoalmini.data.AppDatabase
import com.example.gymgoalmini.data.ExerciseLog
import kotlinx.coroutines.flow.Flow
import java.util.*

class WorkoutRepository(context: Context) {
    private val dao = AppDatabase.getInstance(context).exerciseLogDao()

    suspend fun addLog(exerciseName: String, weight: Float, reps: Int) {
        val log = ExerciseLog(
            exerciseName = exerciseName,
            weight = weight,
            reps = reps,
            timestamp = System.currentTimeMillis()
        )
        dao.insert(log)
    }

    fun getAllLogs(): Flow<List<ExerciseLog>> = dao.getAllLogs()

    fun getLogsForDay(date: Date): Flow<List<ExerciseLog>> {
        val cal = Calendar.getInstance().apply { time = date }
        cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0); cal.set(Calendar.MILLISECOND, 0)
        val start = cal.timeInMillis
        cal.add(Calendar.DAY_OF_MONTH, 1)
        val end = cal.timeInMillis
        return dao.getLogsBetween(start, end)
    }
}
