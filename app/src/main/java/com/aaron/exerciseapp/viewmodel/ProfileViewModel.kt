package com.aaron.exerciseapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.aaron.exerciseapp.data.ProfileData
import com.aaron.exerciseapp.data.WorkoutData
import com.aaron.exerciseapp.model.Profile
import com.aaron.exerciseapp.model.Workout
import com.aaron.exerciseapp.model.WorkoutIcon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProfileListViewModel : ViewModel() {

    /* ==============================
    ============  STATES ============
    ============================== */

    // PROFILE
    // Set stateflow
    private val _profiles = MutableStateFlow<List<Profile>>(emptyList())
    private val _mainProfile = MutableStateFlow(ProfileData.myProfile)

    // Get stateflow
    val profiles: StateFlow<List<Profile>> = _profiles
    val mainProfile: StateFlow<Profile> = _mainProfile

    // WORKOUT
    // Set stateflow
    private val _workouts = MutableStateFlow<List<Workout>>(emptyList())

    // Get stateflow
    val workouts: StateFlow<List<Workout>> = _workouts

    // Text field states
    var isAddWorkoutDialogVisible by mutableStateOf(false)
        private set

    var newWorkoutTitle by mutableStateOf("")
        private set

    var newWorkoutType by mutableStateOf("")
        private set

    var newWorkoutCalories by mutableStateOf("")
        private set

    var newWorkoutIcon by mutableStateOf<WorkoutIcon?>(null)
        private set

    /* ==============================
    ========== INIT BLOCKS ==========
    ============================== */
    init {
        loadProfiles()
        loadWorkouts()
    }

    // Load all friends
    fun loadProfiles() {
        _profiles.value = ProfileData.friendProfiles.toList()
    }

    // Load all workouts
    fun loadWorkouts() {
        _workouts.value = WorkoutData.workouts.toList()
    }

    /* ==============================
    ======= PROFILE FUNCTIONS =======
    ============================== */
    // Add profile to friend list
    fun toggleFriend(friend: Profile) {
        val currentFriends = _profiles.value.toMutableList()
        val index = currentFriends.indexOfFirst { it.id == friend.id }

        // If not found, return
        if (index == -1) return

        val currentlyFriend = currentFriends[index].isFriend

        // Toggle isFriend
        val updatedFriend = currentFriends[index].copy(isFriend = !currentlyFriend)
        currentFriends[index] = updatedFriend
        _profiles.value = currentFriends

        // Update friends list
        val updatedMainFriends = if (!currentlyFriend) {
            // Add friend
            _mainProfile.value.friends + updatedFriend
        } else {
            // Remove friend
            _mainProfile.value.friends.filter { it.id != friend.id }
        }

        val updatedMain = _mainProfile.value.copy(
            friends = updatedMainFriends
        )
        _mainProfile.value = updatedMain
    }

    /* ==============================
    ======= WORKOUT FUNCTIONS =======
    ============================== */

    // Toggle workout selection
    fun toggleWorkoutSelection(workout: Workout) {
        val currentWorkouts = _workouts.value.toMutableList()
        val index = currentWorkouts.indexOfFirst { it.id == workout.id }

        if (index == -1) return

        val current = currentWorkouts[index]
        val updated = current.copy(isSelected = !current.isSelected)

        currentWorkouts[index] = updated
        _workouts.value = currentWorkouts
    }


    // Show/hide dialog
    fun showAddWorkoutDialog() {
        isAddWorkoutDialogVisible = true

        // To reset the dialog
        newWorkoutTitle = ""
        newWorkoutType = ""
        newWorkoutCalories = ""
        newWorkoutIcon = null
    }

    fun hideAddWorkoutDialog() {
        isAddWorkoutDialogVisible = false
    }


    // Textfield Logic
    fun onTitleChange(title: String) {
        newWorkoutTitle = title
    }

    fun onTypeChange(type: String) {
        newWorkoutType = type
    }

    fun onCaloriesChange(calories: String) {
        newWorkoutCalories = calories.filter { it.isDigit() }
    }

    fun onIconSelected(icon: WorkoutIcon) {
        newWorkoutIcon = icon
    }

    // Submit workout
    fun submitWorkout() {
        // Var
        val title = newWorkoutTitle
        val type = newWorkoutType
        val calories = newWorkoutCalories
        val icon = newWorkoutIcon

        // Check
        if (title.isNotBlank() && type.isNotBlank() && calories.isNotBlank() && icon != null) {
            val workout = Workout(
                name = title,
                category = type,
                caloriesBurned = calories.toInt(),
                imageVector = icon.icon
            )

            // Add to list
            addWorkout(workout)
        }
    }

    // Add workout to list
    private fun addWorkout(workout: Workout) {
        _workouts.value = _workouts.value + workout

        hideAddWorkoutDialog()
    }

    // Is valid
    val isNewWorkoutValid: Boolean
        get() = newWorkoutTitle.isNotBlank() &&
                newWorkoutType.isNotBlank() &&
                newWorkoutCalories.isNotBlank() &&
                newWorkoutIcon != null
}
