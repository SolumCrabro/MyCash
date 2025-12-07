package com.example.mycash

import android.content.Context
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
        val user: User? = loadUserFromJson("user")
        val cash = User.Cash(200,true, User.Data(2025,8,25))
        user?.listCash?.add(cash)

        user?.listCash?.let { initRecyclerViewSpisok(it) }




/*binding.apply {
    fullCashTextView.text = listCash.sumOf { it.sum }.toString() + " $"
    dataVerificationTextView.text = if (startDataSalary != null) {
        "${startDataSalary.dayOfMonth}.${startDataSalary.month}.${startDataSalary.year}"
    } else {
        "Дата не указана"
    }
mountSalaryTextView.text = startDataSalary?.whatMouth() ?: "Месяц не указан"

}*/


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
private fun initRecyclerViewSpisok(listCash: List<User.Cash> ) {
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




