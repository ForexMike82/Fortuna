package com.example.gymgoalmini.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exercise_log")
data class ExerciseLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val exerciseName: String,
    val weight: Float,
    val reps: Int,
    val timestamp: Long
)
