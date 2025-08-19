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
        NavHost(navController = navController, startDestination = "login") {
            composable("login") { /* TODO: LoginScreen() */ }
            composable("home") { /* TODO: HomeScreen() */ }
            composable("post_request") { /* TODO: PostRequestScreen() */ }
            composable("bids/{requestId}") { /* TODO: BidsScreen() */ }
            composable("chat/{threadId}") { /* TODO: ChatScreen() */ }
            composable("provider/{id}") { /* TODO: ProviderProfileScreen() */ }
            composable("dashboard") { /* TODO: DashboardScreen() */ }
            composable("map") { MapScreen() }
        }
    }
}

