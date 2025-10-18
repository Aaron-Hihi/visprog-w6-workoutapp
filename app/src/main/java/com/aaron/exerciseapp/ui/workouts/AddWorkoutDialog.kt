package com.aaron.exerciseapp.ui.workouts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.exerciseapp.model.Workout
import com.aaron.exerciseapp.model.WorkoutIcon
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.theme.blue3
import com.aaron.exerciseapp.viewmodel.ProfileListViewModel

@Composable
fun AddWorkoutDialog(
    viewModel: ProfileListViewModel = viewModel()
) {
    if (!viewModel.isAddWorkoutDialogVisible) return // Show the dialog Dialog(onDismissRequest = { viewModel.hideAddWorkoutDialog() }) {
    Dialog(onDismissRequest = { viewModel.hideAddWorkoutDialog() }) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, shape = RoundedCornerShape(24.dp))
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Text(
                text = "Add Workout",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            // Workout Title
            TextField(
                value = viewModel.newWorkoutTitle,
                onValueChange = { viewModel.onTitleChange(it) },
                label = { Text("Workout Title") },
                placeholder = { Text("e.g. Morning Run") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Type
            TextField(
                value = viewModel.newWorkoutType,
                onValueChange = { viewModel.onTypeChange(it) },
                label = { Text("Type") },
                placeholder = { Text("e.g. Cardio, Strength") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Calories
            TextField(
                value = viewModel.newWorkoutCalories,
                onValueChange = { viewModel.onCaloriesChange(it) },
                label = { Text("Calories Burned") },
                placeholder = { Text("e.g. 200") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )


            // Icon Selection
            Text(text = "Choose Icon", style = MaterialTheme.typography.bodyMedium)
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                WorkoutIcon.values().forEach { icon ->
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(42.dp)
                            .background(
                                color = if (viewModel.newWorkoutIcon == icon) Color(0xFFDDEEFF) else Color(
                                    0xFFF0F0F0
                                ),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { viewModel.onIconSelected(icon) },
                    ) {
                        Icon(
                            imageVector = icon.icon,
                            contentDescription = null,
                            tint = if (viewModel.newWorkoutIcon == icon) MaterialTheme.colorScheme.primary else Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Buttons
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { viewModel.submitWorkout() },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = viewModel.isNewWorkoutValid,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (viewModel.isNewWorkoutValid) blue3 else Color.Gray,
                        contentColor = Color.White
                    )
                ) {
                    Text("Save Workout")
                }

                Button(
                    onClick = { viewModel.hideAddWorkoutDialog() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cancel", color = Color.White)
                }
            }
        }
    }
}


@Composable
@Preview(showSystemUi = false, showBackground = true)
fun AddWorkoutDialogPreview() {
    ExerciseAppTheme {
        AddWorkoutDialog()
    }
}