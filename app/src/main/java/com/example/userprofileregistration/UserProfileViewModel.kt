package com.example.userprofileregistration

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class UserProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: UserProfileRepository
    val allProfiles: LiveData<List<UserProfile>>
    val profileCount: LiveData<Int>

    init {
        val userProfileDao = AppDatabase.getDatabase(application).userProfileDao()
        repository = UserProfileRepository(userProfileDao)
        allProfiles = repository.allProfiles
        profileCount = repository.profileCount
    }

    fun insert(userProfile: UserProfile) = viewModelScope.launch {
        repository.insert(userProfile)
    }

    fun update(userProfile: UserProfile) = viewModelScope.launch {
        repository.update(userProfile)
    }

    fun delete(userProfile: UserProfile) = viewModelScope.launch {
        repository.delete(userProfile)
    }
}