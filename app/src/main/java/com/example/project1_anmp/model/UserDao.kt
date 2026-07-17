package com.example.project1_anmp.model

import androidx.room.*

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(vararg user: User)

    @Query("SELECT * FROM User WHERE name = :name AND password = :password")
    fun login(name: String, password: String): User?
}