package com.rakesh.upskillcompose.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.rakesh.upskillcompose.screens.SignInScreen
import com.rakesh.upskillcompose.screens.SignUpScreen
import com.rakesh.upskillcompose.ui.theme.UpSkillComposeTheme
import com.rakesh.upskillcompose.viewModel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val authViewModel: AuthViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UpSkillComposeTheme {
                var showSignUp by remember { mutableStateOf(false) }
                if (authViewModel.isLoggedIn()){
                    LaunchedEffect(Unit) {
                        startActivity(Intent(this@MainActivity, FormActivity::class.java))
                        finish()
                    }
                }else{
                    if (showSignUp) {

                        SignUpScreen(
                            onNavigateToLoginScreen = {
                                showSignUp = false
                            }
                        )

                    } else {

                        SignInScreen(
                            onNavigateToSignUp = {
                                showSignUp = true
                            }
                            ,
                            onLoginSuccess = {
                                startActivity(
                                    Intent(this@MainActivity, FormActivity::class.java)
                                )
                            }
                        )

                    }
                }
            }
        }
    }
}