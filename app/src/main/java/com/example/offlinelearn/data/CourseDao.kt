package com.example.offlinelearn.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
    @Query("SELECT * FROM courses_table")
    fun getAllEntities(): Flow<List<CourseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entities: List<CourseEntity>)

    @Query("SELECT json FROM courses_table WHERE id = :id")
    suspend fun getJsonById(id: Int): String?

    @Query("SELECT COUNT(*) FROM courses_table")
    suspend fun count(): Int
}
