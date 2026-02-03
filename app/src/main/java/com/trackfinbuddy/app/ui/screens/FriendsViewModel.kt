package com.trackfinbuddy.app.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trackfinbuddy.app.data.model.SplitExpenseEntity
import com.trackfinbuddy.app.data.repository.TrackFinRepository
import kotlinx.coroutines.launch

class FriendsViewModel(
    private val repository: TrackFinRepository
) : ViewModel() {
    val friends = repository.observeFriends()
    val pendingSplits = repository.observePendingSplits()

    fun addFriend(name: String) {
        viewModelScope.launch {
            repository.addFriend(name)
        }
    }

    fun settle(split: SplitExpenseEntity) {
        viewModelScope.launch {
            repository.markSplitSettled(split)
        }
    }
}
