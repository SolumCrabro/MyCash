package com.example.mycash

import android.content.Context
import android.widget.Toast
import com.google.gson.Gson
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
    val gson = Gson()
    return try {
        gson.fromJson(json, User::class.java)
    } catch (e: JsonSyntaxException) {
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
    } catch (e: FileNotFoundException) {
        null // Файл не найден — значит, пользователь не создан

    }
}



