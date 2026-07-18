package com.example.data.repository

import com.example.data.local.FavoriteCourseDao
import com.example.data.local.entity.FavoriteCourseEntity
import com.example.data.remote.CourseDto
import com.example.data.remote.CoursesApi
import com.example.domain.model.Course
import com.example.domain.repository.CourseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine

class CourseRepositoryImpl(
    private val api: CoursesApi,
    private val favorites: FavoriteCourseDao
) : CourseRepository {
    private val remoteCourses = MutableStateFlow<List<CourseDto>>(emptyList())

    override fun observeCourses(): Flow<List<Course>> = combine(remoteCourses, favorites.observeIds()) { remote, ids ->
        val favoriteIds = ids.toSet()
        remote.map { dto ->
            Course(dto.id, dto.title, dto.text, dto.price, dto.rate, dto.startDate, dto.id in favoriteIds, dto.publishDate)
        }
    }

    override suspend fun refreshCourses() {
        val courses = api.getCourses().courses
        if (favorites.isInitialized() == 0) {
            courses.filter { it.hasLike }.forEach { favorites.insert(FavoriteCourseEntity(it.id)) }
            favorites.markInitialized()
        }
        remoteCourses.value = courses
    }

    override suspend fun setFavorite(courseId: Int, favorite: Boolean) {
        if (favorite) favorites.insert(FavoriteCourseEntity(courseId)) else favorites.delete(courseId)
    }
}
