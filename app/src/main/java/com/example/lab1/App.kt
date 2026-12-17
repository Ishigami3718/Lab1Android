package com.example.lab1

import android.app.Application
import com.example.lab1.Repositories.AppRepositoryImpl
import com.example.lab1.db.AppDataBase

class App : Application() {
    private val appDataBase by lazy { AppDataBase.getDatabase(this) }
    val appRepository by lazy { AppRepositoryImpl(appDataBase.appDao()) }
}