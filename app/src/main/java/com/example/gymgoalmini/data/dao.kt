package com.example.gymgoalmini.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ExerciseLogDao {
    @Insert
    suspend fun insert(log: ExerciseLog): Long

    @Query("SELECT * FROM exercise_log ORDER BY timestamp DESC")
    fun getAllLogs(): Flow<List<ExerciseLog>>

    @Query("SELECT * FROM exercise_log WHERE timestamp >= :start AND timestamp < :end ORDER BY timestamp DESC")
    fun getLogsBetween(start: Long, end: Long): Flow<List<ExerciseLog>>
}
