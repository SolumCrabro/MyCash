package com.example.mycash

import android.app.Activity
import android.app.ActivityOptions
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityOptionsCompat
import androidx.core.content.ContextCompat.startActivity
import com.example.mycash.User.Cash
import com.example.mycash.User.Data
import com.example.mycash.User.Revision
import com.example.mycash.User.SalaryChange
import com.example.mycash.databinding.ActivityMainBinding
import com.example.mycash.databinding.ActivityRegistrationBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

fun selectingProfileIcon(binding: ActivityRegistrationBinding) {
    val icon1 = R.drawable.user_icon_1
    val icon2 = R.drawable.user_icon_2
    val icon3 = R.drawable.user_icon_3
    val icon4 = R.drawable.user_icon_4
    val icon5 = R.drawable.user_icon_5
    val icon6 = R.drawable.user_icon_6
    val icon7 = R.drawable.user_icon_7
    binding.apply {

        creatingAnAccount.root.visibility = View.GONE
        creatingAnAccountScroll.root.visibility = View.GONE
        iconSelection.root.visibility = View.VISIBLE


        iconSelection.icon1.imageViewLogo.setImageResource(icon2)
        iconSelection.icon1.imageViewLogo.tag = icon2

        iconSelection.icon2.imageViewLogo.setImageResource(icon3)
        iconSelection.icon2.imageViewLogo.tag = icon3

        iconSelection.icon3.imageViewLogo.setImageResource(icon4)
        iconSelection.icon3.imageViewLogo.tag = icon4

        iconSelection.icon4.imageViewLogo.setImageResource(icon5)
        iconSelection.icon4.imageViewLogo.tag = icon5

        iconSelection.icon5.imageViewLogo.setImageResource(icon6)
        iconSelection.icon5.imageViewLogo.tag = icon6

        iconSelection.icon6.imageViewLogo.setImageResource(icon7)
        iconSelection.icon6.imageViewLogo.tag = icon7

        iconSelection.icon7.imageViewLogo.setImageResource(icon1)
        iconSelection.icon7.imageViewLogo.tag = icon1


        iconSelection.icon1.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(icon2)
            creatingAnAccount.iconLogo.imageView.tag = icon2
        }
        iconSelection.icon2.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(icon3)
            creatingAnAccount.iconLogo.imageView.tag = icon3
        }

        iconSelection.icon3.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(icon4)
            creatingAnAccount.iconLogo.imageView.tag = icon4
        }

        iconSelection.icon4.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(icon5)
            creatingAnAccount.iconLogo.imageView.tag = icon5
        }

        iconSelection.icon5.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(icon6)
            creatingAnAccount.iconLogo.imageView.tag = icon6
        }

        iconSelection.icon6.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(icon7)
            creatingAnAccount.iconLogo.imageView.tag = icon7
        }

        iconSelection.icon7.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(icon1)
            creatingAnAccount.iconLogo.imageView.tag = icon1
        }
    }
}  /* Выбор иконки для профиля */

