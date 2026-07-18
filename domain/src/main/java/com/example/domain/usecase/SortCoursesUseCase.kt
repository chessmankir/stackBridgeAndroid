package com.example.domain.usecase

import com.example.domain.model.Course

class SortCoursesUseCase {
    operator fun invoke(courses: List<Course>): List<Course> = courses.sortedByDescending { it.publishDate }
}
