package com.example.offlinelearn.data

import com.example.offlinelearn.model.Course
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object JsonUtils {
    private val gson = Gson()
    fun courseToJson(c: Course): String = gson.toJson(c)
    fun jsonToCourse(json: String): Course = gson.fromJson(json, Course::class.java)

    fun coursesJsonToList(json: String): List<Course> {
        val type = object : TypeToken<List<Course>>() {}.type
        return gson.fromJson(json, type)
    }
}
