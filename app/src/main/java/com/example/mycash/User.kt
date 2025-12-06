package com.example.mycash

import android.os.Build
import androidx.annotation.RequiresApi
import java.io.Serializable
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Date
import java.util.Locale

data class User(
    val listCash: List<Cash>,
    val nameUser: String,
    val password: String,
    val avatar: Int,
    val listdataCash: List<DataCash>
) :
    Serializable {
    class DataCash(val data: Data, val startData: MonthAndYear, val salary: Int) {

        val endData: MonthAndYear // всегда при обращении получает текуцую дату
            @RequiresApi(Build.VERSION_CODES.O)
            get() = MonthAndYear(
                month = LocalDate.now().monthValue,
                year = LocalDate.now().year
            )

        @RequiresApi(Build.VERSION_CODES.O)
        val periodMonth: Int = endData.month - startData.month // Период месяцев

        val listCashPeriod = mutableListOf<Cash>()


        fun fillList(listCash: List<Cash>){
            var index = 0
            while ((listCash[index].data.month >= startData.month && listCash[index].data.year >= startData.year)&&(listCash[index].data.month <= endData.month && listCash[index].data.year <= endData.year)){
                listCashPeriod.add(listCash[index])
                index ++
            }
        } //добовляет в listCashPeriod все поступления между startData и endData
    }

    class MonthAndYear(val month: Int, val year: Int) {

    }

    data class Data (
        var year: Int,
        var month: Int,
        var dayOfMonth: Int): Serializable {
        fun monthsBetween(oneDate: Data, secondDate: Data): Int {
            val startYear = oneDate.year
            val startMonth = oneDate.month
            val endYear = secondDate.year
            val endMonth = secondDate.month

            // Вычисляем разницу в месяцах
            val yearDifference = endYear - startYear
            val monthDifference = endMonth - startMonth

            return yearDifference * 12 + monthDifference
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
    }

    data class Cash (
        val sum: Int,
        val card: Boolean,
        val data: Data): Serializable

    fun monthIntToString(startMonth: Int): String {
        val result = when (startMonth) {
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
        return result
    }
}
