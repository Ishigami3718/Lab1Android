package com.example.lab1.Entities

import androidx.room3.Embedded
import androidx.room3.Relation

data class AnimalWithCages(
    @Embedded
    val animal: AnimalEntity,
    @Relation(
        entity = CageEntity::class,
        parentColumns = ["cage_id"],
        entityColumns = ["id"]
    )
    val cageAndRoom: CageWithRoom,
    @Relation(
        entity = AnimalCagesHistory::class,
        parentColumns = ["id"],
        entityColumns = ["animal_id"]
    )
    val cageHistory: List<HistoryItemWithCageAndRoom>?
)
