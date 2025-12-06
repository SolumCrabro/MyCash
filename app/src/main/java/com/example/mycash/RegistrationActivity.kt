package com.example.mycash

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mycash.databinding.ActivityRegistrationBinding

class RegistrationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrationBinding
    private lateinit var listManager: ListDataManager
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
listManager = ListDataManager(this)
            binding.iconSelection.root.visibility = View.GONE
            binding.creatingAnAccount.logoProfile.setOnClickListener {
                selectingProfileIcon(this.binding)
            } //Выбор иконки профиля
        monthPickerReg(this.binding)
            binding.creatingAnAccount.selectedDataRegButton.setOnClickListener {
                showDatePicker(binding.creatingAnAccount.registrationDataTextView, this)
            } // Выбор даты




    }
    private fun toMainActivity(user: User) {
        listManager.saveUser(user)
        val intent = Intent(this, MainActivity::class.java).apply {
           // putExtra("USER", user)
        }
        startActivity(intent)
    }



}