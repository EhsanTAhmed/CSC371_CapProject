package edu.farmingdale.csc371_capproject

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CommentDao {

    @Insert
    fun addComment(comment: CommentEntity)

    @Query("SELECT * FROM comments WHERE trailName = :trail")
    fun getComments(trail: String): List<CommentEntity>
}