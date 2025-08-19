package com.fixwale.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fixwale.app.navigation.Routes
import com.fixwale.app.ui.screens.*
import com.fixwale.app.ui.screens.MapScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FixWaleApp() }
    }
}

@Composable
fun FixWaleApp() {
    val navController = rememberNavController()
    Surface(color = MaterialTheme.colorScheme.background) {
        NavHost(navController = navController, startDestination = Routes.LOGIN) {
            composable(Routes.LOGIN) { LoginScreen(navController) }
            composable(Routes.ONBOARD) { OnboardingScreen(navController) }
            composable(Routes.HOME) { HomeScreen(navController) }
            composable(Routes.POST_REQUEST) { PostRequestScreen(navController) }
            composable(Routes.BIDS) { backStack -> BidsScreen(navController, backStack.arguments?.getString("requestId") ?: "") }
            composable(Routes.CHAT) { backStack -> ChatScreen(navController, backStack.arguments?.getString("threadId") ?: "") }
            composable(Routes.PROVIDER_PROFILE) { backStack -> ProviderProfileScreen(navController, backStack.arguments?.getString("id") ?: "") }
            composable(Routes.DASHBOARD) { DashboardScreen(navController) }
            composable(Routes.MAP) { MapScreen() }
        }
    }
}

