package com.example.gymgoalmini.ui.theme

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Shapes
import androidx.compose.material.Typography
import androidx.compose.runtime.Composable
import androidx.compose.material.lightColors
import androidx.compose.ui.graphics.Color

private val LightColors = lightColors(
    primary = Color(0xFF1E88E5),
    primaryVariant = Color(0xFF1565C0),
    secondary = Color(0xFF26A69A)
)

@Composable
fun GymGoalMiniTheme(content: @Composable () -> Unit) {
    MaterialTheme(colors = LightColors, typography = Typography(), shapes = Shapes(), content = content)
}
