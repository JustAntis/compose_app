package com.example.firstcomposeapp.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favourite_posts")
data class FeedPostEntity(
    @PrimaryKey val id: Int,
    val communityName: String?,
    val publicationDate: String?,
    val avatarUrl: String?,
    val contentText: String?,
    val contentImageUrl: String?,
    val viewsCount: Int,
    val commentsCount: Int,
    val sharesCount: Int,
    val likesCount: Int
)
