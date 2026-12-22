package com.example.lab1.Entities.externalAPIEntities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey
import com.example.lab1.Entities.AnimalEntity

@Entity(
    tableName = "customers"
)
data class CustomerEntity(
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
        name = "surname"
    )
    val surname: String,
    @ColumnInfo(
        name = "discount"
    )
    val discount: Double
)
