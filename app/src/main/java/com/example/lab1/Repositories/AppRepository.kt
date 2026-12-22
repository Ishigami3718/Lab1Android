package com.example.lab1.Repositories

import com.example.lab1.Entities.RoomWithCages
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.Customer
import com.example.lab1.Model.Jewel
import com.example.lab1.Model.Listable
import com.example.lab1.Model.Order
import com.example.lab1.Model.RoomModel
import com.example.lab1.dto.CustomerDto
import com.example.lab1.dto.JewelDto
import com.example.lab1.dto.OrderDto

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

    suspend fun loadJewelsFromApi(): List<JewelDto>

    suspend fun loadOrdersFromApi(): List<OrderDto>

    suspend fun loadCustomersFromApi(): List<CustomerDto>

    suspend fun getJewelsFromDb(): List<Jewel>

    suspend fun getOrdersFromDb(jewelsById: Map<Int, Jewel>,
                                customersById: Map<Int, Customer>): List<Order?>

    suspend fun getCustomersFromDb(): List<Customer>

    suspend fun clearAllData()

    suspend fun addJewelsFromDto(dtos: List<JewelDto>)

    suspend fun addCustomersFromDto(dtos: List<CustomerDto>)

    suspend fun addOrdersFromDto(
        dtos: List<OrderDto>,
        jewelsById: Map<Int, Jewel>? = null,
        customersById: Map<Int, Customer>? = null
    )
}