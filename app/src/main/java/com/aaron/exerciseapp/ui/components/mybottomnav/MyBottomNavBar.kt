package com.aaron.exerciseapp.ui.components.mybottomnav

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.aaron.exerciseapp.routing.AppView
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.viewmodel.BottomNavViewModel

@Composable
fun MyBottomNavBar(
    navController: NavController = rememberNavController(),
    viewModel: BottomNavViewModel = viewModel()
) {
    val currentTab by viewModel.currentTab.collectAsState()

    val items = listOf(AppView.ProfileScreen, AppView.WorkoutScreen, AppView.FriendScreen)

    // Row for layout bottom nav
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .wrapContentWidth()
            .background(
                color = Color.White,
                shape = RoundedCornerShape(32.dp)
            )
    ) {

        // All nav items
        items.forEach { item ->
            BottomNavIcon(
                navItem = item,
                selected = currentTab == item,
                onClick = {
                    viewModel.selectTab(item)
                    navController.navigate(item.name)
                }
            )
        }
    }
}



@Composable
@Preview(showSystemUi = false, showBackground = true)
fun BottomNavPreview() {
    ExerciseAppTheme {
        MyBottomNavBar()
    }
}