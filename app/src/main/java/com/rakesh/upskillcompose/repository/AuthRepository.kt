package com.rakesh.upskillcompose.repository

import android.content.SharedPreferences
import com.rakesh.upskillcompose.utility.AppConstant
import javax.inject.Inject


class AuthRepository @Inject constructor(private val prefs: SharedPreferences){
    fun signUp(email: String, password: String) {
        prefs.edit()
            .putString(AppConstant.email, email)
            .putString(AppConstant.password, password)
            .apply()
    }

    fun signIn(email: String, password: String): Boolean{
        val savedEmail = prefs.getString(AppConstant.email, "")
        val savedPassword = prefs.getString(AppConstant.password, "")
        return savedEmail == email && savedPassword == password
    }

    fun isLoggedIn(): Boolean{
        return prefs.getString(AppConstant.email, "")?.isNotEmpty() == true
    }

}