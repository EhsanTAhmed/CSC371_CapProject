package edu.farmingdale.csc371_capproject

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trails")
data class TrailEntity(
    @PrimaryKey val name: String,
    val rating: Float?
)