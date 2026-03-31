package com.mankeluvsit.kaicodexui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mankeluvsit.codexui.ui.CodexServerManagementScreen
import com.mankeluvsit.codexui.ui.CodexServerViewModel
import com.mankeluvsit.kaicodexui.ui.screens.KaiHomeScreen
import com.mankeluvsit.kaicodexui.ui.theme.KaiCodexUiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KaiCodexUiTheme {
                KaiCodexUiApp()
            }
        }
    }
}

private data class Destination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun KaiCodexUiApp() {
    val navController = rememberNavController()
    val codexViewModel: CodexServerViewModel = viewModel()
    val codexState by codexViewModel.state.collectAsStateWithLifecycle()
    
    val destinations = listOf(
        Destination("kai_home", "Kai", Icons.Filled.Home, Icons.Outlined.Home),
        Destination("codex_server", "CodexUI", Icons.Filled.Settings, Icons.Outlined.Settings)
    )

    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            NavigationBar {
                destinations.forEach { destination ->
                    val isSelected = currentDestination?.hierarchy?.any { it.route == destination.route } == true
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) destination.selectedIcon else destination.unselectedIcon,
                                contentDescription = destination.label
                            )
                        },
                        label = { Text(destination.label) },
                        colors = NavigationBarItemDefaults.colors()
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "kai_home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("kai_home") {
                KaiHomeScreen(
                    codexState = codexState,
                    onOpenCodexUi = { navController.navigate("codex_server") },
                    onQuickStart = { codexViewModel.startServer() },
                    onQuickStop = { codexViewModel.stopServer() },
                    onHealthCheck = { codexViewModel.triggerOperation("Health Check") }
                )
            }
            composable("codex_server") {
                CodexServerManagementScreen(viewModel = codexViewModel)
            }
        }
    }
}
