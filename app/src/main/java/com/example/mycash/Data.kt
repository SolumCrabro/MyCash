package com.example.mycash

import java.io.Serializable
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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