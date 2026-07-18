package com.example.stackbridgeandroid.di

import com.example.domain.usecase.SortCoursesUseCase
import com.example.domain.usecase.ValidateEmailUseCase
import com.example.stackbridgeandroid.presentation.details.CourseDetailsViewModel
import com.example.stackbridgeandroid.presentation.home.HomeViewModel
import com.example.stackbridgeandroid.presentation.login.LoginViewModel
import com.example.stackbridgeandroid.presentation.profile.ProfileViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    single { SortCoursesUseCase() }
    single { ValidateEmailUseCase() }
    viewModel { LoginViewModel(get()) }
    viewModel { HomeViewModel(get(), get()) }
    viewModel { CourseDetailsViewModel(get()) }
    viewModel { ProfileViewModel(get()) }
}
