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
    var user: User? = null

    private lateinit var refreshCash: RefreshCash
    var uppCash: UppCash? = null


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

        user = listManager.loadUser()
        if (user == null){val intent = android.content.Intent(this, RegistrationActivity::class.java)
            startActivity(intent)}

        try {  uppCash =
            listManager.loadUppCashs()
        } catch (e: Exception) {
            Toast.makeText(this, "uppCash не собрался", Toast.LENGTH_SHORT).show()
            uppCash =
               user?.let { UppCash(it.startSalary, it.monthIntToString(it.startMonth), it.startData.year) }
        }
        /*if (uppCash.summ == 0 && uppCash.month =="" && uppCash.year == 0) {
            user?.let { uppCash = UppCash(it.startSalary,it.monthIntToString(it.startMonth),it.startData.year) }
        }
        else
            Toast.makeText(this,"UppCash не собрался",Toast.LENGTH_SHORT).show()*/
        refreshCash = listManager.loadRefreshCash()
        if ((refreshCash.date.year ==0 && refreshCash.date.month == 0 && refreshCash.date.dayOfMonth == 0)&& refreshCash.month == "" && refreshCash.year == 0) {
            user?.let { refreshCash = RefreshCash(it.startData,it.monthIntToString(it.startMonth),it.startData.year) }
        }
        else
            Toast.makeText(this,"RefreshCash не собрался",Toast.LENGTH_SHORT).show()






       /* val dataUi = getNowDate()
        val startDataSalary = Data(2025, 9, 15) //Дата начала отсчета зарплаты

        val mouthSalary = 1300 //Месячная зарплата

        val checedSalary = ChekedSalaryTable(
            listCash,
            mouthSalary,
            startDataSalary,
            dataUi,
            this
        )
        checedSalary.checkingForTheCurrentMonth(binding)*/

        //binding.textViewMainProverka.text = "${startDataSalary.dayOfMonth}.${startDataSalary.month}.${startDataSalary.year}"
        user?.let { logic(listCash, it,refreshCash,uppCash!!,binding,this) }
        uppCash.let { binding.textViewMainProverka.text = "${uppCash?.summ.toString()}.${uppCash?.month.toString()}, ${uppCash?.year.toString()}"
        binding.addButton.setOnClickListener {
            listManager.saveCashs(listCash)
            val intent = android.content.Intent(this, AddActivity::class.java)
            startActivity(intent)
        }

        binding.spisokButton.setOnClickListener {
            listManager.saveCashs(listCash)
            val intent = android.content.Intent(this, SpisokActivity::class.java)
            intent.putExtra("dataVerification", refreshCash.date)
            startActivity(intent)
        }

        binding.probnyiButton.setOnClickListener {
            val intent = android.content.Intent(this, RegistrationActivity::class.java)
            startActivity(intent)
        }
    }

    fun getNowDate(): Data {
        val now = Date()
        val formatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
        val dateString = formatter.format(now)
        val parts = dateString.split(".")
        val day = parts[0].toInt()
        val month = parts[1].toInt()
        val year = parts[2].toInt()
        return Data(year, month, day)
    } //Определяет текущую дату

    fun remainingBebt(spisokCash: List<Cash>, mouthSalary: Int, startDataSalary: Data): Int {

        var summ = 0

        for (spis in spisokCash)
            summ += spis.sum

        var currentDate = startDataSalary.copy() // Создаем копию для изменения
        while (summ > mouthSalary) { //Пока общая сумма больше месячной зарплаты
            summ -= mouthSalary   //
            //Проверка на смену месяца
            currentDate = if (currentDate.month == 12) {
                Data(currentDate.year + 1, 1, currentDate.dayOfMonth)
            } else {
                Data(
                    currentDate.year,
                    currentDate.month + 1,
                    currentDate.dayOfMonth
                )

            }
            binding.tablMount.text = currentDate.whatMouth()
        }
        summ = mouthSalary - summ
        return summ
    }
}}



