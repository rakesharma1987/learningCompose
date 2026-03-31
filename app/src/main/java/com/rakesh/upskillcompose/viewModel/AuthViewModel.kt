package com.rakesh.upskillcompose.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.rakesh.upskillcompose.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(private val authRepository: AuthRepository) : ViewModel() {
    var loginState by mutableStateOf(false)
        private set

    fun register(email: String, password: String){
        authRepository.signUp(email, password)
    }

    fun logIn(email: String, password: String){
        loginState = authRepository.signIn(email, password)
    }

    fun isLoggedIn(): Boolean{
        return authRepository.isLoggedIn()
    }


}