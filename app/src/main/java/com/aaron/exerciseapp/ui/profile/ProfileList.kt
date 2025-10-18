package com.aaron.exerciseapp.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.exerciseapp.data.ProfileData
import com.aaron.exerciseapp.model.Profile
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.ui.components.ProfileCard

@Composable
fun ProfileList(
    modifier: Modifier = Modifier,
    profiles: List<Profile>,
    onAddFriend: (Profile) -> Unit = {},
    showAddButton: Boolean = false
) {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            items = profiles,
            key = { profile -> profile.id }
        ) { profile ->
            ProfileCard(
                profile = profile,
                onAddFriend = { onAddFriend(profile) },
                showAddButton = showAddButton
            )
        }
    }
}

@Composable
@Preview(showSystemUi = false, showBackground = true)
fun ProfileListPreview() {
    ExerciseAppTheme {
        val profiles = ProfileData.friendProfiles
        ProfileList(profiles = profiles)
    }
}