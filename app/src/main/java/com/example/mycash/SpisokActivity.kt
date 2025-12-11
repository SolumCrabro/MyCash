package com.example.mycash

import android.os.Build
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mycash.databinding.ActivitySpisokBinding

class SpisokActivity : AppCompatActivity() {

    lateinit var binding: ActivitySpisokBinding
    private val spisokAdapter = SpisokAdapter()

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySpisokBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val user = loadFromFile(this)

        user?.listCash?.let { initRecyclerViewSpisok(it) }

        binding.profileIncludeSpisok.nameProfileTextView.text = user?.nameUser
        user?.let { binding.profileIncludeSpisok.logoProfileImageView.setImageResource(it.avatar) }




        binding.apply {
            fullCashTextView.text = user?.listCash?.sumOf { it.sum }.toString() + " $"
            dataVerificationTextView.text = if (user?.revisions.isNullOrEmpty()) {
                "Дата не указана"
            } else {
                "${user.revisions.last().date.dayOfMonth}.${user.revisions.last().date.month}.${user.revisions.last().date.year}"
            }
            mountSalaryTextView.text = if (user?.revisions.isNullOrEmpty())
                "Месяц не указан"
            else
                user.revisions.last().periodRevision.whatMouth()

        }


        /*binding.textViewSpisokProverka.text = listCash.size.toString()*/

        binding.homeButton.setOnClickListener {
            val intent = android.content.Intent(this, MainActivity::class.java)
            startActivity(intent)
        }


        binding.addButton.setOnClickListener {
            val intent = android.content.Intent(this, AddActivity::class.java)
            startActivity(intent)
        }


    }

    private fun initRecyclerViewSpisok(listCash: List<User.Cash>) {
        binding.apply {
            recyclerViewSpisok.layoutManager = LinearLayoutManager(this@SpisokActivity)
            recyclerViewSpisok.adapter = spisokAdapter
            spisokAdapter.listCash.addAll(listCash)
            spisokAdapter.notifyDataSetChanged()
            if (listCash.isNotEmpty()) {
                recyclerViewSpisok.scrollToPosition(listCash.size - 1) // Прокручиваем к последнему элементу
            }
        }
    }
}




