package com.example.userprofileregistration

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.userprofileregistration.databinding.ActivitySingleProfileBinding

class SingleProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySingleProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySingleProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val user = intent.getSerializableExtra("USER_PROFILE") as? UserProfile
        binding.user = user
    }
}