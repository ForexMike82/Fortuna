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
fun HomeScreen(viewModel: WorkoutViewModel, onQuickAdd: () -> Unit, onHistory: () -> Unit) {
    val todayLogs by viewModel.todayLogs.collectAsState(initial = emptyList())
    Scaffold(
        topBar = { TopAppBar(title = { Text("GymGoal Mini") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onQuickAdd) { Text("+") }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Button(onClick = onHistory, modifier = Modifier.fillMaxWidth()) {
                Text("Verlauf ansehen")
            }
            Spacer(Modifier.height(16.dp))
            Text("Heute", style = MaterialTheme.typography.h6)
            Spacer(Modifier.height(8.dp))
            if (todayLogs.isEmpty()) {
                Text("Noch keine Einträge heute. Schnelleingabe mit +")
            } else {
                LazyColumn {
                    items(todayLogs) { it -> LogRow(it) }
                }
            }
        }
    }
}

@Composable
fun LogRow(log: ExerciseLog) {
    val df = SimpleDateFormat("HH:mm", Locale.getDefault())
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), elevation = 2.dp) {
        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text(log.exerciseName, style = MaterialTheme.typography.subtitle1)
                Text("${log.reps} reps • ${log.weight} kg", style = MaterialTheme.typography.body2)
            }
            Text(df.format(Date(log.timestamp)))
        }
    }
}
