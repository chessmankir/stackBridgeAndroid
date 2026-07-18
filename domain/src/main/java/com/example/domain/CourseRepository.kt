package com.example.domain

import kotlinx.coroutines.flow.Flow

interface CourseRepository {
    fun observeCourses(): Flow<List<Course>>
    suspend fun refreshCourses()
    suspend fun setFavorite(courseId: Int, favorite: Boolean)
}
