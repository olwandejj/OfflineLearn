package com.example.offlinelearn.repo

import android.content.Context
import com.example.offlinelearn.data.AppDatabase
import com.example.offlinelearn.data.CourseEntity
import com.example.offlinelearn.data.JsonUtils
import com.example.offlinelearn.model.Course
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CourseRepository(context: Context) {
    private val dao = AppDatabase.getInstance(context).courseDao()

    fun getAllCoursesFlow(): Flow<List<Course>> =
        dao.getAllEntities().map { list -> list.map { JsonUtils.jsonToCourse(it.json) } }

    suspend fun insertCourses(courses: List<Course>) {
        dao.insertAll(courses.map { CourseEntity(it.id, JsonUtils.courseToJson(it)) })
    }

    suspend fun getCourseById(id: Int): Course? {
        val json = dao.getJsonById(id) ?: return null
        return JsonUtils.jsonToCourse(json)
    }

    suspend fun count(): Int = dao.count()
}
