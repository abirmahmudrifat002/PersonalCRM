package com.example.crmandroid

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TicketsScreen() {
    val tickets = listOf("T-1001  Login not working", "T-1002  Cannot make calls")
    Scaffold(topBar = { TopAppBar(title = { Text("Tickets") }) }) { padding ->
        LazyColumn(contentPadding = padding) {
            items(tickets) { Text(it, modifier = Modifier.padding(8.dp)) }
        }
    }
}

