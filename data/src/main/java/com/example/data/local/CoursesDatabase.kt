package com.example.data.local

import com.example.data.local.entity.FavoriteCourseEntity
import com.example.data.local.entity.FavoriteStateEntity

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [FavoriteCourseEntity::class, FavoriteStateEntity::class], version = 1, exportSchema = false)
abstract class CoursesDatabase : RoomDatabase() {
    abstract fun favoriteCourseDao(): FavoriteCourseDao
}
