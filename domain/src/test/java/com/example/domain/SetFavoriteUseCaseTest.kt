package com.example.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class SetFavoriteUseCaseTest {
    @Test fun favoriteStateIsPassedToRepository() = runBlocking {
        val repository = FakeRepository()
        SetFavoriteUseCase(repository)(42, true)
        assertEquals(42 to true, repository.lastFavorite)
    }

    private class FakeRepository : CourseRepository {
        var lastFavorite: Pair<Int, Boolean>? = null
        override fun observeCourses(): Flow<List<Course>> = flowOf(emptyList())
        override suspend fun refreshCourses() = Unit
        override suspend fun setFavorite(courseId: Int, favorite: Boolean) {
            lastFavorite = courseId to favorite
        }
    }
}
