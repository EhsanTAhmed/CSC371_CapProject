package edu.farmingdale.csc371_capproject

import androidx.room.*

@Dao
interface TrailDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertTrail(trail: TrailEntity)

    @Query("SELECT * FROM trails WHERE name = :name")
    fun getTrail(name: String): TrailEntity?

    @Query("UPDATE trails SET rating = :rating WHERE name = :name")
    fun updateRating(name: String, rating: Float)
}