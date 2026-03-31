package com.rakesh.upskillcompose.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import com.rakesh.upskillcompose.R
import com.rakesh.upskillcompose.screens.UserListWithFlow
import com.rakesh.upskillcompose.ui.theme.UpSkillComposeTheme
import com.rakesh.upskillcompose.viewModel.UserViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
@Suppress("DEPRECATION")
class UserListActivity : ComponentActivity() {
    private val userViewModel: UserViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Receive list from intent
//        val json = intent.getStringExtra("userList")
//        val type = object : TypeToken<List<User>>() {}.type
//        val userList: List<User> = Gson().fromJson(json, type)

        val userList = userViewModel.userList

        setContent {
            UpSkillComposeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize().background(colorResource(R.color.light_black)),
                    topBar = {
                        TopAppBar(
                            title = {
                                Text("User List", color = Color.White)
                            }
                        )
                    }

                ) { innerPadding ->
//                    UserList(userList, modifier = Modifier.padding(innerPadding))
                    UserListWithFlow(userList, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}