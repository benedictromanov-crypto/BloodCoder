package com.example.bloodcoder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.bloodcoder.ui.*
import com.example.bloodcoder.ui.theme.BloodCoderTheme

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Dashboard : Screen("dashboard", "Home", Icons.Default.Home)
    object Guide : Screen("guide", "GitHub Guide", Icons.Default.MenuBook)
    object Coder : Screen("coder", "Coder", Icons.Default.Calculate)
    object Inventory : Screen("inventory", "Inventory", Icons.Default.Opacity)
    object Donors : Screen("donors", "Donors", Icons.Default.People)
    object Requests : Screen("requests", "Requests", Icons.Default.Warning)
}

class MainActivity : ComponentActivity() {
    private val viewModel: BloodViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BloodCoderTheme {
                val navController = rememberNavController()
                val items = listOf(
                    Screen.Dashboard,
                    Screen.Guide,
                    Screen.Coder,
                    Screen.Inventory,
                    Screen.Donors,
                    Screen.Requests
                )

                val inventory by viewModel.inventory.collectAsState()
                val donors by viewModel.donors.collectAsState()
                val requests by viewModel.requests.collectAsState()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            val navBackStackEntry by navController.currentBackStackEntryAsState()
                            val currentRoute = navBackStackEntry?.destination?.route

                            items.forEach { screen ->
                                NavigationBarItem(
                                    icon = { Icon(screen.icon, contentDescription = screen.title) },
                                    label = { Text(screen.title) },
                                    selected = currentRoute == screen.route,
                                    onClick = {
                                        if (currentRoute != screen.route) {
                                            navController.navigate(screen.route) {
                                                popUpTo(navController.graph.findStartDestination().id) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Dashboard.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Dashboard.route) {
                            DashboardScreen(
                                inventory = inventory,
                                requests = requests,
                                donorCount = donors.size,
                                onNavigateToRequests = { navController.navigate(Screen.Requests.route) },
                                onNavigateToInventory = { navController.navigate(Screen.Inventory.route) }
                            )
                        }
                        composable(Screen.Guide.route) {
                            MobileGuideScreen()
                        }
                        composable(Screen.Coder.route) {
                            CoderScreen()
                        }
                        composable(Screen.Inventory.route) {
                            InventoryScreen(
                                inventory = inventory,
                                onAddInventoryItem = { viewModel.addInventoryItem(it) }
                            )
                        }
                        composable(Screen.Donors.route) {
                            DonorsScreen(
                                donors = donors,
                                onAddDonor = { viewModel.addDonor(it) }
                            )
                        }
                        composable(Screen.Requests.route) {
                            RequestsScreen(
                                requests = requests,
                                onAddRequest = { viewModel.addRequest(it) },
                                onToggleFulfilled = { viewModel.toggleRequestFulfilled(it) }
                            )
                        }
                    }
                }
            }
        }
    }
}
