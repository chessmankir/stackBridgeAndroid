package com.example.domain

class SortCoursesUseCase {
    operator fun invoke(courses: List<Course>): List<Course> = courses.sortedByDescending { it.publishDate }
}
