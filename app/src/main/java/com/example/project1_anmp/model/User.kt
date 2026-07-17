package com.example.project1_anmp.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class User(
    @ColumnInfo(name = "name")
    var name: String = "",

    @ColumnInfo(name = "password")
    var password: String = ""
) {
    @PrimaryKey(autoGenerate = true)
    var uuid: Int = 0
}