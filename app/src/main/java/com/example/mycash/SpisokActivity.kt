package com.example.mycash

import android.os.Build
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mycash.databinding.ActivitySpisokBinding

class SpisokActivity : AppCompatActivity() {

    lateinit var binding: ActivitySpisokBinding
    private val spisokAdapter = SpisokAdapter()
    private lateinit var listManager :ListDataManager
    val  listCash = mutableListOf<Cash>()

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
        listManager = ListDataManager (this)
        val loadList = listManager.loadCashs()
        listCash.addAll(loadList)
        initRecyclerViewSpisok()
val startDataSalary: Data? = intent.getParcelableExtra("dataVerification",Data::class.java)



binding.apply {
    fullCashTextView.text = listCash.sumOf { it.sum }.toString() + " $"
    dataVerificationTextView.text = if (startDataSalary != null) {
        "${startDataSalary.dayOfMonth}.${startDataSalary.month}.${startDataSalary.year}"
    } else {
        "Дата не указана"
    }
mountSalaryTextView.text = startDataSalary?.whatMouth() ?: "Месяц не указан"

}


binding.textViewSpisokProverka.text = listCash.size.toString()

        binding.homeButton.setOnClickListener {
            listManager.saveCashs(listCash)
            val intent = android.content.Intent(this, MainActivity::class.java)
            startActivity(intent)
        }


        binding.addButton.setOnClickListener {
            listManager.saveCashs(listCash)
            val intent = android.content.Intent(this, AddActivity::class.java)
            startActivity(intent)
        }


    }
private fun initRecyclerViewSpisok() {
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




