package com.example.lab1.Entities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey
import com.example.lab1.Model.AnimalType


@Entity(
    tableName = "animals",
    foreignKeys = [
        ForeignKey(
            entity = CageEntity::class,
            parentColumns = arrayOf("id"),
            childColumns = arrayOf("cage_id"),
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ]
)
data class AnimalEntity(
    @ColumnInfo(
        name = "name"
    )
    val name: String,

    @ColumnInfo(
        name = "breed"
    )
    val breed: String,

    @ColumnInfo(
        name = "animal_type"
    )
    val animalType: AnimalType,

    @ColumnInfo(
        name = "cage_id"
    )
    val cageId: Int = 0,

    @PrimaryKey(
        autoGenerate = true
    )
    @ColumnInfo(
        name = "id"
    )
    val id: Int = 0
)
