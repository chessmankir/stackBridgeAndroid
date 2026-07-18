package com.example.stackbridgeandroid

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.Course
import com.example.domain.CourseRepository
import com.example.domain.SortCoursesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeState(
    val loading: Boolean = true,
    val courses: List<Course> = emptyList(),
    val error: Boolean = false
)

class HomeViewModel(
    private val repository: CourseRepository,
    private val sortCourses: SortCoursesUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeCourses().collect { courses ->
                _state.value = _state.value.copy(loading = false, courses = courses, error = false)
            }
        }
        refresh()
    }

    fun refresh() = viewModelScope.launch {
        _state.value = _state.value.copy(loading = true, error = false)
        runCatching { repository.refreshCourses() }
            .onFailure { _state.value = _state.value.copy(loading = false, error = true) }
    }

    fun toggleLike(courseId: Int) = viewModelScope.launch {
        val course = _state.value.courses.firstOrNull { it.id == courseId } ?: return@launch
        repository.setFavorite(courseId, !course.hasLike)
    }

    fun sorted(courses: List<Course>): List<Course> = sortCourses(courses)
}
