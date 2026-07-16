package com.example.project1_anmp.model

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(vararg habit:Habit)

    @Query("SELECT * FROM Habit")
    fun selectAllHabit(): List<Habit>

    @Query("SELECT * FROM Habit WHERE uuid= :id")
    fun selectHabit(id:Int): Habit

    @Delete
    fun deleteHabit(habit:Habit)

    @Update
    fun updateHabit(habit: Habit)

}