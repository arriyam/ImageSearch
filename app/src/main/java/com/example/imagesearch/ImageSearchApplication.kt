package com.example.imagesearch

import android.app.Application
import com.example.imagesearch.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class ImageSearchApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ImageSearchApplication)
            modules(appModule)
        }
    }
}