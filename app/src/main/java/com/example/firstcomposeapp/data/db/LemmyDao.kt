package com.example.firstcomposeapp.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LemmyDao {
    @Query("SELECT * FROM favourite_posts")
    fun getLikedPosts(): Flow<List<FeedPostEntity>>

    @Query("SELECT id FROM favourite_posts")
    fun getLikedIds(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(post: FeedPostEntity)

    @Query("DELETE FROM favourite_posts WHERE id = :postId")
    suspend fun deleteById(postId:Int)
}