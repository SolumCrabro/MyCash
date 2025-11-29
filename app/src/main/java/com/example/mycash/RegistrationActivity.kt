package com.example.mycash

import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.*
import com.example.mycash.databinding.ActivityCalendarBinding
import com.example.mycash.databinding.ActivityRegistrationBinding
import java.util.Calendar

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
            binding.creatingAnAccount.selectedDataRegButton.setOnClickListener {
                showDatePicker(binding.creatingAnAccount.registrationDataTextView, this)
            } // Выбор даты
            binding.creatingAnAccount.registrationButton.setOnClickListener {
                try {
                    var user: User? = checkingRegistrationFields(this.binding)

                         if (user!= null){
                             listManager.saveUser(user)
                            toMainActivity(user)
                         }
                         else
                             Toast.makeText(this,"Экземпляр класса не создан", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this,"$e", Toast.LENGTH_SHORT).show()
                }


            }





    }
    private fun toMainActivity(user: User) {
        listManager.saveUser(user)
        val intent = Intent(this, MainActivity::class.java).apply {
            putExtra("USER",user)
        }
        startActivity(intent)
    }



}