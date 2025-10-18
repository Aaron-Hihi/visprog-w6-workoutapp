package com.aaron.exerciseapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.aaron.exerciseapp.routing.AppRouting
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.viewmodel.BottomNavViewModel
import com.aaron.exerciseapp.viewmodel.ProfileListViewModel

class MainActivity : ComponentActivity() {
    private val profileViewModel: ProfileListViewModel by viewModels()
    private val bottomNavViewModel: BottomNavViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ExerciseAppTheme {
                AppRouting(
                    viewModel = profileViewModel,
                    bottomNavViewModel = bottomNavViewModel
                )
            }
        }
    }
}