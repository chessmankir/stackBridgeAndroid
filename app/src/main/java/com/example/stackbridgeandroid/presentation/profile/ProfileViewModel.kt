package com.example.stackbridgeandroid.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.repository.CourseRepository
import com.example.stackbridgeandroid.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LearningCourse(
    val title: String,
    val rate: String,
    val date: String,
    val percent: Int,
    val completed: Int,
    val total: Int,
    val image: Int
)

data class ProfileState(
    val loading: Boolean = true,
    val courses: List<LearningCourse> = emptyList()
)

class ProfileViewModel(repository: CourseRepository) : ViewModel() {
    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeCourses().collect { courses ->
                val learning = courses
                    .take(2)
                    .sortedBy { if (it.title.contains("3D", ignoreCase = true)) 0 else 1 }
                    .map { course ->
                    val isThreeDimensional = course.title.contains("3D", ignoreCase = true)
                    val percent = if (isThreeDimensional) 50 else 30
                    val total = if (isThreeDimensional) 44 else 48
                    LearningCourse(
                        title = course.title,
                        rate = course.rate,
                        date = course.startDate,
                        percent = percent,
                        completed = total * percent / 100,
                        total = total,
                        image = if (isThreeDimensional) R.drawable.course_3d else R.drawable.course_java
                    )
                }
                _state.value = ProfileState(loading = false, courses = learning)
            }
        }
    }
}
