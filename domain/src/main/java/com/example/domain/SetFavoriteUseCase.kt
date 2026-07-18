package com.example.domain

class SetFavoriteUseCase(private val repository: CourseRepository) {
    suspend operator fun invoke(courseId: Int, favorite: Boolean) = repository.setFavorite(courseId, favorite)
}
