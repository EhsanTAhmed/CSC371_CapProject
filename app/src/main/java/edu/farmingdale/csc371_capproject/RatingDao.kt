package edu.farmingdale.csc371_capproject

import androidx.room.*

@Dao
interface RatingDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun addRating(rating: RatingEntity)

    @Query("SELECT rating FROM ratings WHERE trailName = :trail")
    fun getRatings(trail: String): List<Float>

    @Query("SELECT * FROM ratings WHERE trailName = :trail AND username = :user")
    fun getUserRating(trail: String, user: String): RatingEntity?
}