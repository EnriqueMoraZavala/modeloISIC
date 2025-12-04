package com.example.modeloisic

import android.app.Application
import org.koin.core.context.startKoin
import com.example.modeloisic.di.appModules

class ApliMainDI: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            modules(appModules)
        }
    }
}