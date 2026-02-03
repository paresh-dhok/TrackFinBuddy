package com.trackfinbuddy.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.trackfinbuddy.app.data.repository.TrackFinRepository
import com.trackfinbuddy.app.ui.TrackFinViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(repository: TrackFinRepository) {
    val viewModel: HomeViewModel = viewModel(factory = TrackFinViewModelFactory(repository))
    val expenses by viewModel.expenses.collectAsState(initial = emptyList())

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(title = { Text("TrackFinBuddy") })
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Today at a glance",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Log your daily expenses and keep tabs on shared dues.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
            item {
                Text(
                    text = "Recent expenses",
                    style = MaterialTheme.typography.titleSmall
                )
            }
            items(expenses.take(5)) { expense ->
                Card {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "₹${expense.amount}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = expense.note ?: "No note",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = expense.date.toString(),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}
