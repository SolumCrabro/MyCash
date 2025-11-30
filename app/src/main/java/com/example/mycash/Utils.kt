package com.example.mycash

import android.app.Activity
import android.app.ActivityOptions
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityOptionsCompat
import androidx.core.content.ContextCompat.startActivity
import com.example.mycash.databinding.ActivityMainBinding
import com.example.mycash.databinding.ActivityRegistrationBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

fun selectingProfileIcon(binding: ActivityRegistrationBinding) {

    binding.apply {

        creatingAnAccount.root.visibility = View.GONE
        iconSelection.root.visibility = View.VISIBLE
        iconSelection.icon1.imageViewLogo.setImageResource(R.drawable.user_icon_2)
        iconSelection.icon2.imageViewLogo.setImageResource(R.drawable.user_icon_3)
        iconSelection.icon3.imageViewLogo.setImageResource(R.drawable.user_icon_4)
        iconSelection.icon4.imageViewLogo.setImageResource(R.drawable.user_icon_5)
        iconSelection.icon5.imageViewLogo.setImageResource(R.drawable.user_icon_6)
        iconSelection.icon6.imageViewLogo.setImageResource(R.drawable.user_icon_7)
        iconSelection.icon7.imageViewLogo.setImageResource(R.drawable.user_icon_1)


        iconSelection.icon1.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_2)
        }
        iconSelection.icon2.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_3)
        }

        iconSelection.icon3.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_4)
        }

        iconSelection.icon4.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_5)
        }

        iconSelection.icon5.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_6)
        }

        iconSelection.icon6.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_7)
        }

        iconSelection.icon7.root.setOnClickListener {
            iconSelection.root.visibility = View.GONE
            creatingAnAccount.root.visibility = View.VISIBLE
            creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_1)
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

fun monthPickerReg(b: ActivityRegistrationBinding){
    val monthList = arrayOf("Выбери месяц","Январь","Февраль","Март","Апрель","Май","Июнь","Июль","Август","Сентябрь","Октябрь","Ноябрь","Декабрь")
    b.creatingAnAccount.monthPicker.minValue = 1
    b.creatingAnAccount.monthPicker.maxValue = 13
    b.creatingAnAccount.monthPicker.displayedValues = monthList


}  // Выбор месяца(Reg)

fun checkingRegistrationFields(b: ActivityRegistrationBinding): User?{


    val data : Data? = convertingStringToDate(b.creatingAnAccount.registrationDataTextView.text.toString())
    val salary: String = b.creatingAnAccount.registrationSalaryEditText.text.toString()
    val userName: String = b.creatingAnAccount.registrationUserNameEditText.text.toString()
    val userPassword: String = b.creatingAnAccount.registrationUserPasswordEditText.text.toString()
    val startMonth = b.creatingAnAccount.monthPicker.value
val user = if (data!= null&&salary!= null&&(userName!= null&&userName.length > 1)&&(userPassword != null&&userPassword.length > 1)&& startMonth != 0){
    val salaryInt:Int = salary.toInt()
    User(
        userName,
        userPassword,
        data,
        salaryInt,
        startMonth -1
    )

}
    else null

return user
} // проверяет поля и создоет класс User

fun convertingStringToDate(dateString: String): Data? {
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
    return Data(year, month, day)
} // приобразует строку в Data или null

fun checkingUser(user:User?): Boolean{
    return if (
        (user?.nameUser != "" || user != null)&&
        (user?.password != "" || user!= null)&&
        (user != null ||user?.startData?.year!= 0 &&user?.startData?.month != 0 && user?.startData?.dayOfMonth!= 0)&&
        (!(user?.startSalary!! >= 1 && user == null))&& user.startMonth !=0)
        true
    else
        false

}  // проверяет существует ли User

