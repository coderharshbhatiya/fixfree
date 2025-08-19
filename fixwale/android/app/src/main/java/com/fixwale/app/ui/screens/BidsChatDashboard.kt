package com.fixwale.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun BidsScreen(nav: NavHostController, requestId: String) {
    val bids = remember { listOf(
        FakeBid("p1", 499.0, "Can do in 2 hours"),
        FakeBid("p2", 450.0, "Available now"),
        FakeBid("p3", 550.0, "Includes materials")
    ) }
    Column(Modifier.padding(16.dp)) {
        Text("Bids for $requestId", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        LazyColumn {
            items(bids.size) { idx ->
                val b = bids[idx]
                Card(Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("₹${b.amount}", style = MaterialTheme.typography.titleMedium)
                        Text(b.message)
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { /* View provider */ }) { Text("View Provider") }
                            Button(onClick = { /* Award */ nav.navigate("chat/${b.providerId}") }) { Text("Award & Chat") }
                        }
                    }
                }
            }
        }
    }
}

data class FakeBid(val providerId: String, val amount: Double, val message: String)

@Composable
fun ChatScreen(nav: NavHostController, threadId: String) {
    var input by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(8.dp)) {
        Text("Chat with $threadId", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        LazyColumn(Modifier.weight(1f)) { }
        OutlinedTextField(value = input, onValueChange = { input = it }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(6.dp))
        Button(onClick = { input = "" }, modifier = Modifier.align(androidx.compose.ui.Alignment.End)) { Text("Send") }
    }
}

@Composable
fun ProviderProfileScreen(nav: NavHostController, id: String) {
    Column(Modifier.padding(16.dp)) {
        Text("Provider $id", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        Text("Badges: ✅ Verified, ⭐ Top Rated")
        Spacer(Modifier.height(8.dp))
        Text("Portfolio: coming soon")
    }
}

@Composable
fun DashboardScreen(nav: NavHostController) {
    Column(Modifier.padding(16.dp)) {
        Text("Dashboard", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        Text("Your bookings, requests, reviews appear here.")
    }
}

