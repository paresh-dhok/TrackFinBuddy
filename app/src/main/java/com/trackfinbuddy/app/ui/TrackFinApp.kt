package com.trackfinbuddy.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.trackfinbuddy.app.AppContainer
import com.trackfinbuddy.app.ui.navigation.TrackFinDestination
import com.trackfinbuddy.app.ui.navigation.bottomNavDestinations
import com.trackfinbuddy.app.ui.screens.AddExpenseScreen
import com.trackfinbuddy.app.ui.screens.AnalyticsScreen
import com.trackfinbuddy.app.ui.screens.FriendsScreen
import com.trackfinbuddy.app.ui.screens.HomeScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackFinApp() {
    val context = LocalContext.current
    val container = remember { AppContainer(context) }
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    LaunchedEffect(Unit) {
        container.repository.seedDefaultsIfEmpty()
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavDestinations.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = { navController.navigate(destination.route) },
                        icon = { androidx.compose.material3.Icon(destination.icon, contentDescription = null) },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = TrackFinDestination.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(TrackFinDestination.Home.route) {
                HomeScreen(repository = container.repository)
            }
            composable(TrackFinDestination.AddExpense.route) {
                AddExpenseScreen(repository = container.repository)
            }
            composable(TrackFinDestination.Friends.route) {
                FriendsScreen(repository = container.repository)
            }
            composable(TrackFinDestination.Analytics.route) {
                AnalyticsScreen(repository = container.repository)
            }
        }
    }
}
