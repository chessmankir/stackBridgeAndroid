package com.example.stackbridgeandroid

import android.app.Application
import com.example.data.di.dataModule
import com.example.stackbridgeandroid.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class StackBridgeApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@StackBridgeApplication)
            modules(dataModule, presentationModule)
        }
    }
}
