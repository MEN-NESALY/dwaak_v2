package com.dwaak.app.data.repository

import com.dwaak.app.data.local.dao.UserProfileDao
import com.dwaak.app.data.local.entity.UserProfileEntity
import com.dwaak.app.data.local.toDomain
import com.dwaak.app.domain.model.UserProfile
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val userProfileDao: UserProfileDao,
    private val gson: Gson
) {
    fun getProfile(): Flow<UserProfile?> {
        return userProfileDao.getProfile().map { it?.toDomain() }
    }

    suspend fun saveProfile(profile: UserProfile) {
        userProfileDao.saveProfile(
            UserProfileEntity(
                id = 1,
                name = profile.name,
                age = profile.age,
                gender = profile.gender.name,
                pregnancyStatus = profile.pregnancyStatus?.name,
                diseases = gson.toJson(profile.diseases),
                allergies = gson.toJson(profile.allergies),
                currentMedications = gson.toJson(profile.currentMedications),
                createdAt = profile.createdAt
            )
        )
    }

    suspend fun clearProfile() {
        userProfileDao.clear()
    }
}
