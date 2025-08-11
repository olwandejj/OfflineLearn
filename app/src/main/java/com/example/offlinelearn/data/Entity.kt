package com.example.offlinelearn.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses_table")
data class CourseEntity(
    @PrimaryKey val id: Int,
    val json: String // the entire Course object as JSON (we will convert back and forth)
)
