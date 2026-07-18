package com.example.stackbridgeandroid.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.Course
import com.example.domain.repository.CourseRepository
import com.example.domain.usecase.SortCoursesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeState(
    val loading: Boolean = true,
    val courses: List<Course> = emptyList(),
    val visibleCourses: List<Course> = emptyList(),
    val query: String = "",
    val selectedTab: HomeTab = HomeTab.HOME,
    val sortedByDate: Boolean = false,
    val error: Boolean = false
)

enum class HomeTab { HOME, FAVORITES }

class HomeViewModel(
    private val repository: CourseRepository,
    private val sortCourses: SortCoursesUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeCourses().collect { courses ->
                updateState(_state.value.copy(loading = false, courses = courses, error = false))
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

    fun changeQuery(query: String) = updateState(_state.value.copy(query = query))

    fun selectTab(tab: HomeTab) = updateState(_state.value.copy(selectedTab = tab))

    fun toggleSorting() = updateState(_state.value.copy(sortedByDate = !_state.value.sortedByDate))

    private fun updateState(state: HomeState) {
        var visible = when (state.selectedTab) {
            HomeTab.HOME -> state.courses
            HomeTab.FAVORITES -> state.courses.filter(Course::hasLike)
        }
        val query = state.query.trim()
        if (query.isNotEmpty()) {
            visible = visible.filter {
                it.title.contains(query, ignoreCase = true) || it.text.contains(query, ignoreCase = true)
            }
        }
        if (state.sortedByDate) visible = sortCourses(visible)
        _state.value = state.copy(visibleCourses = visible)
    }
}
