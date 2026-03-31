package com.rakesh.upskillcompose.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.rakesh.upskillcompose.model.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM User")
    fun getUsers(): Flow<List<User>>

    @Delete
    suspend fun deleteUser(user: User)
}