package com.example.lab1.Entities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey

@Entity(
    tableName = "cages",
    foreignKeys = [
        ForeignKey(
            entity = RoomEntity::class,
            parentColumns = arrayOf("id"),
            childColumns = arrayOf("room_id"),
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ]
)
data class CageEntity(
    @ColumnInfo(
        name = "number"
    )
    val number: Int,

    //optional add capacity
    @ColumnInfo(
        name = "room_id"
    )
    val roomId:Int = 0,
    @PrimaryKey(
        autoGenerate = true
    )
    @ColumnInfo(
        name = "id"
    )
    val id: Int = 0
)
