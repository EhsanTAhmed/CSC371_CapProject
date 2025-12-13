package edu.farmingdale.csc371_capproject

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ratings")
data class RatingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val trailName: String,
    val username: String,
    val rating: Float
)