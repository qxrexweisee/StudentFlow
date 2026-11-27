
package com.studentflow.app.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.studentflow.app.ui.theme.Primary
import com.studentflow.app.ui.theme.SecondaryText

@Composable
fun BottomNavigation(
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {

    Surface(
        color = Color.White,
        shadowElevation = 8.dp
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(vertical = 13.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            NavigationItem(
                icon = "⌂",
                label = "Главная",
                selectedTab = selectedTab,
                onTabSelected = onTabSelected
            )

            NavigationItem(
                icon = "▤",
                label = "Задачи",
                selectedTab = selectedTab,
                onTabSelected = onTabSelected
            )

            NavigationItem(
                icon = "▦",
                label = "Календарь",
                selectedTab = selectedTab,
                onTabSelected = onTabSelected
            )

            NavigationItem(
                icon = "●",
                label = "Профиль",
                selectedTab = selectedTab,
                onTabSelected = onTabSelected
            )
        }
    }
}

@Composable
fun NavigationItem(
    icon: String,
    label: String,
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {

    val selected = selectedTab == label

    Column(
        modifier = Modifier
            .clickable {
                onTabSelected(label)
            }
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = icon,
            color = if (selected) Primary else SecondaryText,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = label,
            color = if (selected) Primary else SecondaryText,
            fontSize = 10.sp,
            fontWeight = if (selected)
                FontWeight.Bold
            else
                FontWeight.Normal
        )
    }
}
