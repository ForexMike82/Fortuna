package com.example.gymgoalmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.gymgoalmini.ui.theme.GymGoalMiniTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GymGoalMiniTheme {
                com.example.gymgoalmini.ui.AppNavHost()
            }
        }
    }
}
