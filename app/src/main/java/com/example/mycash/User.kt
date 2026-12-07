package com.example.mycash

import android.graphics.drawable.Drawable
import android.os.Build
import androidx.annotation.RequiresApi
import java.io.Serializable
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Date
import java.util.Locale

data class User(
    //Регистационные данные
    val avatar: Int, // Аватарка
    val nameUser: String, // Имя пользователя
    val password: String, // Пароль пользователя
    var startPeriod: MonthAndYear, // Месяц и год с которого начинаеться учет
    val dataRegistration: Data, //Дата регистрации (текущая)
    var startSalary: Int, // Зарплата при регистрации
    var countSalaryChange: Int = 0,
    var countRevisions: Int = 0,


    val listCash: MutableList<Cash> = mutableListOf(), // Список внесенных средств

    val salaryChanges: MutableList<SalaryChange> = mutableListOf(), // Список Увеличение зарплаты

    val revisions: MutableList<Revision> = mutableListOf()  // Список Ревизия
) :
    Serializable {


    data class SalaryChange(   // Увеличение зарплаты
        val newSalary: Int,
        val periodSalaryChange: MonthAndYear,
        val data: Data,
    ) : Serializable

    data class MonthAndYear(  // Дата месяц и год
        val month: Int,
        val year: Int
    ) : Comparable<MonthAndYear>{


        fun getMonthsBetween(start: MonthAndYear, end: MonthAndYear): List<MonthAndYear> {

            require(start <= end) { "Начальная дата должна быть раньше или равна конечной" }

            val result = mutableListOf<MonthAndYear>()

            var current = start

            while (current <= end) {
                result.add(current)
                current = current.nextMonth()
            }

            return result
        }

         fun nextMonth(): MonthAndYear {
            return if (month == 12) MonthAndYear(1, year + 1)
            else MonthAndYear(month + 1, year)}

        fun whatMouth(): String {
            return when (month) {
                1 -> "Январь"
                2 -> "Февраль"
                3 -> "Март"
                4 -> "Апрель"
                5 -> "Май"
                6 -> "Июнь"
                7 -> "Июль"
                8 -> "Август"
                9 -> "Сентябрь"
                10 -> "Октябрь"
                11 -> "Ноябрь"
                12 -> "Декабрь"
                else -> "Ошибка"
            }
        } //Определяет месяц по номеру

        override fun compareTo(other: MonthAndYear): Int {  if (this.year != other.year) {
            return this.year - other.year
        }
            // Если годы равны, сравниваем месяцы
            return this.month - other.month
        }
    }

    data class Revision( // Ревизия зп
        val date: Data, // дата когда проведена ревизия
        val periodRevision: MonthAndYear, //месяц и год который закрыли в ходе сверки зп
    )

    data class Data(
        var year: Int,
        var month: Int,
        var dayOfMonth: Int
    ) : Serializable {


        fun monthsBetween(oneDate: MonthAndYear, secondDate: MonthAndYear): Int {
            val startYear = oneDate.year
            val startMonth = oneDate.month
            val endYear = secondDate.year
            val endMonth = secondDate.month

            // Вычисляем разницу в месяцах
            val yearDifference = endYear - startYear
            val monthDifference = endMonth - startMonth

            return yearDifference * 12 + monthDifference
        }

        @RequiresApi(Build.VERSION_CODES.O)
        fun getNowDate(): Data {
            val today = LocalDate.now()
            return Data(
                year = today.year,
                month = today.monthValue,  // 1–12 (январь–декабрь)
                dayOfMonth = today.dayOfMonth
            )
        }

        fun dataToString(): String {

            val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
            return dateFormat.format(Date(year - 1900, month - 1, dayOfMonth))

        }

        fun whatMouth(): String {
            return when (month) {
                1 -> "Январь"
                2 -> "Февраль"
                3 -> "Март"
                4 -> "Апрель"
                5 -> "Май"
                6 -> "Июнь"
                7 -> "Июль"
                8 -> "Август"
                9 -> "Сентябрь"
                10 -> "Октябрь"
                11 -> "Ноябрь"
                12 -> "Декабрь"
                else -> "Ошибка"
            }
        } //Определяет месяц по номеру

        fun textToData(text: String): Data {
            val data = text.split('.')
            val day = data[0].toInt()
            val month = data[1].toInt()
            val year = data[2].toInt()

            val result = Data(year, month, day)
            return result
        } // Преобразует текст в дату


    }

    data class Cash(
        val sum: Int,
        val card: Boolean,
        val data: Data
    ) : Serializable

    data class UppSalaryInfo(
        val salary: String,
        val month: String,
        val year: String,
        val data: String
    )
}
