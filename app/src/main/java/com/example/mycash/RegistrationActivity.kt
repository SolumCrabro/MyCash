package com.example.mycash

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mycash.databinding.ActivityCalendarBinding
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
        binding.creatingAnAccount.logoProfile.setOnClickListener {
            binding.apply {
                creatingAnAccount.root.visibility = View.GONE
                iconSelection.root.visibility = View.VISIBLE
                iconSelection.icon1.imageViewLogo.setImageResource(R.drawable.user_icon_2)
                iconSelection.icon2.imageViewLogo.setImageResource(R.drawable.user_icon_3)
                iconSelection.icon3.imageViewLogo.setImageResource(R.drawable.user_icon_4)
                iconSelection.icon4.imageViewLogo.setImageResource(R.drawable.user_icon_5)
                iconSelection.icon5.imageViewLogo.setImageResource(R.drawable.user_icon_6)
                iconSelection.icon6.imageViewLogo.setImageResource(R.drawable.user_icon_7)
                iconSelection.icon7.imageViewLogo.setImageResource(R.drawable.user_icon_1)

                selectingProfileIcon(this)
            }
        }

    }
}