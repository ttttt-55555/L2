package com.example.userprofileregistration

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.userprofileregistration.databinding.ActivityProfileListBinding

class ProfileListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileListBinding
    private val viewModel: UserProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = ProfileAdapter(
            onItemClick = { user ->
                val intent = Intent(this, SingleProfileActivity::class.java)
                intent.putExtra("USER_PROFILE", user)
                startActivity(intent)
            },
            onEditClick = { user ->
                val intent = Intent(this, AddProfileActivity::class.java)
                intent.putExtra("USER_PROFILE", user)
                startActivity(intent)
            },
            onDeleteClick = { user ->
                viewModel.delete(user)
            }
        )

        binding.rvProfiles.layoutManager = LinearLayoutManager(this)
        binding.rvProfiles.adapter = adapter

        viewModel.allProfiles.observe(this) { profiles ->
            adapter.submitList(profiles)
        }

        viewModel.profileCount.observe(this) { count ->
            binding.tvTotalProfiles.text = "Total Profiles: $count"
        }

        binding.fabAddProfile.setOnClickListener {
            startActivity(Intent(this, AddProfileActivity::class.java))
        }
    }
}