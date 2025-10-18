package com.aaron.exerciseapp.model

data class Profile (
    val name : String = "",
    val age: Int = 0,
    val height: Float = 0f,
    val weight: Float = 0f,
    val streakAmount: Int = 0,
    val friends: List<Profile> = emptyList(),
    val id: Int = -1,
    val isFriend: Boolean = false
) {

    // Get friends amount
    fun friendAmount(): Int {
        return friends.size
    }
}