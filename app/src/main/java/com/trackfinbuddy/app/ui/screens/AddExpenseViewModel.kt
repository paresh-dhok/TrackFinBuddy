package com.trackfinbuddy.app.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trackfinbuddy.app.data.model.ExpenseEntity
import com.trackfinbuddy.app.data.model.SplitExpenseEntity
import com.trackfinbuddy.app.data.repository.TrackFinRepository
import kotlinx.coroutines.launch

class AddExpenseViewModel(
    private val repository: TrackFinRepository
) : ViewModel() {
    val categories = repository.observeCategories()
    val paymentSources = repository.observePaymentSources()

    fun addExpense(expense: ExpenseEntity, splits: List<SplitExpenseEntity>) {
        viewModelScope.launch {
            repository.addExpense(expense, splits)
        }
    }
}
