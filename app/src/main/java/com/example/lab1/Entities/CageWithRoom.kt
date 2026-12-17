package com.example.lab1.Entities

import androidx.room3.Embedded
import androidx.room3.Relation

data class CageWithRoom(
    @Embedded
    val cage: CageEntity,
    @Relation(
        parentColumns = ["room_id"],
        entityColumns = ["id"]
    )
    val room: RoomEntity
)