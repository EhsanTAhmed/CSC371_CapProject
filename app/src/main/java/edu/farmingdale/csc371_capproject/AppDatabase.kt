package edu.farmingdale.csc371_capproject

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        TrailEntity::class,
        CommentEntity::class,
        RatingEntity::class
    ],
    version = 2
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun trailDao(): TrailDao
    abstract fun commentDao(): CommentDao
    abstract fun ratingDao(): RatingDao
}