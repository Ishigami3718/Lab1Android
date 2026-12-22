package com.example.lab1.Entities.externalAPIEntities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(
    tableName = "jewels"
)
data class JewelEntity(
    @PrimaryKey(
        autoGenerate = true
    )
    @ColumnInfo(
        name = "id"
    )
    val id: Int = 0,
    @ColumnInfo(
        name = "name"
    )
    val name: String,
    @ColumnInfo(
        name = "type"
    )
    val type: String,
    @ColumnInfo(
        name = "price"
    )
    val price: Double
)
