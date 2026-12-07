package com.example.mycash

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mycash.databinding.SpisokItemBinding

class SpisokAdapter : RecyclerView.Adapter<SpisokAdapter.SpisokHolder>() {
    val listCash = ArrayList<User.Cash>()
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SpisokHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.spisok_item, parent, false)
        return SpisokHolder(view)
    }

    override fun onBindViewHolder(
        holder: SpisokHolder,
        position: Int
    ) {
        holder.bind(listCash[position])
    }

    override fun getItemCount(): Int {
        return listCash.size
    } // Получаем размер списка

    class SpisokHolder(item: View) : RecyclerView.ViewHolder(item) {
        val binding = SpisokItemBinding.bind(item)

        fun bind(cash: User.Cash) = with(binding) {
            dataTextView.text = "${cash.data.dayOfMonth}.${cash.data.month}.${cash.data.year}"
            sumTextView.text = "${cash.sum} $"
            cardTextView.text = if (cash.card) "Карта" else "Наличные"
        }// Функция для привязки данных к элементу списка

    }

    fun addCash(cash: User.Cash) {       // Функция для добавления нового элемента
        listCash.add(cash) // Добавляем новый элемент в список
        notifyDataSetChanged() // Обновляем RecyclerView
    } // Функция для добавления нового элемента
}