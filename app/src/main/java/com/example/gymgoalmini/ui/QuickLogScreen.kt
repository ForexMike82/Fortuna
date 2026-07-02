package com.example.gymgoalmini.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gymgoalmini.viewmodel.WorkoutViewModel

@Composable
fun QuickLogScreen(onSaved: () -> Unit, viewModel: WorkoutViewModel) {
    var name by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("0") }
    var reps by remember { mutableStateOf("0") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Schnelleingabe", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Übung") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = weight, onValueChange = { weight = it }, label = { Text("Gewicht (kg)") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = reps, onValueChange = { reps = it }, label = { Text("Wiederholungen") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            val w = weight.toFloatOrNull() ?: 0f
            val r = reps.toIntOrNull() ?: 0
            if (name.isNotBlank()) {
                viewModel.addLog(name.trim(), w, r)
                onSaved()
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Speichern")
        }
    }
}
