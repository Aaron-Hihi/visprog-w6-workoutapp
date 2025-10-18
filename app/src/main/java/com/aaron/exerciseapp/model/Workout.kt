package com.aaron.exerciseapp.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.ui.graphics.vector.ImageVector

data class Workout (
    val name : String = "",
    val category: String = "",
    val imageVector: ImageVector,
    val caloriesBurned: Int,
    val isSelected : Boolean = false,
    val id : Int = -1
)

enum class WorkoutIcon(val icon: ImageVector) {
    FIRE(Icons.Default.LocalFireDepartment),
    RUN(Icons.AutoMirrored.Default.DirectionsRun),
    LIFT(Icons.Default.FitnessCenter),
    ENERGY(Icons.Default.FlashOn),
    HEART(Icons.Default.Favorite),
    RELAX(Icons.Default.Accessibility)
}