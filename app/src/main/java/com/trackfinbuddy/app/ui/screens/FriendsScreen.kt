package com.trackfinbuddy.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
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
import com.trackfinbuddy.app.data.model.SplitDirection
import com.trackfinbuddy.app.data.repository.TrackFinRepository
import com.trackfinbuddy.app.ui.TrackFinViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FriendsScreen(repository: TrackFinRepository) {
    val viewModel: FriendsViewModel = viewModel(factory = TrackFinViewModelFactory(repository))
    val friends by viewModel.friends.collectAsState(initial = emptyList())
    val pendingSplits by viewModel.pendingSplits.collectAsState(initial = emptyList())
    var newFriendName by remember { mutableStateOf("") }

    val youWillReceive = pendingSplits
        .filter { it.direction == SplitDirection.FRIEND_OWES_USER }
        .sumOf { it.amount }
    val youOwe = pendingSplits
        .filter { it.direction == SplitDirection.USER_OWES_FRIEND }
        .sumOf { it.amount }

    Column {
        TopAppBar(title = { Text("Friends & Splits") })
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Summary",
                    style = MaterialTheme.typography.titleMedium
                )
                Text("You will receive ₹${"%.2f".format(youWillReceive)}")
                Text("You owe ₹${"%.2f".format(youOwe)}")
            }
            item {
                OutlinedTextField(
                    value = newFriendName,
                    onValueChange = { newFriendName = it },
                    label = { Text("Add friend") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = {
                        if (newFriendName.isBlank()) return@Button
                        viewModel.addFriend(newFriendName)
                        newFriendName = ""
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save Friend")
                }
            }
            item {
                Text(
                    text = "Friend list",
                    style = MaterialTheme.typography.titleSmall
                )
            }
            items(friends) { friend ->
                Text(text = friend.name)
            }
        }
    }
}
