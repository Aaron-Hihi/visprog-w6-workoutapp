package com.aaron.exerciseapp.data

import com.aaron.exerciseapp.model.Profile

object ProfileData {
    val myProfile = Profile (
        name = "Aaron H.",
        age = 21,
        height = 190f,
        weight = 80f,
        streakAmount = 14,
        id = 0
    )
    val friendProfiles: MutableList<Profile> = mutableListOf(
        Profile(
            name = "Evan M.",
            age = 29,
            height = 170f,
            weight = 60f,
            id = 1
        ),

        Profile(
            name = "Tanjung D.",
            age = 21,
            height = 170f,
            weight = 60f,
            id = 2
        ),

        Profile(
            name = "RudiTak",
            age = 18,
            height = 170f,
            weight = 60f,
            id = 3
        ),

        Profile(
            name = "Jermy E.",
            age = 12,
            height = 90f,
            weight = 350f,
            id = 4
        ),

        Profile(
            name = "Terence E.",
            age = 12,
            height = 100f,
            weight = 400f,
            id = 5
        ),

        Profile(
            name = "Cello M.",
            age = 18,
            height = 60f,
            weight = 20f,
            id = 6
        ),

        Profile(
            name = "Felix R.",
            age = 15,
            height = 150f,
            weight = 150f,
            id = 7
        ),
    )
}