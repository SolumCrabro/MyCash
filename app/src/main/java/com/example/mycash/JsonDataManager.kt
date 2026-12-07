package com.example.mycash

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonSyntaxException
import java.io.FileNotFoundException

fun saveUserToJson(user: User): String {
    val gson = Gson()
    return gson.toJson(user)
}

// Сохранение в файл (например, во внутреннее хранилище)
fun saveToFile(context: Context, user: User) {
    val json = saveUserToJson(user)
    context.openFileOutput("user_data.json", Context.MODE_PRIVATE).use {
        it.write(json.toByteArray())
    }
}

fun loadUserFromJson(json: String): User? {
    return try {
        // Создаем Gson с безопасной конфигурацией
        val gson = GsonBuilder()
            .setLenient() // Более лояльный парсинг
            .create()
        gson.fromJson(json, User::class.java)
    } catch (e: JsonSyntaxException) {
        Log.e("JSON", "Ошибка парсинга JSON: ${e.message}")
        null
    } catch (e: Exception) {
        Log.e("JSON", "Общая ошибка: ${e.message}")
        null
    }
}

// Загрузка из файла
fun loadFromFile(context: Context): User? {
    return try {
        context.openFileInput("user_data.json").use { inputStream ->
            val json = inputStream.readBytes().toString(Charsets.UTF_8)
            loadUserFromJson(json)
        }
    }  catch (e: Exception) {
        // Логируем, но не выбрасываем дальше
        if (e.toString().contains("MiniCardActiveConfig")) {
            // Это системная ошибка Xiaomi, игнорируем
            null
        } else  if (e is FileNotFoundException) {
            null
        } else {
            Toast.makeText(context, e.toString(), Toast.LENGTH_SHORT).show()
            null
        }
            // Другие ошибки
            null

    }
}



/*
(e: FileNotFoundException)*/
