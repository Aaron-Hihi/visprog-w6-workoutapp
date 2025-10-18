package com.aaron.exerciseapp.ui.friends

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.exerciseapp.data.ProfileData
import com.aaron.exerciseapp.model.Profile
import com.aaron.exerciseapp.ui.components.ProfileCard
import com.aaron.exerciseapp.theme.ExerciseAppTheme

@Composable
fun ProfileListGrid(
    modifier: Modifier = Modifier,
    profiles: List<Profile>,
    onAddFriend: (Profile) -> Unit = {},
    showAddButton: Boolean = true
) {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    // Layout
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Profile per row view
        profiles.chunked(2).forEach { rowItems ->

            // Row
            Row (
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {

                // Profile Card
                rowItems.forEach { profile ->
                    ProfileCard(
                        profile = profile,
                        onAddFriend = { onAddFriend(profile) },
                        showAddButton = showAddButton
                    )
                }

                // Fill space if last row only has 1 item
                if (rowItems.size < 2) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
@Preview(showSystemUi = false, showBackground = true)
fun ProfileListPreview() {
    ExerciseAppTheme {
        val profiles = ProfileData.friendProfiles
        ProfileListGrid(profiles = profiles)
    }
}