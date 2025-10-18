package com.aaron.exerciseapp.routing

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.aaron.exerciseapp.viewmodel.BottomNavViewModel
import com.aaron.exerciseapp.ui.components.mybottomnav.MyBottomNavBar
import com.aaron.exerciseapp.ui.friends.FriendScreen
import com.aaron.exerciseapp.ui.profile.ProfileScreen
import com.aaron.exerciseapp.ui.workouts.WorkoutScreen
import com.aaron.exerciseapp.viewmodel.ProfileListViewModel

enum class AppView(val title: String, val image: ImageVector? = null) {
    ProfileScreen("Profile", Icons.Default.AccountCircle),
    WorkoutScreen("Workouts", Icons.Default.LocalFireDepartment),
    FriendScreen("Friends", Icons.Default.Group)
}


@Composable
fun AppRouting(
    viewModel: ProfileListViewModel = viewModel(),
    bottomNavViewModel: BottomNavViewModel = viewModel()
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route
    val currentView = AppView.entries.find { it.name == currentRoute }

    // Scaffold view with bottomnav and padding
    Scaffold (

        // Bottom nav bar
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(
                        Alignment.CenterHorizontally
                    )
            ) {
                MyBottomNavBar(navController, bottomNavViewModel)
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)

        // Routing logic
    ) { innerPadding ->
        NavHost(
            modifier = Modifier.padding(innerPadding),
            navController = navController,
            startDestination = AppView.ProfileScreen.name
        ) {
            composable(route = AppView.ProfileScreen.name) {
                ProfileScreen(viewModel)
            }

            composable(route = AppView.WorkoutScreen.name) {
                WorkoutScreen(viewModel)
            }

            composable(route = AppView.FriendScreen.name) {
                FriendScreen(viewModel)
            }
        }
    }
}