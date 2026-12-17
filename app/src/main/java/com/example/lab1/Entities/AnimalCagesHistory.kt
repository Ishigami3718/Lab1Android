package com.example.lab1.Entities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey

@Entity(
    tableName = "animal_cages_history",
    foreignKeys = [
        ForeignKey(
            entity = AnimalEntity::class,
            parentColumns = arrayOf("id"),
            childColumns = arrayOf("animal_id"),
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = CageEntity::class,
            parentColumns = arrayOf("id"),
            childColumns = arrayOf("cage_id"),
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        ),

    ]
)
data class AnimalCagesHistory(
    @ColumnInfo(
        name = "animal_id"
    )
    val animalId: Int,
    @ColumnInfo(
        name = "cage_id"
    )
    val cageId: Int,
    @PrimaryKey(
        autoGenerate = true
    )
    @ColumnInfo(
        name = "id"
    )
    val id: Int = 0
    )
