package com.aaron.exerciseapp.ui.workouts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.exerciseapp.data.WorkoutData
import com.aaron.exerciseapp.model.Workout
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.ui.components.WorkoutCard

@Composable
fun WorkoutList(
    modifier: Modifier = Modifier,
    workouts: List<Workout>,
    onAddWorkout: (Workout) -> Unit = {},
) {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    Column (
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        workouts.forEach { workout ->
            WorkoutCard(
                workout = workout,
                onAddWorkout = { onAddWorkout(workout) },
                showAddButton = true
            )
        }
    }
}

@Composable
@Preview(showSystemUi = false, showBackground = true)
fun WorkoutListPreview() {
    ExerciseAppTheme {
        val workouts = WorkoutData.workouts
        WorkoutList(workouts = workouts)
    }
}