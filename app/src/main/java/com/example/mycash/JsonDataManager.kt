package com.example.mycash

import android.content.Context
import android.util.Log
import com.google.gson.reflect.TypeToken
import com.google.gson.Gson
import kotlinx.coroutines.DEBUG_PROPERTY_VALUE_AUTO
import java.io.File
import java.io.IOException

class ListDataManager(private val context: Context) {
    private val gson = Gson()
    private val listCash = "cashs.json"

    private val refreshCash = "refreshCash.json"
    private val uppCash = "uppCash.json"
    private val user = "user.json"


    fun saveCashs(itemListCash: List<Cash>) {
        try {
            val file = File(context.filesDir, listCash)
            file.writeText(gson.toJson(itemListCash))
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    fun saveRefreshCash(itemRefreshCash: RefreshCash) {
        try {
            val file = File(context.filesDir, refreshCash)
            file.writeText(gson.toJson(itemRefreshCash))
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    fun saveUser(itemUser: User) {
        try {
            val file = File(context.filesDir, user)
            file.writeText(gson.toJson(itemUser))
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }


    fun saveUppCashs(itemUppCash: UppCash) {
        try {
            val file = File(context.filesDir, uppCash)
            file.writeText(gson.toJson(itemUppCash))
        } catch (e: IOException) {
            e.printStackTrace()
        }
    } //Обновление списка

    fun loadCashs(): List<Cash> {
        return try {
            val file = File(context.filesDir, listCash)
            if (file.exists()) {
                val jsonString = file.readText()
                val type = object : TypeToken<List<Cash>>() {}.type

                gson.fromJson<List<Cash>>(jsonString, type) ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    } //Загрузка

    fun loadRefreshCash(): RefreshCash {
        //Загрузка refreshCash
        return try {
            val file = File(context.filesDir, refreshCash)
            if (file.exists()) {
                val jsonString = file.readText()
                gson.fromJson(jsonString, RefreshCash::class.java) ?: RefreshCash(
                    Data(0, 0, 0),
                    "",
                    0
                )
            } else {
                RefreshCash(Data(0, 0, 0), "", 0)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            RefreshCash(Data(0, 0, 0), "", 0)
        }
    }

    fun loadUppCashs(): UppCash {
        //Загрузка uppCash
        return try {
            val file = File(context.filesDir, uppCash)
            if (file.exists()) {
                val jsonString = file.readText()
                gson.fromJson(jsonString, UppCash::class.java) ?: UppCash(
                    0,
                    "",
                    0
                )
            } else {
                UppCash(0, "", 0)

            }
        } catch (e: Exception) {
            e.printStackTrace()
            UppCash(0, "", 0)
        }
    }

    fun loadUser(): User? {

        return try {
            val file = File(context.filesDir, user)
            if (file.exists()) {
                val jsonString = file.readText()
                gson.fromJson(jsonString, User::class.java) ?: User(
                    "",
                    "",
                    Data(0,0,0),
                    0,0)
            } else {
              null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            User("", "", Data(0,0,0),0,0)
        }
    }
}