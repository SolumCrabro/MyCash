package com.example.mycash

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.startActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mycash.databinding.ActivityRegistrationBinding

class RegistrationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrationBinding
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

        binding.iconSelection.root.visibility = View.GONE
        binding.creatingAnAccountScroll.root.visibility = View.GONE
        binding.creatingAnAccount.logoProfile.setOnClickListener {
            selectingProfileIcon(this.binding)
        } //Выбор иконки профиля
        monthPickerReg(this.binding)
        binding.creatingAnAccount.selectedDataRegButton.setOnClickListener {
            showDatePicker(binding.creatingAnAccount.registrationDataTextView, this)
        } // Выбор даты
        binding.creatingAnAccount.registrationButton.setOnClickListener {
            val user = checkingRegistrationFields(this.binding)
            if (user != null) {
                saveToFile(this, user)
                toMainActivity()
            } else
                Toast.makeText(this, "Ошибка регистрации", Toast.LENGTH_SHORT).show()
        }

        binding.creatingAnAccount.registrationButton2.setOnClickListener {
            binding.creatingAnAccount.root.visibility = View.GONE
            binding.creatingAnAccountScroll.root.visibility = View.VISIBLE
            binding.creatingAnAccountScroll.logoProfile.setOnClickListener {
                selectingProfileIcon(this.binding)
            }

        }

    }

    private fun toMainActivity() {
        val intent = Intent(this, MainActivity::class.java).apply {}
        startActivity(intent)
    }
}



