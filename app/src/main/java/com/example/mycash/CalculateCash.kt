package com.example.mycash

import android.content.Context

fun ostatokUppSalary(user: User, context: Context) : Int{

    val dataUi = // Текущая дата
        getNowDate()

    val dataUiMonthYear: User.MonthAndYear = // Текущий месяц и год
        User.MonthAndYear(dataUi.month, dataUi.year)


    var allCash = // Все выданные деньги
        0

    var allCashMonths = // Деньги которые надо вычесть
        0
    var periodMonths =  // Период месяцев
        0

    var salary = // Старая зарплата
        user.startSalary

    periodMonths = user.dataRegistration.monthsBetween(
        user.startPeriod,
        dataUiMonthYear
    )



    val newSalary = // Новая зарплата
user.salaryChanges.last().newSalary

    var dataMont = user.startPeriod.month
    var dataYear = user.startPeriod.year

    val newDataMonthYear = // месяц и год с которой вводиться новая зп
        user.salaryChanges.last().periodSalaryChange

    for (cash in user.listCash)
        allCash += cash.sum

    /*if (newDataMonthYear.month <= dataUiMonthYear.month && newDataMonthYear.year <= dataUiMonthYear.year && periodMonths > 0) {
        while (dataMont != newDataMonthYear.month && dataYear != newDataMonthYear.year) {
            allCash -= salary
            periodMonths -= 1
            if (dataMont == 12) {
                dataMont = 1
                dataYear += 1
            } else
                dataMont += 1
        }
        if (dataMont == newDataMonthYear.month && dataYear == newDataMonthYear.year && periodMonths > 0) {
            salary = newSalary
            user.startSalary = salary
            saveToFile(context,user)
            while (periodMonths > 0)
                {
                allCash -= salary
                periodMonths -= 1
            }
        }
    }*/
    return allCash
}

fun ostatok(user: User): Int{

    val dataUi = // Текущая дата
        getNowDate()

    val dataUiMonthYear: User.MonthAndYear = // Текущий месяц и год
        User.MonthAndYear(dataUi.month, dataUi.year)


    var allCash = // Все выданные деньги
        0

    var allCashMonths = // Деньги которые надо вычесть
        0
    var periodMonths =  // Период месяцев
        0

    val salary = user.startSalary

    for (cash in user.listCash)
        allCash += cash.sum

    periodMonths =
        user.dataRegistration.monthsBetween(
            user.startPeriod,
            dataUiMonthYear
        )


    while (periodMonths > 0)
    {
        allCash -= salary
        periodMonths -= 1
    }
    return allCash
}






fun ostatokMonth(user: User,dataUi: User.Data): Int{

    var allCash = 0
    val dataUiMonthYear: User.MonthAndYear = // Текущий месяц и год
        User.MonthAndYear(dataUi.month, dataUi.year)
    val periodMonth = user.dataRegistration.monthsBetween(user.startPeriod, dataUiMonthYear)
    val salary = user.startSalary
    var cashOfMonth = 0
    for (cash in user.listCash)
        allCash += cash.sum

    if (user.countSalaryChange == 0 && user.countRevisions == 0){
        cashOfMonth = salary * periodMonth
        val result = allCash - cashOfMonth
        return result
    }
    else if (user.countSalaryChange > 0 && user.countRevisions == 0){
if (dataUi.month >= user.salaryChanges.last().periodSalaryChange.month && dataUiMonthYear.year >= user.salaryChanges.last().periodSalaryChange.year) {
    val listMonthUppSalary = user.startPeriod.getMonthsBetween(
        user.salaryChanges.last().periodSalaryChange,
        dataUiMonthYear
    )
    val momthUpp = listMonthUppSalary.size
    val month = periodMonth - momthUpp
    cashOfMonth += momthUpp * user.salaryChanges.last().newSalary
    cashOfMonth += month * salary
    val result = allCash - cashOfMonth
    return result
}
    }


    return 0
}



