package com.trackfinbuddy.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector

sealed class TrackFinDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    data object Home : TrackFinDestination("home", "Home", Icons.Filled.Home)
    data object AddExpense : TrackFinDestination("add_expense", "Add", Icons.Filled.AddCircle)
    data object Friends : TrackFinDestination("friends", "Friends", Icons.Filled.Group)
    data object Analytics : TrackFinDestination("analytics", "Insights", Icons.Filled.BarChart)
}

val bottomNavDestinations = listOf(
    TrackFinDestination.Home,
    TrackFinDestination.AddExpense,
    TrackFinDestination.Friends,
    TrackFinDestination.Analytics
)
