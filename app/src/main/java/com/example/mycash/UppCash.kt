package com.example.mycash

import java.io.Serializable
import java.time.YearMonth

 data class UppCash(
    val summ: Int,
    val month: String,
    val year: Int): Serializable {

    fun monthStringToInt(): Int {
        return when (month) {
            "Январь" -> 1
            "Февраль" -> 2
            "Март" -> 3
            "Апрель" -> 4
            "Май" -> 5
            "Июнь" -> 6
            "Июль" -> 7
            "Август" -> 8
            "Сентябрь" -> 9
            "Октябрь" -> 10
            "Ноябрь" -> 11
            "Декабрь" -> 12
            else -> 0
        }
    }
}