package com.example.mycash

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewParent
import androidx.room.util.copy
import com.example.mycash.databinding.ActivityMainBinding
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.NonDisposableHandle.parent
import java.time.Month
import androidx.core.content.ContextCompat

/*
class ChekedSalaryTable (val listCash: List<Cash>,val salaryMonth: Int,var dateOfVerification: Data, val currentDate: Data, val context: Context){
    private var fullcash = 0



    @SuppressLint("SuspiciousIndentation")
    fun checkingForTheCurrentMonth(binding: ActivityMainBinding){

        var dateOfVerificationModification = dateOfVerification.copy() // дата проверки / начало отсчета
        var partCash = 0


        val currentDateMinus1 = Data(
            currentDate.year,
            currentDate.month - 1,
            currentDate.dayOfMonth)

        val currentDateMinus2 = Data(
            currentDate.year,
            currentDate.month - 2,
            currentDate.dayOfMonth)

        val currentDateMinus3 = Data(
            currentDate.year,
            currentDate.month - 3,
            currentDate.dayOfMonth)

        for (cash in listCash)
        fullcash += cash.sum  // Все выданные деньги


        while ((fullcash > salaryMonth) && (currentDate.month != dateOfVerification.month && currentDate.year!= dateOfVerification.year)) {
            fullcash -= salaryMonth
            if (dateOfVerification.month == 12) {
                dateOfVerificationModification.year += 1
                dateOfVerificationModification.month = 1
            } else
                dateOfVerificationModification.month = +1
        }

      val dataForRaznica = dateOfVerification.copy()
        val raznicaMount = dataForRaznica.monthsBetween(dateOfVerification,currentDate)
        partCash = fullcash - (salaryMonth*raznicaMount + salaryMonth)
        //val partCashRaznica =
        var partCashCheked =  (dateOfVerification.month == currentDateMinus3.month||fullcash > salaryMonth)


        binding.apply {
            tablMount.text = currentDate.whatMouth()

            tablCheked.text = if (partCash > 0 || partCash == 0) {
                context.getString(R.string.upArrow)
            } else {
                context.getString(R.string.downArrow)
            }
            tablCheked.setTextColor(if (partCash > 0 || partCash == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatok.setTextColor(if(partCash > 0 || partCash == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatok.text = when{
                partCash > 0 -> "${partCash}$"
                partCash == 0 -> "${salaryMonth}"
                else -> {"${partCash}$"}
            }

                tablZarplata.text = "${salaryMonth}$"




            tablMountMinus1.text = currentDateMinus1.whatMouth()
            tablZarplataMinus1.text = "${salaryMonth}$"
            tablOstatokMinus1.text = if (partCash + salaryMonth > 0 || partCash + salaryMonth == 0) {
                "${salaryMonth}$"
            } else {
                "${partCash + salaryMonth}$"
            }
            tablChekedMinus1.text = if (partCash + salaryMonth > 0 || partCash + salaryMonth == 0) {
                context.getString(R.string.ChekOn)
            } else {
                context.getString(R.string.ChekOff)
            }
            tablChekedMinus1.setTextColor(if (partCash + salaryMonth > 0 || partCash + salaryMonth == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatokMinus1.setTextColor(if(partCash + salaryMonth > 0 || partCash + salaryMonth == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))


       tablMountMinus2.text = currentDateMinus2.whatMouth()
            tablZarplataMinus2.text = "${salaryMonth}$"
            tablOstatokMinus2.text = if (partCash + salaryMonth*2 > 0 || partCash + salaryMonth*2 == 0) {
                "${salaryMonth}$"
            } else {
                "${partCash + salaryMonth*2}$"
            }
            tablChekedMinus2.text = if (partCash + salaryMonth*2 > 0 || partCash + salaryMonth*2 == 0) {
                context.getString(R.string.ChekOn)
            } else {
                context.getString(R.string.ChekOff)
            }
            tablChekedMinus2.setTextColor(if (partCash + salaryMonth*2 > 0 || partCash + salaryMonth*2 == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatokMinus2.setTextColor(if(partCash + salaryMonth*2 > 0 || partCash + salaryMonth*2 == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))


        tablMountMinus3.text = currentDateMinus3.whatMouth()
            tablZarplataMinus3.text = "${salaryMonth}$"
            tablOstatokMinus3.text = if (partCash + salaryMonth*3 > 0 || partCash + salaryMonth*3 == 0) {
                "${*/
/*partCash + salaryMonth*3*//*
salaryMonth}$"
            } else {
                "${partCash + salaryMonth*3}$"
            }
            tablChekedMinus3.text = if (partCash + salaryMonth*3 > 0 || partCash + salaryMonth*3 == 0) {
                context.getString(R.string.ChekOn)
            } else {
                context.getString(R.string.ChekOff)
            }
            tablChekedMinus3.setTextColor(if (partCash + salaryMonth*3 > 0 || partCash + salaryMonth*3 == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
            tablOstatokMinus3.setTextColor(if(partCash + salaryMonth*3 > 0 || partCash + salaryMonth*3 == 0) context.getColor(R.color.rowupp) else context.getColor(R.color.rowdoun))
        }



//if ()




    }

}*/
