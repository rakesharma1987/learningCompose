package com.rakesh.upskillcompose.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    var imageUri: String,
    var userName: String,
    var mobileNo: String,
    var email: String,
    var dob: String,
    var gender: String,
    var skills: String,
    var qualification: String
)