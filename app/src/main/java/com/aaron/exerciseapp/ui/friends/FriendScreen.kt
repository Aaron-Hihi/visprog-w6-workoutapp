package com.aaron.exerciseapp.ui.friends

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.viewmodel.ProfileListViewModel

@Composable
fun FriendScreen(
    viewModel: ProfileListViewModel = viewModel()
) {
    /* ==============================
    =========== VARIABLES ==========
    ============================== */
    // View models
    val profiles = viewModel.profiles.collectAsState().value

    // Scroll
    val scrollState = rememberScrollState()

    /* ==============================
    =========== UI LAYOUT ===========
    ============================== */

    // Layout
    Column (
        modifier = Modifier
            .fillMaxWidth()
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

        // Friend suggestion list
        ProfileListGrid(
            profiles = profiles,
            onAddFriend = { friend ->
                viewModel.toggleFriend(friend)
            }
        )
    }
}


@Composable
@Preview(showSystemUi = true, showBackground = true)
fun GreetingPreview() {
    ExerciseAppTheme {
        FriendScreen()
    }
}