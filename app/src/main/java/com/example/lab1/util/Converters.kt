package com.example.lab1.util

import com.example.lab1.Animal
import com.example.lab1.Entities.AnimalCagesHistory
import com.example.lab1.Entities.AnimalEntity
import com.example.lab1.Entities.AnimalWithCages
import com.example.lab1.Entities.CageEntity
import com.example.lab1.Entities.CageWithRoom
import com.example.lab1.Entities.HistoryItemWithCageAndRoom
import com.example.lab1.Entities.RoomEntity
import com.example.lab1.Entities.RoomWithCages
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.RoomModel

fun AnimalModel.toEntity() =
    AnimalEntity(
        name = this.name,
        breed = this.breed,
        animalType = this.animalType,
        cageId = this.cage.id,
        id = this.id
    )

fun RoomModel.toEntity() =
    RoomEntity(
        number = this.number,
        id = this.id
    )

fun CageModel.toEntity() =
    CageEntity(
        number = this.number,
        id = this.id,
        roomId = this.room.id

    )

fun AnimalWithCages.toDomain() =
    AnimalModel(
        name = this.animal.name,
        breed = this.animal.breed,
        animalType = this.animal.animalType,
        previousCages = cageHistoryToCageModel(this.cageHistory),
        cage = this.cageAndRoom.toDomain(),
        id = this.animal.id
    )

fun CageWithRoom.toDomain() =
    CageModel(
        number = this.cage.number,
        room = this.room.toDomain(),
        id = this.cage.id
    )

fun RoomEntity.toDomain() =
    RoomModel(
        number = this.number,
        id = this.id
    )

fun cageHistoryToCageModel(history: List<HistoryItemWithCageAndRoom>?): List<CageModel>{
    return history.orEmpty().mapNotNull { item ->
        val cageWithRoom = item.cageWithRoom ?: return@mapNotNull null
        CageModel(
            id = cageWithRoom.cage.id,
            number = cageWithRoom.cage.number,
            room = cageWithRoom.room.toDomain()
        )
    }
}

fun RoomWithCages.toModel(): List<CageModel>{
    val roomModel = this.room.toDomain()
    return this.cage.map { cageEntity ->
        CageModel(
            id = cageEntity.id,
            number = cageEntity.number,
            room = roomModel
        )
    }
}