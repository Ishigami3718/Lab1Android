package com.example.lab1

import android.app.Application
import com.example.lab1.Repositories.AppRepositoryImpl
import com.example.lab1.api.AppApi
import com.example.lab1.api.AppClient
import com.example.lab1.db.AppDataBase

class App : Application() {
    private val appDataBase by lazy { AppDataBase.getDatabase(this) }
    private val appClient by lazy { AppClient.instance }
    val appRepository by lazy { AppRepositoryImpl(appDataBase.appDao(),AppApi(appClient)) }
}