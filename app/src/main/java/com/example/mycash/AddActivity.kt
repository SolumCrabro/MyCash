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
import com.example.mycash.databinding.ActivityAddBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding
    val listCash = mutableListOf<Cash>()
    var refreshCash: RefreshCash? = null
    var uppCash: UppCash? = null
    private lateinit var listManager: ListDataManager
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)


        /*ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/
        listManager = ListDataManager(this)
        val loadListCasch = listManager.loadCashs()
        refreshCash = listManager.loadRefreshCash()
        uppCash = listManager.loadUppCashs()
        listCash.addAll(loadListCasch)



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
                add.calendarView.setOnDateChangeListener { view, year, month, dayOfMonth ->
                    val yearInt = year
                    val montInt = month + 1
                    val dayInt = dayOfMonth

                    add.textView2.text = "${dayInt}.${montInt}.${yearInt}"
                }
                binding.add.switchKarta.setOnClickListener {
                    if (binding.add.switchKarta.isChecked)
                        binding.add.switchKarta.trackTintList = ColorStateList.valueOf(Color.GREEN)
                    else
                        binding.add.switchKarta.trackTintList = ColorStateList.valueOf(Color.LTGRAY)
                } //Цвет swich то положения


                binding.add.adCashButton.setOnClickListener {
                    if (binding.add.addCashTextView.text.isNotEmpty() && binding.add.textView2.text.isNotEmpty()) {

                        //showMaterialAlertDialog(it.context)

                        showMaterialAlertDialog(
                            context = it.context,
                            onCashAdded = { cash ->
                                // Обрабатываем созданный объект Cash

                                listCash.add(cash)
                                listManager.saveCashs(listCash)

                                logTransaction(cash) //Для ресйклер вю !!!
                                binding.textViewAddProverka.setText(listCash.size.toString())
                                showCustomToastStandard(
                                    it.context,
                                    "${listCash.size.toString()}",
                                    R.drawable.ringing32
                                )
                            },
                            onDialogCancelled = {
                                // Действия при отмене
                                showCustomToastStandard(
                                    context = it.context,
                                    "Отмена",
                                    R.drawable.warning32
                                )
                            }
                        )                    //Добовляет обьект Cach в список listCash

                    } else {
                        showCustomToastStandard(
                            context = it.context,
                            "Введены не все данные!",
                            R.drawable.negative32
                        )

                    }

                } // Кнопка добавления средств


                binding.add.addCashTextView.text.clear()
                binding.textViewAddProverka.text = listCash.size.toString()


            }
        }

        binding.vvodPreview.uppBcardView.setOnClickListener {
            binding.apply {
                uppBcardViewClick()

            }
        } // Увеличение зп

        binding.vvodPreview.refreshBcardView.setOnClickListener() {
            binding.apply {
                refreshBcardViewClick()
                textViewAddProverka.text =
                    "${refreshCash?.date?.dayOfMonth}.${refreshCash?.month}.${refreshCash?.year}"


            }
        } // Сверка зп


        binding.homeButton.setOnClickListener {
            openMainActivity(listCash)

        }  // Главная кнопка


        binding.spisokButton.setOnClickListener {
            openSpisokActivity(listCash)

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
            textViewLogo.text = "ДОБАВЛЕНИЕ СРЕДСТВ"
        }

    }

    fun uppBcardViewClick() {   //Увеличение зп
        backClick()

        binding.apply {
            vvodPreview.root.visibility = View.GONE
            refresh.root.visibility = View.GONE
            upp.root.visibility = View.VISIBLE
            add.root.visibility = View.GONE
            back.root.visibility = View.VISIBLE

            textViewLogo.text = "Увеличение ЗП"

            textViewAddProverka.text =
                "${uppCash?.year.toString()}.${uppCash?.month}.${uppCash?.summ.toString()}"
            setupMaterialDropdownUpp()
            upp.radioButtonProshliyYearUpp.setOnClickListener {
                upp.radioButtonProshliyYearUpp.isChecked
                upp.radioButtonTekuschiyYearUpp.isChecked = false
                upp.yearUppTextView.text = whatYearRadioButtonUpp().toString()
            }
            upp.radioButtonTekuschiyYearUpp.setOnClickListener {
                upp.radioButtonTekuschiyYearUpp.isChecked
                upp.radioButtonProshliyYearUpp.isChecked = false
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

                    // Дополнительно: можно выполнить какие-то действия с введённым текстом
                    val enteredText = upp.newSalaryEditTextNumber.text.toString()
                    // Например, сохранить данные или выполнить валидацию

                    true // Событие обработано
                } else {
                    false // Событие не обработано
                }
            }

            upp.adUppButton.setOnClickListener {
                if (upp.monthUppTextView.text.isNotEmpty() &&
                    upp.yearUppTextView.text.isNotEmpty() &&
                    upp.newSalaryUppTextView.text.isNotEmpty()
                ) {
                    val newSumm = upp.newSalaryUppTextView.text.toString().toInt()
                    val newYear = upp.yearUppTextView.text.toString().toInt()

                    val uppCash = UppCash(
                        newSumm,
                        upp.monthUppTextView.text.toString(),
                        newYear
                    )
                    listManager.saveUppCashs(uppCash)

                    textViewAddProverka.text =
                        "${uppCash.year.toString()}.${uppCash.month}.${uppCash.summ.toString()}"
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

    fun refreshBcardViewClick() {   //Сверка зп
        backClick()
        binding.apply {
            vvodPreview.root.visibility = View.GONE
            refresh.root.visibility = View.VISIBLE
            upp.root.visibility = View.GONE
            add.root.visibility = View.GONE
            back.root.visibility = View.VISIBLE
            textViewLogo.text = "СВЕРКА ЗП"



            setupMaterialDropdownRefresh()

            refresh.calendarView.setOnDateChangeListener { view, year, month, dayOfMonth ->
                val yearInt = year
                val montInt = month + 1
                val dayInt = dayOfMonth

                refresh.dateRefreshTextView.text = "${dayInt}.${montInt}.${yearInt}"
            }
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
                if (refresh.dateRefreshTextView.text.isNotEmpty() &&
                    refresh.monthRefreshTextView.text.isNotEmpty() &&
                    refresh.yearRefreshTextView.text.isNotEmpty()
                ) {
                    val refreshCash = RefreshCash(
                        textToData(refresh.dateRefreshTextView.text.toString()),
                        refresh.monthRefreshTextView.text.toString(),
                        whatYearRadioButtonRefresh()
                    )
                    listManager.saveRefreshCash(refreshCash)

                    textViewAddProverka.text =
                        "${refreshCash?.date?.dayOfMonth}.${refreshCash?.month}.${refreshCash?.year}"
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


    }// Закончили функцию сверки c  сохранениe данных сверки


    fun logTransaction(cash: Cash) {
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


    fun listCashToString(list: List<Cash>): String {
        val lisrSum = list[0].sum.toString()
        val listCard = if (list[0].card) "Карта" else "Наличка"
        val listData = buildString {
            append(list[0].data.dayOfMonth.toString())
            append(list[0].data.month.toString())
            append(list[0].data.year.toString())
        }
        return "${lisrSum},${listCard}, ${listData}"
    }


    fun showMaterialAlertDialog(
        context: Context,
        onCashAdded: (Cash) -> Unit,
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
                val cash = Cash(cachAddInt, card, data)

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


    fun textToData(text: String): Data {
        val data = text.split('.')
        val day = data[0].toInt()
        val month = data[1].toInt()
        val year = data[2].toInt()

        val result = Data(year, month, day)
        return result
    } // Преобразует текст в дату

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

    private fun openSpisokActivity(listCash: List<Cash>) {
        listManager.saveCashs(listCash)
        val intent = Intent(this, SpisokActivity::class.java).apply {
            putExtra("CASH_LIST", ArrayList<Cash>(listCash))
            putExtra("REFRESH_CASH", refreshCash)

        }
        startActivity(intent)
    }

    private fun openMainActivity(listCash: List<Cash>) {
        listManager.saveCashs(listCash)
        val intent = Intent(this, MainActivity::class.java).apply {
            putExtra("CASH_LIST", ArrayList<Cash>(listCash))
            putExtra("REFRESH_CASH", refreshCash)
        }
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

    fun whatYearRadioButtonRefresh(): Int {
        var year = 0
        val data = getNowDate()

        if (binding.refresh.radioButtonProshliyYear.isChecked)
            year = data.year - 1
        else if (binding.refresh.radioButtonTekuschiyYear.isChecked)
            year = data.year
        return year
    }

    fun whatYearRadioButtonUpp(): Int {
        var year = 0
        val data = getNowDate()

        if (binding.upp.radioButtonProshliyYearUpp.isChecked)
            year = data.year - 1
        else if (binding.upp.radioButtonTekuschiyYearUpp.isChecked)
            year = data.year
        return year
    }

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





