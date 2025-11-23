package com.example.mycash.calendar

import android.R.attr.orientation
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.icu.text.SimpleDateFormat
import android.icu.util.Calendar
import android.util.AttributeSet
import android.view.Gravity
import android.widget.GridLayout
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import java.util.Locale

class CustomCalendarView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private var currentDate = Calendar.getInstance()
    private var selectedDate: Calendar? = null
    private var onDateSelectedListener: ((Calendar) -> Unit)? = null

    private lateinit var monthYearText: TextView
    private lateinit var daysContainer: GridLayout
    private lateinit var prevButton: ImageButton
    private lateinit var nextButton: ImageButton

    init {
        orientation = VERTICAL
        setupViews()
        updateCalendar()
    }

    private fun setupViews() {
        // Заголовок с месяцем/годом
        val headerLayout = LinearLayout(context).apply {
            orientation = HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        prevButton = ImageButton(context).apply {
            setImageResource(android.R.drawable.ic_media_rew)
            setOnClickListener { previousMonth() }
        }

        monthYearText = TextView(context).apply {
            textSize = 18f
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER
            layoutParams = LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f)
        }

        nextButton = ImageButton(context).apply {
            setImageResource(android.R.drawable.ic_media_ff)
            setOnClickListener { nextMonth() }
        }

        headerLayout.addView(prevButton)
        headerLayout.addView(monthYearText)
        headerLayout.addView(nextButton)

        // Контейнер для дней недели
        val weekdaysLayout = createWeekdaysLayout()

        // Контейнер для дней месяца
        daysContainer = GridLayout(context).apply {
            columnCount = 7
            rowCount = 6
        }

        addView(headerLayout)
        addView(weekdaysLayout)
        addView(daysContainer)
    }

    private fun createWeekdaysLayout(): LinearLayout {
        val layout = LinearLayout(context).apply {
            orientation = HORIZONTAL
        }

        val weekdays = arrayOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")
        weekdays.forEach { day ->
            val textView = TextView(context).apply {
                text = day
                gravity = Gravity.CENTER
                textSize = 14f
                setTypeface(null, Typeface.BOLD)
                setBackgroundColor(Color.LTGRAY)
                layoutParams = LinearLayout.LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f)
            }
            layout.addView(textView)
        }

        return layout
    }

    fun setOnDateSelectedListener(listener: (Calendar) -> Unit) {
        onDateSelectedListener = listener
    }

    private fun updateCalendar() {
        // Обновление заголовка
        val monthYearFormat = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
        monthYearText.text = monthYearFormat.format(currentDate.time)

        // Очистка контейнера дней
        daysContainer.removeAllViews()

        // Получение первого дня месяца
        val calendar = currentDate.clone() as Calendar
        calendar.set(Calendar.DAY_OF_MONTH, 1)

        // День недели первого дня месяца (1 = воскресенье, 2 = понедельник, ...)
        val firstDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)

        // Корректировка для начала с понедельника
        var startDay = firstDayOfWeek - 1
        if (startDay == 0) startDay = 7

        // Количество дней в месяце
        val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)

        // Добавление пустых ячеек в начало
        for (i in 1 until startDay) {
            val emptyView = TextView(context).apply {
                text = ""
                gravity = Gravity.CENTER
                layoutParams = GridLayout.LayoutParams().apply {
                    width = 0
                    height = dpToPx(40)
                    columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                }
            }
            daysContainer.addView(emptyView)
        }

        // Добавление дней месяца
        for (day in 1..daysInMonth) {
            val dayView = createDayView(day)
            daysContainer.addView(dayView)
        }
    }

    private fun createDayView(day: Int): TextView {
        val calendar = currentDate.clone() as Calendar
        calendar.set(Calendar.DAY_OF_MONTH, day)

        val isSelected = selectedDate?.let {
            it.get(Calendar.YEAR) == calendar.get(Calendar.YEAR) &&
                    it.get(Calendar.MONTH) == calendar.get(Calendar.MONTH) &&
                    it.get(Calendar.DAY_OF_MONTH) == day
        } ?: false

        return TextView(context).apply {
            text = day.toString()
            gravity = Gravity.CENTER
            textSize = 16f
            setBackgroundColor(if (isSelected) Color.BLUE else Color.TRANSPARENT)
            setTextColor(if (isSelected) Color.WHITE else Color.BLACK)

            layoutParams = GridLayout.LayoutParams().apply {
                width = 0
                height = dpToPx(40)
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
            }

            setOnClickListener {
                selectedDate = calendar.clone() as Calendar
                onDateSelectedListener?.invoke(calendar)
                updateCalendar() // Перерисовка для обновления выделения
            }
        }
    }

    private fun previousMonth() {
        currentDate.add(Calendar.MONTH, -1)
        updateCalendar()
    }

    private fun nextMonth() {
        currentDate.add(Calendar.MONTH, 1)
        updateCalendar()
    }

    private fun dpToPx(dp: Int): Int {
        return (dp * context.resources.displayMetrics.density).toInt()
    }

    // Публичные методы
    fun setSelectedDate(calendar: Calendar) {
        selectedDate = calendar
        updateCalendar()
    }

    fun getSelectedDate(): Calendar? = selectedDate?.clone() as? Calendar

    fun setCurrentDate(calendar: Calendar) {
        currentDate = calendar.clone() as Calendar
        updateCalendar()
    }
}