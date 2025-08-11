package com.example.offlinelearn.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.offlinelearn.model.Course
import com.example.offlinelearn.repo.CourseRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class CourseViewModel(application: Application): AndroidViewModel(application) {
    private val repo = CourseRepository(application)

    // Flow of courses
    val coursesFlow: StateFlow<List<Course>> = repo.getAllCoursesFlow()
        .map { it }
        .stateIn(viewModelScope, SharingStarted.Companion.Lazily, emptyList())

    fun refresh() {
        // placeholder - repo auto-updates from DB Flow
    }

    suspend fun getCourseById(id: Int): Course? = repo.getCourseById(id)
}