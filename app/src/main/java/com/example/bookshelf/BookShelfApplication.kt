package com.example.bookshelf

import android.app.Application
import com.example.bookshelf.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class BookShelfApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@BookShelfApplication)
            modules(appModule)
        }
    }
}