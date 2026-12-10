package com.example.firstcomposeapp.data.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [FeedPostEntity::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun lemmyDao(): LemmyDao
}