fun showDatePicker(textView: TextView, context: Context) {
    // Получаем текущую дату
    val calendar = java.util.Calendar.getInstance()
    val year = calendar.get(java.util.Calendar.YEAR)
    val month = calendar.get(java.util.Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    // Создаём DatePickerDialog
    val datePickerDialog = DatePickerDialog(
        context,
        { _, selectedYear, selectedMonth, selectedDay ->
            // Формируем строку с выбранной датой
            // Месяц в Calendar начинается с 0, поэтому добавляем +1
            val selectedDate = "$selectedDay.${selectedMonth + 1}.$selectedYear"
            // Устанавливаем в TextView
            textView.text = selectedDate
        },
        year,
        month,
        day
    )

    // Показываем диалог
    datePickerDialog.show()

} //выбор даты календарь диалог

fun monthPickerReg(b: ActivityRegistrationBinding) {
    val monthList = arrayOf(
        "Выбери месяц",
        "Январь",
        "Февраль",
        "Март",
        "Апрель",
        "Май",
        "Июнь",
        "Июль",
        "Август",
        "Сентябрь",
        "Октябрь",
        "Ноябрь",
        "Декабрь"
    )
    b.creatingAnAccount.monthPicker.minValue = 1
    b.creatingAnAccount.monthPicker.maxValue = 13
    b.creatingAnAccount.monthPicker.displayedValues = monthList


}  // Выбор месяца(Reg)

fun checkingRegistrationFields(b: ActivityRegistrationBinding): User? {


    val dataRegistration: User.Data? =
        convertingStringToDate(b.creatingAnAccount.registrationDataTextView.text.toString())

    val avatar = try {
        b.creatingAnAccount.iconLogo.imageView.tag as Int
    } catch (e: Exception) {
        Log.e("TAG", "$e", e)
    }

    val userName: String = b.creatingAnAccount.registrationUserNameEditText.text.toString()

    val userPassword: String = b.creatingAnAccount.registrationUserPasswordEditText.text.toString()

    val startPeriod =
        dataRegistration?.let {
            User.MonthAndYear(
                b.creatingAnAccount.monthPicker.value - 1,
                it.year
            )
        }

    val startSalaryString = b.creatingAnAccount.registrationSalaryEditText.text.toString()

    val startSalaryInt = if (startSalaryString != "")
        startSalaryString.toInt()
    else
        0

    val listCash: MutableList<Cash> = mutableListOf()

    val salaryChanges: MutableList<SalaryChange> = mutableListOf()

    val revisions: MutableList<Revision> = mutableListOf()

    val user =
        if (dataRegistration != null && avatar != null && userName.isNotEmpty() && userPassword.isNotEmpty() && startPeriod?.year != null && startPeriod.month != 1 && startSalaryInt != 0) {
            User(
                avatar,
                userName,
                userPassword,
                startPeriod,
                dataRegistration,
                startSalaryInt,
                0,
                0,
                listCash,
                salaryChanges,
                revisions
            )

        } else null

    return user
} // проверяет поля и создоет класс User

fun convertingStringToDate(dateString: String): User.Data? {
    // Разделяем строку по точке
    val parts = dateString.split('.')

    // Проверяем, что получилось ровно 3 части
    if (parts.size != 3) {
        return null // Некорректный формат
    }

    // Пытаемся преобразовать каждую часть в число
    val day = parts[0].toIntOrNull()
    val month = parts[1].toIntOrNull()
    val year = parts[2].toIntOrNull()

    // Если хоть одно значение не число — возвращаем null
    if (day == null || month == null || year == null) {
        return null
    }

    // Проверяем корректность даты (опционально)
    if (day < 1 || day > 31 || month < 1 || month > 12 || year < 1) {
        return null
    }

    // Создаём и возвращаем объект Data
    return User.Data(year, month, day)
} // приобразует строку в Data или null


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

fun textToData(text: String): Data {
    val data = text.split('.')
    val day = data[0].toInt()
    val month = data[1].toInt()
    val year = data[2].toInt()

    val result = Data(year, month, day)
    return result
} // Преобразует текст в дату


fun monthStringToInt(month: String): Int {
    val result = when (month) {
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
    return result
}

/*fun salaryChangeToUppSalaryInfo(listSalaryCh: MutableList<SalaryChange>): List<User.UppSalaryInfo>{
    var salary = ""
    var month = ""
    var year = ""
    var data = getNowDate()

    val listUppInfo = mutableListOf<User.UppSalaryInfo>()
    if (listSalaryCh.isNotEmpty())
    for (list in listSalaryCh){
    salary = "Зп: ${list.newSalary}"
        month = list.periodSalaryChange.whatMouth()
        year = list.periodSalaryChange.year.toString()
        var uppSalaryInfo = User.UppSalaryInfo(salary,month,year,data.dataToString())
        listUppInfo.add(uppSalaryInfo)
    }
    return listUppInfo
}*/

fun listToStringUpp(list: List<SalaryChange>): String {

    var str = ""
    for (l in list) {
        str += "------------------------------\n"
        str += "Повышение зарплаты № ${list.size} \n ${l.data.dataToString()} \n "
        str += "${l.newSalary.toString()} $\n"
        str += l.periodSalaryChange.whatMouth()
        str += "   ${l.periodSalaryChange.year.toString()}\n"
        str += "------------------------------\n"
    }
    return str
}


fun listToStringRefresh(list: List<Revision>): String {

    var str = ""
    for (l in list) {
        str += "------------------------------\n"
        str += "Ревизия № ${list.size} \n ${l.date.dataToString()} \n "
        str += "Закрыли : ${l.periodRevision.whatMouth()}"
        str += "   ${l.periodRevision.year.toString()}\n"
        str += "------------------------------\n"
    }
    return str
}

fun getNowDateAsUserData(): User.Data {
    val now = Date()
    val formatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
    val dateString = formatter.format(now)
    val parts = dateString.split(".")
    val day = parts[0].toInt()
    val month = parts[1].toInt()
    val year = parts[2].toInt()
    return User.Data(year, month, day)
}



