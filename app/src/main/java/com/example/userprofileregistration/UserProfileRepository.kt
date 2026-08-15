package com.example.userprofileregistration

import androidx.lifecycle.LiveData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserProfileRepository(private val userProfileDao: UserProfileDao) {
    val allProfiles: LiveData<List<UserProfile>> = userProfileDao.getAllProfiles()
    val profileCount: LiveData<Int> = userProfileDao.getProfileCount()

    suspend fun insert(userProfile: UserProfile) = withContext(Dispatchers.IO) {
        userProfileDao.insert(userProfile)
    }

    suspend fun update(userProfile: UserProfile) = withContext(Dispatchers.IO) {
        userProfileDao.update(userProfile)
    }

    suspend fun delete(userProfile: UserProfile) = withContext(Dispatchers.IO) {
        userProfileDao.delete(userProfile)
    }
}