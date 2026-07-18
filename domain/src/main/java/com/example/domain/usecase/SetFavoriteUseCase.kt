package com.example.domain.usecase

import com.example.domain.repository.CourseRepository

class SetFavoriteUseCase(private val repository: CourseRepository) {
    suspend operator fun invoke(courseId: Int, favorite: Boolean) = repository.setFavorite(courseId, favorite)
}
