package com.example.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

data class CoursesResponseDto(val courses: List<CourseDto>)
data class CourseDto(
    val id: Int, val title: String, val text: String, val price: String, val rate: String,
    val startDate: String, val hasLike: Boolean, val publishDate: String
)

interface CoursesApi {
    @GET("u/0/uc")
    suspend fun getCourses(
        @Query("id") id: String = "15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q",
        @Query("export") export: String = "download"
    ): CoursesResponseDto
}
