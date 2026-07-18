package com.example.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class SortCoursesUseCaseTest {
    @Test fun newestPublishedCourseComesFirst() {
        val old = course(1, "2024-01-01")
        val new = course(2, "2024-08-01")
        assertEquals(listOf(2, 1), SortCoursesUseCase()(listOf(old, new)).map { it.id })
    }

    private fun course(id: Int, date: String) = Course(id, "", "", "", "", "", false, date)
}
