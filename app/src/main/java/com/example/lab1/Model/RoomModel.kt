package com.example.lab1.Model

data class RoomModel(
    val number: Int,
    override val id: Int = 0
): Listable
