package com.example.lab1.Repositories

import com.example.lab1.Entities.RoomWithCages
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.Listable
import com.example.lab1.Model.RoomModel

interface AppRepository {
    suspend fun addAnimalsToDb(animals: List<AnimalModel>)

    suspend fun addRoomsToDb(rooms: List<RoomModel>)

    suspend fun addCagesToDb(cages: List<CageModel>)

    suspend fun getAnimalsFromDb(): List<AnimalModel>

    suspend fun getRoomsFromDb(): List<RoomModel>
    suspend fun getCagesFromDb(): List<CageModel>

    suspend fun getRoomWithCages(id: Int): RoomWithCages

    suspend fun getAllDataFromDb(): List<Listable>

    suspend fun updateAnimalInDb(animal: AnimalModel)


    suspend fun deleteAnimal(animal: AnimalModel)

    suspend fun deleteRoom(room: RoomModel)

    suspend fun deleteCage(cage: CageModel)

    fun getAllLocalData(): List<Listable>

    fun getLocalAnimals(): List<AnimalModel>

    fun getLocalRooms(): List<RoomModel>

    fun getLocalCages(): List<CageModel>

    suspend fun clearAllData()
}