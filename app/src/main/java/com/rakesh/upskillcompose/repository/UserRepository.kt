package com.rakesh.upskillcompose.repository

import com.rakesh.upskillcompose.dao.UserDao
import com.rakesh.upskillcompose.model.User
import javax.inject.Inject

class UserRepository @Inject constructor(private val userDao: UserDao){
    val users = userDao.getUsers()

    suspend fun insertUser(user: User) {
        userDao.insertUser(user)
    }

    suspend fun deleteUser(user: User) {
        userDao.deleteUser(user)
    }
}