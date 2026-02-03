package com.trackfinbuddy.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.trackfinbuddy.app.data.model.ExpenseEntity
import com.trackfinbuddy.app.data.repository.TrackFinRepository
import com.trackfinbuddy.app.ui.TrackFinViewModelFactory
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(repository: TrackFinRepository) {
    val viewModel: AddExpenseViewModel = viewModel(factory = TrackFinViewModelFactory(repository))
    val categories by viewModel.categories.collectAsState(initial = emptyList())
    val sources by viewModel.paymentSources.collectAsState(initial = emptyList())

    var amount by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }

    Column {
        TopAppBar(title = { Text("Add Expense") })
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Text("Category: ${categories.firstOrNull()?.name ?: "Add a category"}")
            }
            item {
                Text("Payment source: ${sources.firstOrNull()?.name ?: "Add a payment source"}")
            }
            item {
                Text("Date: ${LocalDate.now()}")
            }
            item {
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Note (optional)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {
                        val value = amount.toDoubleOrNull() ?: return@Button
                        val categoryId = categories.firstOrNull()?.id ?: return@Button
                        val sourceId = sources.firstOrNull()?.id ?: return@Button
                        viewModel.addExpense(
                            ExpenseEntity(
                                amount = value,
                                categoryId = categoryId,
                                paymentSourceId = sourceId,
                                date = LocalDate.now(),
                                note = note.ifBlank { null }
                            ),
                            splits = emptyList()
                        )
                        amount = ""
                        note = ""
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save Expense")
                }
            }
        }
    }
}
