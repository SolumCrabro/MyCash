package com.example.mycash

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mycash.databinding.ActivityAddBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)


        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val user = loadFromFile(this)
        binding.profileInclude.nameProfileTextView.text = user?.nameUser
        user?.avatar?.let { binding.profileInclude.logoProfileImageView.setImageResource(it) }



        binding.apply {
            vvodPreview.root.visibility = android.view.View.VISIBLE
            back.root.visibility = android.view.View.GONE
            add.root.visibility = android.view.View.GONE
            refresh.root.visibility = android.view.View.GONE
            upp.root.visibility = android.view.View.GONE
            calendarView.visibility = android.view.View.GONE
            textView2.visibility = android.view.View.GONE
        }




        binding.vvodPreview.addBcardView.setOnClickListener {

            binding.apply {
                addBCardViewClick()
                backClick()
                add.calendarAddCardView.setOnClickListener {
                    showDatePicker(add.textView2, this@AddActivity)
                }
                /* add.calendarView.setOnDateChangeListener { view, year, month, dayOfMonth ->
                     val yearInt = year
                     val montInt = month + 1
                     val dayInt = dayOfMonth

                     add.textView2.text = "${dayInt}.${montInt}.${yearInt}"
                 }*/
                binding.add.switchKarta.setOnClickListener {
                    if (binding.add.switchKarta.isChecked)
                        binding.add.switchKarta.trackTintList = ColorStateList.valueOf(Color.GREEN)
                    else
                        binding.add.switchKarta.trackTintList = ColorStateList.valueOf(Color.LTGRAY)
                } //Цвет swich то положения


                binding.add.adCashButton.setOnClickListener {
                    if (binding.add.addCashTextView.text.isNotEmpty() && binding.add.textView2.text.isNotEmpty()) {

                        // Действие при ножаттии на кнопку добавить средства

                        showMaterialAlertDialog(
                            user,
                            context = it.context,
                            onCashAdded = { cash ->
                                // Обрабатываем созданный объект Cash

                                user?.listCash?.add(cash)
                                user?.let { it1 -> saveToFile(it.context, it1) }

                                logTransaction(cash) //Для ресйклер вю !!!

                                showCustomToastStandard(
                                    it.context,
                                    " Средства добавлены! (${user?.listCash?.size.toString()})",
                                    R.drawable.ringing32
                                )
                            },
                            onDialogCancelled = {
                                // Действия при отмене
                                showCustomToastStandard(
                                    context = it.context,
                                    "  Отмена",
                                    R.drawable.warning32
                                )
                            }
                        )                    //Добовляет обьект Cach в список listCash

                    } else {
                        showCustomToastStandard(
                            context = it.context,
                            "  Введены не все данные!",
                            R.drawable.negative32
                        )

                    }

                } // Кнопка добавления средств


                binding.add.addCashTextView.text.clear()
                binding.add.textView2.setText("")


            }
        }

        binding.vvodPreview.uppBcardView.setOnClickListener {
            binding.apply {
                uppBcardViewClick(user, this@AddActivity)

            }
        } // Увеличение зп

        binding.vvodPreview.refreshBcardView.setOnClickListener() {
            binding.apply {
                refreshBcardViewClick(user, this@AddActivity)


            }
        } // Сверка зп


        binding.homeButton.setOnClickListener {
            openMainActivity()

        }  // Главная кнопка


        binding.spisokButton.setOnClickListener {
            openSpisokActivity()

        }  // Кнопка список транзакций


    }

    fun addBCardViewClick() {     // Введение средств
        backClick()
        binding.apply {
            vvodPreview.root.visibility = View.GONE
            refresh.root.visibility = View.GONE
            upp.root.visibility = View.GONE
            add.root.visibility = View.VISIBLE
            back.root.visibility = View.VISIBLE
            add.calendarView.visibility = View.GONE
            textViewLogo.text = "ДОБАВЛЕНИЕ СРЕДСТВ"
        }

    }

    fun uppBcardViewClick(user: User?, context: Context) {   //Увеличение зп
        backClick()

        binding.apply {
            vvodPreview.root.visibility = View.GONE
            refresh.root.visibility = View.GONE
            upp.root.visibility = View.VISIBLE
            add.root.visibility = View.GONE
            back.root.visibility = View.VISIBLE

            textViewLogo.text = "Увеличение ЗП"
            /*var uppInfo = user?.let { salaryChangeToUppSalaryInfo(it.salaryChanges) }
                        uppInfo?.let { upp.uppTextViewInfo.text = it.joinToString(separator = "\n") }*/
            var uppInfo = user?.let { listToStringUpp(it.salaryChanges) }
            upp.uppTextViewInfo.text = uppInfo


            setupMaterialDropdownUpp()
            upp.radioButtonBuduyshiyYearUpp.setOnClickListener {
                upp.radioButtonBuduyshiyYearUpp.isChecked
                upp.radioButtonTekuschiyYearUpp.isChecked = false
                upp.yearUppTextView.text = whatYearRadioButtonUpp().toString()
            }
            upp.radioButtonTekuschiyYearUpp.setOnClickListener {
                upp.radioButtonTekuschiyYearUpp.isChecked
                upp.radioButtonBuduyshiyYearUpp.isChecked = false
                upp.yearUppTextView.text = whatYearRadioButtonUpp().toString()
            }
            upp.newSalaryEditTextNumber.addTextChangedListener(object : TextWatcher {
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

                    upp.newSalaryUppTextView.text = s

                }

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun afterTextChanged(s: Editable?) {}
            }
            )

            upp.newSalaryEditTextNumber.setOnEditorActionListener { _, actionId, event ->  //Скрытие клавиатуры
                if (actionId == EditorInfo.IME_ACTION_DONE ||
                    actionId == EditorInfo.IME_ACTION_SEARCH ||
                    actionId == EditorInfo.IME_ACTION_GO ||
                    event?.keyCode == KeyEvent.KEYCODE_ENTER
                ) {

                    // Скрываем клавиатуру
                    hideKeyboard()



                    true // Событие обработано
                } else {
                    false // Событие не обработано
                }
            }


            upp.adUppButton.setOnClickListener {
                val user = user
                if (upp.monthUppTextView.text.isNotEmpty() &&
                    upp.yearUppTextView.text.isNotEmpty() &&
                    upp.newSalaryUppTextView.text.isNotEmpty() &&
                    user != null
                ) {

                    val newSum = upp.newSalaryUppTextView.text.toString().toInt()
                    val newYear = upp.yearUppTextView.text.toString().toInt()
                    val newMonth = monthStringToInt(
                        upp.monthUppTextView.text.toString()
                    )
                    val data = getNowDate()


                    if (newMonth != 0) {

                        val periodSalaryChange = User.MonthAndYear(newMonth, newYear)
                        var count = 0
                        if (user.salaryChanges.isNotEmpty())
                            count = user.salaryChanges.last().count
                        else
                            count = 0
                        count++
                        val salaryChanges =
                            User.SalaryChange(newSum, periodSalaryChange, data, count)
                        user.salaryChanges.add(salaryChanges)
                        saveToFile(context, user)

                        uppInfo = listToStringUpp(user.salaryChanges)
                        upp.uppTextViewInfo.text = uppInfo
                        upp.newSalaryEditTextNumber.text.clear()

                        showCustomToastStandard(
                            context = it.context,
                            message = "Увеличение ЗП выполнено",
                            iconRes = R.drawable.check32
                        )
                    } else
                        showCustomToastStandard(
                            context = it.context,
                            message = "Не все поля заполнены",
                            iconRes = R.drawable.negative32
                        )

                }
            }
        }
    }// Увеличение зп


    fun refreshBcardViewClick(user: User?, context: Context) {   //Сверка зп
        backClick()
        binding.apply {
            vvodPreview.root.visibility = View.GONE
            refresh.root.visibility = View.VISIBLE
            upp.root.visibility = View.GONE
            add.root.visibility = View.GONE
            back.root.visibility = View.VISIBLE
            refresh.calendarView.visibility = View.GONE
            textViewLogo.text = "СВЕРКА ЗП"
            var refteshInfo = user?.let { listToStringRefresh(it.revisions) }
            refresh.refreshInfoTextView.text = refteshInfo


            setupMaterialDropdownRefresh()

            refresh.calendarCardView.setOnClickListener {
                showDatePicker(refresh.dateRefreshTextView, this@AddActivity)
            }
            /* refresh.calendarView.setOnDateChangeListener { view, year, month, dayOfMonth ->
                 val yearInt = year
                 val montInt = month + 1
                 val dayInt = dayOfMonth

                 refresh.dateRefreshTextView.text = "${dayInt}.${montInt}.${yearInt}"
             }*/
            refresh.radioButtonProshliyYear.setOnClickListener {
                refresh.radioButtonProshliyYear.isChecked
                refresh.radioButtonTekuschiyYear.isChecked = false
                refresh.yearRefreshTextView.text = whatYearRadioButtonRefresh().toString()
            }
            refresh.radioButtonTekuschiyYear.setOnClickListener {
                refresh.radioButtonTekuschiyYear.isChecked
                refresh.radioButtonProshliyYear.isChecked = false
                refresh.yearRefreshTextView.text = whatYearRadioButtonRefresh().toString()
            }


            refresh.adRefreshButton.setOnClickListener {
                val user = user
                if (refresh.dateRefreshTextView.text.isNotEmpty() &&
                    refresh.monthRefreshTextView.text.isNotEmpty() &&
                    refresh.yearRefreshTextView.text.isNotEmpty() &&
                    user != null
                ) {
                    val newData: User.Data = textToData(refresh.dateRefreshTextView.text.toString())
                    val newMonth = monthStringToInt(refresh.monthRefreshTextView.text.toString())
                    val newYear = refresh.yearRefreshTextView.text.toString().toInt()

                    if (newMonth != 0) {
                        val periodRevision = User.MonthAndYear(newMonth, newYear)
                        var count = 0
                        if (user.revisions.isNotEmpty())
                            count = user.revisions.last().count
                        else
                            count = 0
                        count++
                        val revision =
                            User.Revision(newData, periodRevision, count)
                        user.revisions.add(revision)
                        saveToFile(context, user)

                        refresh.refreshInfoTextView.text = listToStringRefresh(user.revisions)


                        showCustomToastStandard(
                            context = it.context,
                            message = "Сверка выполнена",
                            iconRes = R.drawable.check32
                        )

                    } else
                        showCustomToastStandard(
                            context = it.context,
                            message = "Не все поля заполнены",
                            iconRes = R.drawable.negative32
                        )


                }

            }


        }


    }// Сверка зп


    fun logTransaction(cash: User.Cash) {
        Log.d(
            "TRANSACTION", """
        Новая транзакция:
        Сумма: ${cash.sum}
        Тип: ${if (cash.card) "Карта" else "Наличные"}
        Дата: ${cash.data.dayOfMonth}.${cash.data.month}.${cash.data.year}
        ID: ${System.currentTimeMillis()}
    """.trimIndent()
        )
    }


    fun listCashToString(user: User): String {
        val lisrSum = user.listCash[0].sum.toString()
        val listCard = if (user.listCash[0].card) "Карта" else "Наличка"
        val listData = buildString {
            append(user.listCash[0].data.dayOfMonth.toString())
            append(user.listCash[0].data.month.toString())
            append(user.listCash[0].data.year.toString())
        }
        return "${lisrSum},${listCard}, ${listData}"
    }


    fun showMaterialAlertDialog(
        user: User?,
        context: Context,
        onCashAdded: (User.Cash) -> Unit,
        onDialogCancelled: () -> Unit = {}
    ) {
        val data = textToData(binding.add.textView2.text.toString())
        val cashAddString = binding.add.addCashTextView.text.toString()
        val card = binding.add.switchKarta.isChecked

        MaterialAlertDialogBuilder(context)
            .setTitle("Подтверждение")
            .setMessage(
                "Дата : ${data.dayOfMonth}.${data.month}.${data.year} \n" +
                        "Сумма: ${cashAddString}$ \n" +
                        "Путь средств: ${if (card) "Карта" else "Наличка"}"
            )
            .setIcon(R.drawable.ringing32)
            .setPositiveButton("Добавить") { dialog, which ->
                val cachAddInt = cashAddString.toInt()
                val cash = User.Cash(cachAddInt, card, data)

                onCashAdded(cash) // Передаем созданный объект через callback

                /* showCustomToastStandard(
                    context,
                    "Принято",
                    R.drawable.outline_add_alert_24
                )*/
            }
            .setNegativeButton("Отмена") { dialog, which ->
                dialog.dismiss()
                onDialogCancelled() // Уведомляем об отмене
                showCustomToastStandard(context, "Нет так нет", R.drawable.ringing32)
            }
            .show()
    }


    fun showCustomToastStandard(context: Context, message: String, iconRes: Int) {
        // Создаем кастомный view, похожий на стандартный Toast
        val toast = Toast(context)
        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setBackgroundResource(android.R.drawable.toast_frame)
        }
        // Добавляем иконку
        val imageView = ImageView(context).apply {
            setImageResource(iconRes)
                .apply {
                }
        }
        // Добавляем текст
        val textView = TextView(context).apply {
            this.text = message
            setTextColor(Color.LTGRAY)
            textSize = 12f
        }

        layout.addView(imageView)
        layout.addView(textView)

        toast.view = layout
        toast.duration = Toast.LENGTH_SHORT
        toast.show()
    } // Тост

    private fun openSpisokActivity() {
        val intent = Intent(this, SpisokActivity::class.java).apply {}
        startActivity(intent)
    }

    private fun openMainActivity() {
        val intent = Intent(this, MainActivity::class.java).apply {}
        startActivity(intent)
    }


    private fun setupMaterialDropdownRefresh() {
        val months = arrayOf(
            "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
            "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"
        )

        val adapter = ArrayAdapter(this, R.layout.dropdown_item, months)
        binding.refresh.dropdownMonths.setAdapter(adapter)

        binding.refresh.dropdownMonths.setOnItemClickListener { _, _, position, _ ->
            val selected = months[position]
            Toast.makeText(this, "Выбран: $selected", Toast.LENGTH_SHORT).show()

            binding.refresh.monthRefreshTextView.text = selected
        }
    }


    private fun setupMaterialDropdownUpp() {
        val months = arrayOf(
            "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
            "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"
        )

        val adapter = ArrayAdapter(this, R.layout.dropdown_item, months)
        binding.upp.dropdownMonthsUpp.setAdapter(adapter)

        binding.upp.dropdownMonthsUpp.setOnItemClickListener { _, _, position, _ ->
            val selected = months[position]
            Toast.makeText(this, "Выбран: $selected", Toast.LENGTH_SHORT).show()
            binding.upp.monthUppTextView.text = selected

        }
    }

    private fun whatYearRadioButtonRefresh(): Int {
        var year = 0
        val data: User.Data = getNowDate()


        if (binding.refresh.radioButtonProshliyYear.isChecked)
            year = data.year - 1
        else if (binding.refresh.radioButtonTekuschiyYear.isChecked)
            year = data.year
        return year
    }

    fun whatYearRadioButtonUpp(): Int {
        var year = 0
        val data: User.Data = getNowDate()

        if (binding.upp.radioButtonBuduyshiyYearUpp.isChecked)
            year = data.year + 1
        else if (binding.upp.radioButtonTekuschiyYearUpp.isChecked)
            year = data.year
        return year
    }

    fun getNowDate(): User.Data {
        val now = Date()
        val formatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
        val dateString = formatter.format(now)
        val parts = dateString.split(".")
        val day = parts[0].toInt()
        val month = parts[1].toInt()
        val year = parts[2].toInt()
        return User.Data(year, month, day)
    } //Определяет текущую дату

    fun backClick() {
        binding.back.buttonBack.setOnClickListener { // кнопка назад
            binding.apply {
                textViewLogo.text = "МОИ ДЕНЬГИ"
                add.root.visibility = View.GONE
                refresh.root.visibility = View.GONE
                upp.root.visibility = View.GONE
                vvodPreview.root.visibility = View.VISIBLE
                back.root.visibility = View.GONE

            }
        }
    }

    fun Activity.hideKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        currentFocus?.let { view ->
            imm.hideSoftInputFromWindow(view.windowToken, 0)
            view.clearFocus()
        }
    } // закрывает клавиатуру
}





