package com.example.stackbridgeandroid.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.Course
import com.example.domain.repository.CourseRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CourseDetailsState(
    val loading: Boolean = true,
    val course: Course? = null,
    val imageVariant: Int = 0,
    val error: Boolean = false
)

class CourseDetailsViewModel(
    private val repository: CourseRepository
) : ViewModel() {
    private val _state = MutableStateFlow(CourseDetailsState())
    val state = _state.asStateFlow()
    private var observation: Job? = null

    fun load(courseId: Int, imageVariant: Int) {
        if (observation != null) return
        observation = viewModelScope.launch {
            repository.observeCourses().collect { courses ->
                val course = courses.firstOrNull { it.id == courseId }
                _state.value = CourseDetailsState(
                    loading = false,
                    course = course,
                    imageVariant = imageVariant,
                    error = course == null
                )
            }
        }
    }

    fun toggleFavorite() = viewModelScope.launch {
        val course = _state.value.course ?: return@launch
        repository.setFavorite(course.id, !course.hasLike)
    }
}
