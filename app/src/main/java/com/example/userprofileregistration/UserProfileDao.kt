package com.example.userprofileregistration

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface UserProfileDao {
    @Insert
    fun insert(userProfile: UserProfile)

    @Update
    fun update(userProfile: UserProfile)

    @Delete
    fun delete(userProfile: UserProfile)

    @Query("SELECT * FROM user_profiles ORDER BY id DESC")
    fun getAllProfiles(): LiveData<List<UserProfile>>

    @Query("SELECT COUNT(*) FROM user_profiles")
    fun getProfileCount(): LiveData<Int>
}