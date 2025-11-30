package com.example.mycash

import java.io.Serializable

data class User(
    val nameUser: String,
    val password: String,
    var startData: Data,
    var startSalary: Int ,
    val startMonth: Int):
    Serializable
{
fun monthIntToString(startMonth: Int): String {
 val result = when(startMonth){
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
