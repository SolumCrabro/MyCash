package com.example.mycash

import java.io.Serializable
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Cash (
    val sum: Int,
    val card: Boolean,
    val data: Data): Serializable {
    /*data class DataUi(val year: Int, val month: Int, val dayOfMonth: Int) {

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
    }*/





    } //Определяет месяц по номеру
    /*var startDataSalary = Data(2025, 10, 1) //Дата начала отсчета зарплаты
    var mouthSalary = 1300 //Месячная зарплата
    var startDataSalary = Data(2025, 10, 1) //Дата начала отсчета зарплаты
    var remains = 0 //Остаток долга по зарплате








    fun remainingВebt(spisokCash: List<Cash>): Int {
        var nowDate = detNowDate()
        var summ = 0

        for (spis in spisokCash)
            summ += spis.sum

        while (summ > mouthSalary) { //Пока общая сумма больше месячной зарплаты
            summ -= mouthSalary   //
            //Проверка на смену месяца
            if (startDataSalary.month == 12) {
                startDataSalary = Data(startDataSalary.year + 1, 1, startDataSalary.dayOfMonth)
            } else {
                startDataSalary = Data(
                    startDataSalary.year,
                    startDataSalary.month + 1,
                    startDataSalary.dayOfMonth
                )
            }
        }*/






    //Функция для расчета оставшегося долга
