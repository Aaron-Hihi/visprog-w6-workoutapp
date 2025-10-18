package com.aaron.exerciseapp.ui.components.mybottomnav

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.exerciseapp.data.ProfileData
import com.aaron.exerciseapp.routing.AppView
import com.aaron.exerciseapp.theme.ExerciseAppTheme
import com.aaron.exerciseapp.theme.blue3
import com.aaron.exerciseapp.theme.gray
import com.aaron.exerciseapp.ui.components.ProfileCard

@Composable
fun BottomNavIcon(
    navItem: AppView,
    selected: Boolean,
    onClick: () -> Unit

) {

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // Background
    Box(
        modifier = if (selected) {
            Modifier
                .padding(4.dp)
                .background(
                color = gray,
                shape = RoundedCornerShape(48.dp)
            )
                .height(60.dp)
                .clickable(onClick = onClick)

        } else {
            Modifier
                .padding(4.dp)
                .background(
                color = Color.Transparent,
                shape = RoundedCornerShape(32.dp)
            )
                .height(60.dp)
                .clickable(onClick = onClick)
        },

        contentAlignment = Alignment.Center

    ) {

        // Layout
        Column (
            modifier = Modifier
                .padding(vertical = 2.dp, horizontal = 32.dp),
            verticalArrangement = Arrangement.spacedBy(
                space = 4.dp,
                alignment = Alignment.Bottom
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Icon
            navItem.image?.let {
                Icon(
                    imageVector = it,
                    contentDescription = navItem.name,
                    tint = if (selected) blue3 else Color.Black,

                    modifier = Modifier
                        .size(36.dp)
                )
            }

            // Text
            Text(
                text = navItem.title,
                color = if (selected) blue3 else Color.Black,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
@Preview(showSystemUi = false, showBackground = true)
fun ProfileCardPreview() {
    ExerciseAppTheme {
        BottomNavIcon(AppView.ProfileScreen, true, {})
    }
}