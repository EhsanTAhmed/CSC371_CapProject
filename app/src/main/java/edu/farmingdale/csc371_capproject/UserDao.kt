package edu.farmingdale.csc371_capproject

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {

    @Insert
    fun register(user: UserEntity)

    @Query("SELECT * FROM users WHERE username = :u AND password = :p")
    fun login(u: String, p: String): UserEntity?
}