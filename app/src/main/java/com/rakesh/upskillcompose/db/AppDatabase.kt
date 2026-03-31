package com.rakesh.upskillcompose.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.rakesh.upskillcompose.dao.UserDao
import com.rakesh.upskillcompose.model.User

@Database(entities = [User::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun userDao(): UserDao
}