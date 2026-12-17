package com.example.lab1.Model

data class CageModel(
    val number: Int,
    val room: RoomModel,
    override val id: Int = 0
): Listable
