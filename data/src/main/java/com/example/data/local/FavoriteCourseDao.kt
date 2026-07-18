package com.example.data.local

import com.example.data.local.entity.FavoriteCourseEntity
import com.example.data.local.entity.FavoriteStateEntity

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteCourseDao {
    @Query("SELECT courseId FROM favorite_courses")
    fun observeIds(): Flow<List<Int>>

    @Query("SELECT COUNT(*) FROM favorite_state")
    suspend fun isInitialized(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun markInitialized(entity: FavoriteStateEntity = FavoriteStateEntity())

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(entity: FavoriteCourseEntity)

    @Query("DELETE FROM favorite_courses WHERE courseId = :courseId")
    suspend fun delete(courseId: Int)
}
