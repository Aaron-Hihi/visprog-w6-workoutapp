package com.aaron.exerciseapp.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.viewmodel.ProfileListViewModel

@Composable
fun ProfileScreen(
    viewModel: ProfileListViewModel = viewModel()
) {
    /* ==============================
    =========== VARIABLES ==========
    ============================== */
    // View models
    val profiles = viewModel.profiles.collectAsState().value
    val workouts = viewModel.workouts.collectAsState().value
    val mainProfile = viewModel.mainProfile.collectAsState().value

    // Filter added to profile screen
    val recentFriends = profiles.filter { it.isFriend }
    val recentWorkouts = workouts.filter { it.isSelected }

    // Scroll
    val scrollState = rememberScrollState()

    /* ==============================
    =========== UI LAYOUT ===========
    ============================== */
    Column (
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(top = 32.dp, start = 12.dp, end = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Title for profiles
        Text(
            text = "Profile",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        // Main user profile
        MainProfileCard(profile = mainProfile)

        // Recently added title
        Text(
            text = "Recently Added",
            style = MaterialTheme.typography.titleMedium
        )

        // Friend list
        if (recentFriends.isEmpty()) {
            // If no friends

            // To center the text
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(225.dp),
                contentAlignment = Alignment.Center
            ) {

                // Text no friends yet
                Text(
                    text = "No friends yet.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            }

        } else {
            // Show friends
            ProfileList(
                profiles = recentFriends,
                onAddFriend = { friend ->
                    viewModel.toggleFriend(friend)
                },
                showAddButton = false
            )
        }

        // Recent workouts title
        Text(
            text = "Recent Workouts",
            style = MaterialTheme.typography.titleMedium
        )

        if (recentWorkouts.isEmpty()) {
            // If workout is empty

            // To center the text
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(275.dp),
                contentAlignment = Alignment.Center
            ) {

                // No workout yet text
                Text(
                    text = "No workouts yet.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            }
        } else {

            // Show workout list
            WorkoutList(
                workouts = recentWorkouts,
                onAddWorkout = {} // HomeScreen is read-only
            )
        }
    }
}


@Composable
@Preview(showSystemUi = true, showBackground = true)
fun GreetingPreview() {
    ExerciseAppTheme {
        ProfileScreen()
    }
}