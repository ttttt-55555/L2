package com.example.userprofileregistration

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.userprofileregistration.databinding.ActivityAddProfileBinding
import java.util.*

class AddProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddProfileBinding
    private val viewModel: UserProfileViewModel by viewModels()
    private var editingProfile: UserProfile? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        editingProfile = intent.getSerializableExtra("USER_PROFILE") as? UserProfile
        if (editingProfile != null) {
            binding.etName.setText(editingProfile?.name)
            binding.etEmail.setText(editingProfile?.email)
            binding.etDob.setText(editingProfile?.dob)
            binding.etDistrict.setText(editingProfile?.district)
            binding.etMobile.setText(editingProfile?.mobile)
            binding.btnSave.text = "Update Profile"
        }

        binding.etDob.setOnClickListener {
            showDatePicker()
        }

        binding.btnSave.setOnClickListener {
            saveProfile()
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
            binding.etDob.setText("$selectedDay/${selectedMonth + 1}/$selectedYear")
        }, year, month, day).show()
    }

    private fun saveProfile() {
        val name = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val dob = binding.etDob.text.toString().trim()
        val district = binding.etDistrict.text.toString().trim()
        val mobile = binding.etMobile.text.toString().trim()

        if (name.isEmpty() || email.isEmpty() || dob.isEmpty() || district.isEmpty() || mobile.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val profile = UserProfile(
            id = editingProfile?.id ?: 0,
            name = name,
            email = email,
            dob = dob,
            district = district,
            mobile = mobile
        )

        if (editingProfile == null) {
            viewModel.insert(profile)
            Toast.makeText(this, "Profile Saved", Toast.LENGTH_SHORT).show()
        } else {
            viewModel.update(profile)
            Toast.makeText(this, "Profile Updated", Toast.LENGTH_SHORT).show()
        }
        finish()
    }
}