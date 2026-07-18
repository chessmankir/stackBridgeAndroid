package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_courses")
data class FavoriteCourseEntity(@PrimaryKey val courseId: Int)

@Entity(tableName = "favorite_state")
data class FavoriteStateEntity(@PrimaryKey val id: Int = 0)
