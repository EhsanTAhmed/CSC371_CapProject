package edu.farmingdale.csc371_capproject

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "comments")
data class CommentEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val trailName: String,
    val username: String,
    val comment: String
)