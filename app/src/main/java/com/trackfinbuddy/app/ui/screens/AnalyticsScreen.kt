package com.trackfinbuddy.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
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
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(repository: TrackFinRepository) {
    val viewModel: AnalyticsViewModel = viewModel(factory = TrackFinViewModelFactory(repository))
    val expenses by viewModel.expenses.collectAsState(initial = emptyList())
    val monthTotal = expenses.filter { it.date.month == LocalDate.now().month }.sumOf { it.amount }

    Column {
        TopAppBar(title = { Text("Insights") })
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Monthly summary",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "This month: ₹${"%.2f".format(monthTotal)}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
            item {
                Text(
                    text = "Category breakdown (coming next)",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
