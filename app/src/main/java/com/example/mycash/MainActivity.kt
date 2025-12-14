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
        val user = loadFromFile(this)
        if (user == null) {
            // Переходим на экран регистрации
            startActivity(Intent(this, RegistrationActivity::class.java))
        }
        binding.profileIncludeMain.nameProfileTextView.text = user?.nameUser
        user?.let { binding.profileIncludeMain.logoProfileImageView.setImageResource(it.avatar) }
        val dataUi = getNowDateAsUserData()

        binding.apply {
            if (user != null) {
                populateTable(user)
            }


        }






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
    // Функция для получения зарплаты на конкретный месяц
    private fun getSalaryForMonth(user: User, targetMonth: User.MonthAndYear): Int {
        // Начинаем с базовой зарплаты
        var currentSalary = user.startSalary

        // Фильтруем повышения зарплаты, которые действуют до целевого месяца
        val applicableSalaryChanges = user.salaryChanges.filter { salaryChange ->
            val changeMonth = salaryChange.periodSalaryChange
            // Повышение действует если месяц/год изменения <= целевого месяца
            changeMonth.year < targetMonth.year ||
                    (changeMonth.year == targetMonth.year && changeMonth.month <= targetMonth.month)
        }

        // Если есть повышения, берем последнее (самое актуальное)
        applicableSalaryChanges.maxByOrNull {
            it.periodSalaryChange.year * 12 + it.periodSalaryChange.month
        }?.let { latestChange ->
            currentSalary = latestChange.newSalary
        }

        return currentSalary
    }

    // Функция для получения остатка на конкретный месяц
    private fun getBalanceForMonth(user: User, targetMonth: User.MonthAndYear): Int {
        // ВАЖНО: Проверяем, что targetMonth не раньше startPeriod
        if (targetMonth < user.startPeriod) {
            return 0
        }

        // Получаем список всех месяцев от startPeriod до targetMonth
        val allMonths = user.startPeriod.getMonthsBetween(user.startPeriod, targetMonth)

        // 1. Суммируем все поступления до targetMonth включительно
        val cashUntilMonth = user.listCash.filter { cash ->
            val cashMonth = User.MonthAndYear(cash.data.month, cash.data.year)
            cashMonth <= targetMonth
        }
        val totalIncome = cashUntilMonth.sumOf { it.sum }

        // 2. Вычисляем общую сумму зарплат за все месяцы
        var totalSalary = 0
        for (month in allMonths) {
            totalSalary += getSalaryForMonth(user, month)
        }

        // 3. Остаток = общий доход - общие зарплаты
        return totalIncome - totalSalary
    }

    // Функция для получения иконки проверки
    private fun getCheckIcon(balance: Int, salary: Int): String {
        return if (balance >= salary) "✓" else "✗"
    }

    // Функция для получения месяца со сдвигом
    private fun getMonthWithOffset(currentDate: User.Data, offset: Int): User.MonthAndYear {
        var targetMonth = currentDate.month - offset
        var targetYear = currentDate.year

        while (targetMonth < 1) {
            targetMonth += 12
            targetYear -= 1
        }

        return User.MonthAndYear(targetMonth, targetYear)
    }

    // Основная функция для заполнения таблицы
    private fun populateTable(user: User) {
        val currentDate = getNowDate()

        // Массив сдвигов: 0 - текущий, 1 - предыдущий, и т.д.
        val offsets = listOf(0, 1, 2, 3)

        offsets.forEachIndexed { index, offset ->
            val targetMonth = getMonthWithOffset(currentDate, offset)

            val salary = getSalaryForMonth(user, targetMonth)
            val balance = getBalanceForMonth(user, targetMonth)
            val checkIcon = getCheckIcon(balance, salary)
            val monthName = targetMonth.whatMouth()

            when (index) {
                0 -> { // Текущий месяц
                    binding.tablMount.text = monthName
                    binding.tablZarplata.text = salary.toString()
                    binding.tablOstatok.text = balance.toString()
                    binding.tablCheked.text = checkIcon
                }
                1 -> { // -1 месяц
                    binding.tablMountMinus1.text = monthName
                    binding.tablZarplataMinus1.text = salary.toString()
                    binding.tablOstatokMinus1.text = balance.toString()
                    binding.tablChekedMinus1.text = checkIcon
                }
                2 -> { // -2 месяца
                    binding.tablMountMinus2.text = monthName
                    binding.tablZarplataMinus2.text = salary.toString()
                    binding.tablOstatokMinus2.text = balance.toString()
                    binding.tablChekedMinus2.text = checkIcon
                }
                3 -> { // -3 месяца
                    binding.tablMountMinus3.text = monthName
                    binding.tablZarplataMinus3.text = salary.toString()
                    binding.tablOstatokMinus3.text = balance.toString()
                    binding.tablChekedMinus3.text = checkIcon
                }
            }
        }
    }

}

