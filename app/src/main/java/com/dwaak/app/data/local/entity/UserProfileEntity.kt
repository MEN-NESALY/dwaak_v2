package com.dwaak.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val age: Int,
    val gender: String,
    val pregnancyStatus: String?,
    val diseases: String,
    val allergies: String,
    val currentMedications: String,
    val createdAt: Long
)
