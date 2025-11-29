package com.example.mycash

import java.io.Serializable

class User(val nameUser: String, val password: String, var startData: Data, var startSalary: Int , val startMonth: Int):
    Serializable
{

}