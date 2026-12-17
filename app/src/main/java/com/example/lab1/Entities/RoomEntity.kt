package com.example.lab1.Entities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(
    tableName = "rooms"
)
data class RoomEntity(
    @ColumnInfo(
        name="number"
    )
    val number: Int,
    @ColumnInfo(
        name="id"
    )
    @PrimaryKey(
        autoGenerate = true
    )
    val id: Int = 0
)
