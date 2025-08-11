package com.example.offlinelearn

import android.app.Application
import com.example.offlinelearn.data.JsonUtils
import com.example.offlinelearn.model.Course
import com.example.offlinelearn.repo.CourseRepository
import com.google.gson.reflect.TypeToken
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class OfflineLearnApp : Application() {
    override fun onCreate() {
        super.onCreate()
        val repo = CourseRepository(this)
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val existing = repo.count()
                if (existing == 0) {
                    val json = assets.open("courses.json").bufferedReader().use { it.readText() }
                    // parse JSON into List<Course>
                    val type = object : TypeToken<List<Course>>() {}.type
                    val courses: List<Course> = Gson().fromJson(json, type)
                    repo.insertCourses(courses)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
