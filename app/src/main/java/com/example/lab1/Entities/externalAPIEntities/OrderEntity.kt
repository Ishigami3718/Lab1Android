package com.example.lab1.Entities.externalAPIEntities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey

@Entity(
    tableName = "orders",
    foreignKeys = [
        ForeignKey(
            entity = JewelEntity::class,
            parentColumns = arrayOf("id"),
            childColumns = arrayOf("jewel_id"),
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = arrayOf("id"),
            childColumns = arrayOf("customer_id"),
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ]
)
data class OrderEntity(
    @PrimaryKey(
        autoGenerate = true
    )
    @ColumnInfo(name = "id")
    val id: Int = 0,
    @ColumnInfo(
        name = "jewel_id"
    )
    val jewelId: Int,
    @ColumnInfo(
        name = "customer_id"
    )
    val customerId: Int,
    @ColumnInfo(
        name = "isActual"
    )
    val isActual: Boolean
)
