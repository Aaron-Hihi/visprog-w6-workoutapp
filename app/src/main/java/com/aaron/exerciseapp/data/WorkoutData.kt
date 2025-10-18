package com.aaron.exerciseapp.data

import com.aaron.exerciseapp.model.Workout
import com.aaron.exerciseapp.model.WorkoutIcon

object WorkoutData {
    val workouts: List<Workout> = listOf(
        Workout(
            name = "Morning Yoga",
            category = "Flexibility",
            imageVector = WorkoutIcon.HEART.icon,
            caloriesBurned = 150,
            id = 0
        ),

        Workout(
            name = "Cardio Blast",
            category = "Cardio",
            imageVector = WorkoutIcon.RUN.icon,
            caloriesBurned = 400,
            id = 1
        ),

        Workout(
            name = "Strength Training",
            category = "Strength",
            imageVector = WorkoutIcon.LIFT.icon,
            caloriesBurned = 350,
            id = 2
        ),

        Workout(
            name = "Evening Run",
            category = "Cardio",
            imageVector = WorkoutIcon.ENERGY.icon,
            caloriesBurned = 300,
            id = 3
        )
    )
}
