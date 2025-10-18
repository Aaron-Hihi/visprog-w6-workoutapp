package com.aaron.exerciseapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.RemoveCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.exerciseapp.data.WorkoutData
import com.aaron.exerciseapp.model.Workout
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.theme.blue3
import com.aaron.exerciseapp.theme.green
import com.aaron.exerciseapp.theme.green2

@Composable
fun WorkoutCard(
    modifier: Modifier = Modifier,
    workout: Workout,
    onAddWorkout: () -> Unit = {},
    showAddButton: Boolean = false

    ) {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // Card
    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = green
        )
    ) {

        // Card content
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(
                space = 12.dp)
        ) {

            // Workout Circle Background
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(
                        color = green2,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {

                // Workout Icon
                Icon(
                    imageVector = workout.imageVector,
                    contentDescription = "Icon",
                    modifier = Modifier
                        .fillMaxSize(0.5f)
                )
            }

            // Workout info section
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.weight(1f)
            ) {

                // Name & Age
                Text(
                    text = workout.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Black
                )

                // Height & Weight
                Text(
                    text = workout.category,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }

            // Add button
            if (showAddButton) {
                IconButton(
                    onClick = onAddWorkout,
                    modifier = Modifier
                        .size(40.dp)
                ) {
                    Icon(
                        imageVector = if (workout.isSelected) Icons.Default.RemoveCircle
                        else Icons.Default.AddCircle,
                        contentDescription = if (workout.isSelected) "Selected"
                        else "Not Selected",
                        tint = if (workout.isSelected) Color.Red
                        else blue3,
                        modifier = Modifier
                            .fillMaxSize()
                    )
                }
            }
        }
    }
}


@Composable
@Preview(showSystemUi = false, showBackground = true)
fun WorkoutCardPreview() {
    ExerciseAppTheme {
        WorkoutCard(workout = WorkoutData.workouts[0], showAddButton = true)
    }
}
