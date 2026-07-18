package com.example.data.di

import androidx.room.Room
import com.example.data.local.CoursesDatabase
import com.example.data.remote.CoursesApi
import com.example.data.repository.CourseRepositoryImpl
import com.example.domain.repository.CourseRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule = module {
    single {
        Retrofit.Builder()
            .baseUrl("https://drive.usercontent.google.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    single { get<Retrofit>().create(CoursesApi::class.java) }
    single { Room.databaseBuilder(androidContext(), CoursesDatabase::class.java, "courses.db").build() }
    single { get<CoursesDatabase>().favoriteCourseDao() }
    single<CourseRepository> { CourseRepositoryImpl(get(), get()) }
}
