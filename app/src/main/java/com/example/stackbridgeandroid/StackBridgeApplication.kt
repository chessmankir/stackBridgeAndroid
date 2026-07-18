package com.example.stackbridgeandroid

import android.app.Application
import com.example.data.dataModule
import com.example.domain.SortCoursesUseCase
import com.example.domain.ValidateEmailUseCase
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class StackBridgeApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@StackBridgeApplication)
            modules(dataModule, presentationModule)
        }
    }
}

private val presentationModule = module {
    single { SortCoursesUseCase() }
    single { ValidateEmailUseCase() }
    viewModel { HomeViewModel(get(), get()) }
}
