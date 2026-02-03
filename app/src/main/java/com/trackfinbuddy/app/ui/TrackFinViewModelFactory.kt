package com.trackfinbuddy.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.trackfinbuddy.app.data.repository.TrackFinRepository
import com.trackfinbuddy.app.ui.screens.AddExpenseViewModel
import com.trackfinbuddy.app.ui.screens.AnalyticsViewModel
import com.trackfinbuddy.app.ui.screens.FriendsViewModel
import com.trackfinbuddy.app.ui.screens.HomeViewModel

class TrackFinViewModelFactory(
    private val repository: TrackFinRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> HomeViewModel(repository)
            modelClass.isAssignableFrom(AddExpenseViewModel::class.java) -> AddExpenseViewModel(repository)
            modelClass.isAssignableFrom(FriendsViewModel::class.java) -> FriendsViewModel(repository)
            modelClass.isAssignableFrom(AnalyticsViewModel::class.java) -> AnalyticsViewModel(repository)
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        } as T
    }
}
