package com.example.project1_anmp.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Habit(
    @ColumnInfo(name="name")
    var name: String = "",
    @ColumnInfo(name="description")
    var description: String = "",
    @ColumnInfo(name="goal")
    var goal: Int = 1,
    @ColumnInfo(name="progress")
    var progress: Int = 0,
    @ColumnInfo(name="unit")
    var unit: String = "",
    @ColumnInfo(name="iconName")
    var iconName: String = "Star"
){
    @PrimaryKey(autoGenerate = true)
    var uuid:Int=0
}
