package com.fixwale.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.fixwale.app.navigation.Routes

@Composable
fun HomeScreen(nav: NavHostController) {
    val categories = remember { sampleCategories }
    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = { nav.navigate(Routes.POST_REQUEST) }) { Text("Post Request") }
        }
    ) { padding ->
        LazyColumn(Modifier.padding(padding).padding(16.dp)) {
            items(categories.size) { idx ->
                val c = categories[idx]
                Card(Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text(c.name, style = MaterialTheme.typography.titleMedium)
                        Text(c.id, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

data class Category(val id: String, val name: String)

val sampleCategories = listOf(
    Category("plumbing", "Plumbing"),
    Category("electrical", "Electrical"),
    Category("ac_repair", "AC Repair"),
    Category("carpentry", "Carpentry")
)

@Composable
fun PostRequestScreen(nav: NavHostController) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var urgent by remember { mutableStateOf(false) }
    var categoryIndex by remember { mutableStateOf(0) }
    Column(Modifier.padding(16.dp)) {
        Text("Post a Service Request", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(checked = urgent, onCheckedChange = { urgent = it })
            Text("Mark as Urgent")
        }
        Spacer(Modifier.height(8.dp))
        ExposedDropdownMenuBox(expanded = false, onExpandedChange = {}) {
            OutlinedTextField(value = sampleCategories[categoryIndex].name, onValueChange = {}, readOnly = true, label = { Text("Category") })
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            // For MVP demo, skip upload and navigate to bids screen with a fake requestId
            nav.navigate("bids/demoRequestId")
        }, modifier = Modifier.fillMaxWidth()) { Text("Submit & Get Bids") }
    }
}

