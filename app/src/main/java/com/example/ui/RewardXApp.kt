package com.example.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.*
import com.example.viewmodel.RewardViewModel

@Composable
fun RewardXApp(viewModel: RewardViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavRoutes = listOf("home", "earn", "wallet", "profile")

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (currentRoute in bottomNavRoutes) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    tonalElevation = 0.dp
                ) {
                    val itemColors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.tertiary,
                        selectedTextColor = MaterialTheme.colorScheme.tertiary,
                        indicatorColor = MaterialTheme.colorScheme.secondary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                    )

                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
                        label = { Text("Home", fontWeight = FontWeight.Bold) },
                        selected = currentRoute == "home",
                        colors = itemColors,
                        onClick = {
                            if (currentRoute != "home") {
                                navController.navigate("home") {
                                    popUpTo("home") { inclusive = false }
                                    launchSingleTop = true
                                }
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.PlayCircle, contentDescription = "Earn") },
                        label = { Text("Earn", fontWeight = FontWeight.Bold) },
                        selected = currentRoute == "earn",
                        colors = itemColors,
                        onClick = {
                            if (currentRoute != "earn") {
                                navController.navigate("earn") {
                                    popUpTo("home")
                                    launchSingleTop = true
                                }
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.Wallet, contentDescription = "Wallet") },
                        label = { Text("Wallet", fontWeight = FontWeight.Bold) },
                        selected = currentRoute == "wallet",
                        colors = itemColors,
                        onClick = {
                            if (currentRoute != "wallet") {
                                navController.navigate("wallet") {
                                    popUpTo("home")
                                    launchSingleTop = true
                                }
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
                        label = { Text("Profile", fontWeight = FontWeight.Bold) },
                        selected = currentRoute == "profile",
                        colors = itemColors,
                        onClick = {
                            if (currentRoute != "profile") {
                                navController.navigate("profile") {
                                    popUpTo("home")
                                    launchSingleTop = true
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
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("splash") { SplashScreen(navController) }
            composable("home") { HomeScreen(navController, viewModel) }
            composable("earn") { EarnScreen(navController, viewModel) }
            composable("wallet") { WalletScreen(navController, viewModel) }
            composable("profile") { ProfileScreen(navController, viewModel) }
            
            // Earn sub-screens
            composable("spin") { SpinScreen(navController, viewModel) }
            composable("scratch") { ScratchScreen(navController, viewModel) }
            composable("watch_ads") { WatchAdsScreen(navController, viewModel) }
            composable("refer") { ReferScreen(navController, viewModel) }
            
            // Wallet sub-screens
            composable("withdraw") { WithdrawScreen(navController, viewModel) }
            composable("history") { HistoryScreen(navController, viewModel) }
        }
    }
}
