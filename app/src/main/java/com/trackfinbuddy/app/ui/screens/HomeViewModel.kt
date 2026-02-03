package com.trackfinbuddy.app.ui.screens

import androidx.lifecycle.ViewModel
import com.trackfinbuddy.app.data.repository.TrackFinRepository

class HomeViewModel(repository: TrackFinRepository) : ViewModel() {
    val expenses = repository.observeExpenses()
}
