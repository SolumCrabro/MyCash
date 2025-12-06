package com.example.mycash

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mycash.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var listManager: ListDataManager
    val listCash = mutableListOf<Cash>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        listManager = ListDataManager(this)
        val loadList = listManager.loadCashs()
        listCash.addAll(loadList) // список добавленных денег









        binding.addButton.setOnClickListener {
            val intent = android.content.Intent(this, AddActivity::class.java)
            startActivity(intent)
        }

        binding.spisokButton.setOnClickListener {
            val intent = android.content.Intent(this, SpisokActivity::class.java)
            startActivity(intent)
        }

        binding.probnyiButton.setOnClickListener {
            val intent = android.content.Intent(this, RegistrationActivity::class.java)
            startActivity(intent)
        }
    }




}

