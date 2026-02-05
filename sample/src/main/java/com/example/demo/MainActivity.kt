package com.example.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.demo.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MyApplicationApp()
            }
        }
    }
}

// ------------------------------------------------------------
// ENUM WITH ROUTES
// ------------------------------------------------------------
enum class AppDestinations(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    HOME("home", "Home", Icons.Default.Home),
    FAVORITES("favorites", "Favorites", Icons.Default.Favorite),
    PROFILE("profile", "Profile", Icons.Default.AccountBox),
}

// ------------------------------------------------------------
// MAIN APP
// ------------------------------------------------------------
@PreviewScreenSizes
@Composable
fun MyApplicationApp() {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach { destination ->
                item(
                    icon = { Icon(destination.icon, destination.label) },
                    label = { Text(destination.label) },
                    selected = currentRoute == destination.route,
                    onClick = {
                        navController.navigate(destination.route) {
                            launchSingleTop = true
                            restoreState = true
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                        }
                    }
                )
            }
        }
    ) {
        // Only one Scaffold in the whole UI — clean structure
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
        ) { innerPadding ->
            AppNavHost(navController = navController, Modifier.padding(innerPadding))
        }
    }
}

// ------------------------------------------------------------
// NAV HOST
// ------------------------------------------------------------
@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = AppDestinations.HOME.route,
        modifier = modifier
    ) {
        composable(AppDestinations.HOME.route) { HomeScreen() }
        composable(AppDestinations.FAVORITES.route) { FavoritesScreen() }
        composable(AppDestinations.PROFILE.route) { ProfileScreen() }
    }
}

// ------------------------------------------------------------
// SCREENS
// ------------------------------------------------------------
@Composable
fun HomeScreen() {
    Text("Welcome to Home Screen", modifier = Modifier.padding(24.dp))
}

@Composable
fun FavoritesScreen() {
    Text("Your Favorites Screen", modifier = Modifier.padding(24.dp))
}

@Composable
fun ProfileScreen() {
    Text("User Profile Screen", modifier = Modifier.padding(24.dp))
}
