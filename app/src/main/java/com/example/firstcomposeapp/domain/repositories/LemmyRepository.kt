package com.example.firstcomposeapp.domain.repositories

import com.example.firstcomposeapp.domain.entities.FeedPost
import com.example.firstcomposeapp.domain.entities.PostComment
import kotlinx.coroutines.flow.Flow

interface LemmyRepository {
    fun getFeedPosts(): Flow<List<FeedPost>>
    suspend fun loadNextData()
    suspend fun getComments(postId: Int): List<PostComment>

    fun getLikedPosts(): Flow<List<FeedPost>>

    suspend fun addToFavouritePost(post: FeedPost)

    suspend fun deleteFromFavouritePost(postId:Int)

    fun removePost(postId: Int)
}