package com.rakesh.upskillcompose.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.rakesh.upskillcompose.model.User
import kotlinx.coroutines.flow.Flow

@Composable
fun UserListWithFlow(userList: Flow<List<User>>, modifier: Modifier){
    val users by userList.collectAsState(initial = emptyList())
    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        items(users){user ->
            UserListItem(user)
        }
    }
}