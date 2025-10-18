package com.aaron.exerciseapp.ui.workouts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.ui.workouts.WorkoutList
import com.aaron.exerciseapp.viewmodel.ProfileListViewModel

@Composable
fun WorkoutScreen(
    viewModel: ProfileListViewModel = viewModel()
) {
    /* ==============================
    =========== VARIABLES ==========
    ============================== */
    // View models
    val workouts = viewModel.workouts.collectAsState().value

    // Scroll
    val scrollState = rememberScrollState()

    /* ==============================
    =========== UI LAYOUT ===========
    ============================== */
    // Layout
    Column (
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(top = 32.dp, start = 12.dp, end = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Title for Workout
        Text(
            text = "Workouts",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        // Workout List
        WorkoutList(
            workouts = workouts,
            onAddWorkout = { workout ->
                viewModel.toggleWorkoutSelection(workout)
            }
        )
    }
}


@Composable
@Preview(showSystemUi = true, showBackground = true)
fun GreetingPreview() {
    ExerciseAppTheme {
        WorkoutScreen()
    }
}