package com.example.cafefinder.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cafefinder.presentation.ui.DetailScreen
import com.example.cafefinder.presentation.ui.ListScreen
import com.example.cafefinder.presentation.ui.MapScreen
import com.example.cafefinder.presentation.ui.WorkLogScreen
import com.example.cafefinder.presentation.viewmodel.CafeViewModel

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Map     : Screen("map",     "Map",     Icons.Filled.Map)
    object List    : Screen("list",    "List",    Icons.Filled.List)
    object WorkLog : Screen("worklog", "Log",     Icons.Filled.AccessTime)
    object Profile : Screen("profile", "Profile", Icons.Filled.Person)
}

private val bottomScreens = listOf(Screen.Map, Screen.List, Screen.WorkLog, Screen.Profile)

@Composable
fun CafeNavGraph(navController: NavHostController = rememberNavController()) {
    val viewModel: CafeViewModel = viewModel()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDest = navBackStackEntry?.destination

    val showBottomBar = bottomScreens.any { it.route == currentDest?.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomScreens.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.label) },
                            label = { Text(screen.label) },
                            selected = currentDest?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Map.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Map.route) {
                MapScreen(viewModel = viewModel, onCafeClick = { id ->
                    navController.navigate("detail/$id")
                })
            }
            composable(Screen.List.route) {
                ListScreen(viewModel = viewModel, onCafeClick = { id ->
                    navController.navigate("detail/$id")
                })
            }
            composable(
                route = "detail/{cafeId}",
                arguments = listOf(navArgument("cafeId") { type = NavType.IntType })
            ) { backStackEntry ->
                val cafeId = backStackEntry.arguments?.getInt("cafeId") ?: return@composable
                DetailScreen(cafeId = cafeId, viewModel = viewModel, onBack = { navController.popBackStack() })
            }
            composable(Screen.WorkLog.route) {
                WorkLogScreen(viewModel = viewModel)
            }
            composable(Screen.Profile.route) {
                ProfilePlaceholder()
            }
        }
    }
}

@Composable
fun ProfilePlaceholder() {
    androidx.compose.foundation.layout.Box(
        modifier = androidx.compose.ui.Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text("Profile — coming soon")
    }
}