fun logic(listCash: List<Cash>,user: User,refreshCash: RefreshCash,uppCash: UppCash,b: ActivityMainBinding,context: Context) {
    var allFundsReceived = addingValuesFromListCash(listCash)  // все полученные средства
    val user = user
    val refresh = refreshCash
    val upp = uppCash
    val dataUi = getNowDate()
    var partCash = 0


    if (user.startSalary == upp.summ && (user.startData.year == refresh.date.year && user.startData.month == refresh.date.month && user.startData.dayOfMonth == refresh.date.dayOfMonth)) { // Если сумма увеличения зарплаты и дата проверки не менялась
        var startDataSalaryCopy = user.startData.copy()
        var partCash = 0

        val dataUiMinus1 = Data(
            dataUi.year,
            dataUi.month - 1,
            dataUi.dayOfMonth
        )
        val dataUiMinus2 = Data(
            dataUi.year,
            dataUi.month - 2,
            dataUi.dayOfMonth
        )
        val dataUiMinus3 = Data(
            dataUi.year,
            dataUi.month - 3,
            dataUi.dayOfMonth
        )

        while ((allFundsReceived > user.startSalary) && (dataUi.month != user.startMonth && dataUi.year != user.startData.year)) {
            allFundsReceived -= user.startSalary
            if (user.startMonth == 12) {
                startDataSalaryCopy.year += 1
                startDataSalaryCopy.month = 1
            } else
                startDataSalaryCopy.month = user.startMonth + 1

        }

        val dataForRaznica = user.startData.copy()
        val raznicaMount = dataForRaznica.monthsBetween(user.startData, dataUi)
        partCash = allFundsReceived - (user.startSalary * raznicaMount + user.startSalary)
        var partCashCheked =
            (user.startMonth == dataUiMinus3.month || allFundsReceived > user.startSalary)


        b.apply {
            tablMount.text = dataUi.whatMouth()  // текущий месяц в таблице низ

            tablCheked.text =
                if (partCash > 0 || partCash == 0) {  // положительное или отридцательное значение
                    context.getString(R.string.upArrow)
                } else {
                    context.getString(R.string.downArrow)
                }
            tablCheked.setTextColor(
                if (partCash >= 0) context.getColor(R.color.rowupp) else context.getColor(
                    R.color.rowdoun
                )
            )
            tablOstatok.setTextColor(
                if (partCash >= 0) context.getColor(R.color.rowupp) else context.getColor(
                    R.color.rowdoun
                )
            )
            tablOstatok.text = when {
                partCash > 0 -> "${partCash}$"
                partCash == 0 -> "0"
                else -> {
                    "${partCash}$"
                }
            }

            tablZarplata.text = "${user.startSalary}$"




            tablMountMinus1.text = dataUiMinus1.whatMouth()
            tablZarplataMinus1.text = "${user.startSalary}$"
            tablOstatokMinus1.text =
                if (partCash + user.startSalary > 0 || partCash + user.startSalary == 0) {
                    "${user.startSalary}$"
                } else {
                    "${partCash + user.startSalary}$"
                }
            tablChekedMinus1.text =
                if (partCash + user.startSalary > 0 || partCash + user.startSalary == 0) {
                    context.getString(R.string.ChekOn)
                } else {
                    context.getString(R.string.ChekOff)
                }
            tablChekedMinus1.setTextColor(
                if (partCash + user.startSalary > 0 || partCash + user.startSalary == 0) context.getColor(
                    R.color.rowupp
                ) else context.getColor(R.color.rowdoun)
            )
            tablOstatokMinus1.setTextColor(
                if (partCash + user.startSalary > 0 || partCash + user.startSalary == 0) context.getColor(
                    R.color.rowupp
                ) else context.getColor(R.color.rowdoun)
            )


            tablMountMinus2.text = dataUiMinus2.whatMouth()
            tablZarplataMinus2.text = "${user.startSalary}$"
            tablOstatokMinus2.text =
                if (partCash + user.startSalary * 2 > 0 || partCash + user.startSalary * 2 == 0) {
                    "${user.startSalary}$"
                } else {
                    "${partCash + user.startSalary * 2}$"
                }
            tablChekedMinus2.text =
                if (partCash + user.startSalary * 2 > 0 || partCash + user.startSalary * 2 == 0) {
                    context.getString(R.string.ChekOn)
                } else {
                    context.getString(R.string.ChekOff)
                }
            tablChekedMinus2.setTextColor(
                if (partCash + user.startSalary * 2 > 0 || partCash + user.startSalary * 2 == 0) context.getColor(
                    R.color.rowupp
                ) else context.getColor(R.color.rowdoun)
            )
            tablOstatokMinus2.setTextColor(
                if (partCash + user.startSalary * 2 > 0 || partCash + user.startSalary * 2 == 0) context.getColor(
                    R.color.rowupp
                ) else context.getColor(R.color.rowdoun)
            )


            tablMountMinus3.text = dataUiMinus3.whatMouth()
            tablZarplataMinus3.text = "${user.startSalary}$"
            tablOstatokMinus3.text =
                if (partCash + user.startSalary * 3 > 0 || partCash + user.startSalary * 3 == 0) {
                    "${/*partCash + salaryMonth*3*/user.startSalary}$"
                } else {
                    "${partCash + user.startSalary * 3}$"
                }
            tablChekedMinus3.text =
                if (partCash + user.startSalary * 3 > 0 || partCash + user.startSalary * 3 == 0) {
                    context.getString(R.string.ChekOn)
                } else {
                    context.getString(R.string.ChekOff)
                }
            tablChekedMinus3.setTextColor(
                if (partCash + user.startSalary * 3 > 0 || partCash + user.startSalary * 3 == 0) context.getColor(
                    R.color.rowupp
                ) else context.getColor(R.color.rowdoun)
            )
            tablOstatokMinus3.setTextColor(
                if (partCash + user.startSalary * 3 > 0 || partCash + user.startSalary * 3 == 0) context.getColor(
                    R.color.rowupp
                ) else context.getColor(R.color.rowdoun)
            )
        }

    } else if (user.startSalary != upp.summ && (user.startData.year == refresh.date.year && user.startData.month == refresh.date.month && user.startData.dayOfMonth == refresh.date.dayOfMonth))  // Если сумма зарплаты поменялась а дата проверки не менялась
    {
        var startDataSalaryCopy = user.startData.copy()
        var partCash = 0
        val upSumm = uppCash.summ

        val dataUiMinus1 = Data(
            dataUi.year,
            dataUi.month - 1,
            dataUi.dayOfMonth
        )
        val dataUiMinus2 = Data(
            dataUi.year,
            dataUi.month - 2,
            dataUi.dayOfMonth
        )
        val dataUiMinus3 = Data(
            dataUi.year,
            dataUi.month - 3,
            dataUi.dayOfMonth
        )

        /* while ((allFundsReceived > user.startSalary) && (dataUi.month != user.startMonth && dataUi.year != user.startData.year)){
            allFundsReceived -= user.startSalary
            if (user.startMonth == 12){
                startDataSalaryCopy.year += 1
                startDataSalaryCopy.month = 1
            }
            else
                startDataSalaryCopy.month = user.startMonth + 1

        }*/
        while ((allFundsReceived > user.startSalary) && (dataUi.month != user.startMonth && dataUi.year != user.startData.year) && (startDataSalaryCopy.month != upp.monthStringToInt() && startDataSalaryCopy.year != upp.year)) {
            allFundsReceived -= upSumm
            if (user.startMonth == 12) {
                startDataSalaryCopy.year += 1
                startDataSalaryCopy.month = 1
            } else
                startDataSalaryCopy.month = user.startMonth + 1

        }
        while ((allFundsReceived > user.startSalary) && (dataUi.month != user.startMonth && dataUi.year != user.startData.year) && (startDataSalaryCopy.month == upp.monthStringToInt() && startDataSalaryCopy.year == upp.year)) {
            allFundsReceived -= upp.summ
            if (upp.monthStringToInt() == 12) {
                startDataSalaryCopy.year += 1
                startDataSalaryCopy.month = 1
            } else
                startDataSalaryCopy.month = user.startMonth + 1

        }




        val dataForRaznica = user.startData.copy()
        val raznicaMount = dataForRaznica.monthsBetween(user.startData,dataUi)
        partCash = allFundsReceived - (user.startSalary*raznicaMount + user.startSalary)
        var partCashCheked =  (user.startMonth == dataUiMinus3.month||allFundsReceived > user.startSalary)


        b.apply {
            tablMount.text = dataUi.whatMouth()  // текущий месяц в таблице низ

            tablCheked.text = if (partCash > 0 || partCash == 0) {  // положительное или отридцательное значение
                context.getString(R.string.upArrow)
            } else {
                context.getString(R.string.downArrow)
            }
            tablCheked.setTextColor(if (partCash >= 0 ) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatok.setTextColor(if(partCash >= 0 ) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatok.text = when{
                partCash > 0 -> "${partCash}$"
                partCash == 0 -> "0"
                else -> {"${partCash}$"}
            }
val checkTabl = startDataSalaryCopy.month >= upp.monthStringToInt() && startDataSalaryCopy.year >= upp.year

            tablZarplata.text = if (checkTabl)
                "${user.startSalary}"/////////////////////////////////////////////////////
                else
                "${upp.summ}$"




            tablMountMinus1.text = dataUiMinus1.whatMouth()

         val checkTablMinus1 = startDataSalaryCopy.month+1  >= upp.monthStringToInt() && startDataSalaryCopy.year >= upp.year

            tablZarplataMinus1.text = if (checkTablMinus1)
                "${user.startSalary}"
            else
                "${upp.summ}$"
            tablOstatokMinus1.text = if (partCash + user.startSalary > 0 || partCash + user.startSalary == 0) {
                "${user.startSalary}$"
            } else {
                "${partCash + user.startSalary}$"
            }
            tablChekedMinus1.text = if (partCash + user.startSalary > 0 || partCash + user.startSalary == 0) {
                context.getString(R.string.ChekOn)
            } else {
                context.getString(R.string.ChekOff)
            }
            tablChekedMinus1.setTextColor(if (partCash + user.startSalary > 0 || partCash + user.startSalary == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatokMinus1.setTextColor(if(partCash + user.startSalary > 0 || partCash + user.startSalary == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))


            tablMountMinus2.text = dataUiMinus2.whatMouth()

           val checkTablMinus2 = startDataSalaryCopy.month+2 >= upp.monthStringToInt() && startDataSalaryCopy.year >= upp.year

            tablZarplataMinus2.text = if (checkTablMinus2)
                "${user.startSalary}"
            else
                "${upp.summ}$"
            tablOstatokMinus2.text = if (partCash + user.startSalary*2 > 0 || partCash + user.startSalary*2 == 0) {
                "${user.startSalary}$"
            } else {
                "${partCash + user.startSalary*2}$"
            }
            tablChekedMinus2.text = if (partCash + user.startSalary*2 > 0 || partCash + user.startSalary*2 == 0) {
                context.getString(R.string.ChekOn)
            } else {
                context.getString(R.string.ChekOff)
            }
            tablChekedMinus2.setTextColor(if (partCash + user.startSalary*2 > 0 || partCash + user.startSalary*2 == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatokMinus2.setTextColor(if(partCash + user.startSalary*2 > 0 || partCash + user.startSalary*2 == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))


            tablMountMinus3.text = dataUiMinus3.whatMouth()

            val checkTablMinus3 = startDataSalaryCopy.month+3 >= upp.monthStringToInt() && startDataSalaryCopy.year >= upp.year

            tablZarplataMinus3.text = if (checkTablMinus3)
                "${user.startSalary}"
            else
                "${upp.summ}$"

            tablOstatokMinus3.text = if (partCash + user.startSalary*3 > 0 || partCash + user.startSalary*3 == 0) {
                "${/*partCash + salaryMonth*3*/user.startSalary}$"
            } else {
                "${partCash + user.startSalary*3}$"
            }
            tablChekedMinus3.text = if (partCash + user.startSalary*3 > 0 || partCash + user.startSalary*3 == 0) {
                context.getString(R.string.ChekOn)
            } else {
                context.getString(R.string.ChekOff)
            }
            tablChekedMinus3.setTextColor(if (partCash + user.startSalary*3 > 0 || partCash + user.startSalary*3 == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatokMinus3.setTextColor(if(partCash + user.startSalary*3 > 0 || partCash + user.startSalary*3 == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
        }

    }


    }






fun addingValuesFromListCash(list: List<Cash>): Int{
var result = 0
    for (cash in list)
        result += cash.sum
    return result
} //считает сумму всех денег из списка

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


fun ostatok(){

}


