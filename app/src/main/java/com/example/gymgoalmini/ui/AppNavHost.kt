package com.example.gymgoalmini.ui

import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.gymgoalmini.viewmodel.WorkoutViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val vm: WorkoutViewModel = viewModel()

    Scaffold { innerPadding ->
        NavHost(navController = navController, startDestination = "home") {
            composable("home") {
                HomeScreen(
                    viewModel = vm,
                    onQuickAdd = { navController.navigate("quicklog") },
                    onHistory = { navController.navigate("history") }
                )
            }
            composable("quicklog") {
                QuickLogScreen(onSaved = { navController.popBackStack() }, viewModel = vm)
            }
            composable("history") {
                HistoryScreen(viewModel = vm)
            }
        }
    }
}
