package com.example.lab1.Entities

import androidx.room3.Embedded
import androidx.room3.Relation

data class RoomWithCages(
    @Embedded
    val room: RoomEntity,
    @Relation(
        parentColumns = ["id"],
        entityColumns = ["room_id"]
    )
    val cage: List<CageEntity>
)
