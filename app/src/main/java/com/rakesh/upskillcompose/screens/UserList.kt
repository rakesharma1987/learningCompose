package com.rakesh.upskillcompose.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.rakesh.upskillcompose.model.User

@Composable
fun UserList(userList: List<User>, modifier: Modifier){
    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        items(userList){user ->
            UserListItem(user)
        }
    }
}