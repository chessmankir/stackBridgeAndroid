package com.example.domain.repository

import com.example.domain.model.Course

import kotlinx.coroutines.flow.Flow

interface CourseRepository {
    fun observeCourses(): Flow<List<Course>>
    suspend fun refreshCourses()
    suspend fun setFavorite(courseId: Int, favorite: Boolean)
}
