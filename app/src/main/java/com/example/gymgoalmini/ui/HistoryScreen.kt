package com.example.gymgoalmini.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gymgoalmini.data.ExerciseLog
import com.example.gymgoalmini.viewmodel.WorkoutViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HistoryScreen(viewModel: WorkoutViewModel) {
    val logs by viewModel.allLogs.collectAsState(initial = emptyList())
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Verlauf", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(12.dp))
        if (logs.isEmpty()) {
            Text("Noch keine Einträge")
        } else {
            LazyColumn {
                items(logs) { it -> LogRow(it) }
            }
        }
    }
}
