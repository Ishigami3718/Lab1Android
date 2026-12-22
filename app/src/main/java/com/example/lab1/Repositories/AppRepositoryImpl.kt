package com.example.lab1.Repositories

import com.example.lab1.Dao.AppDao
import com.example.lab1.Entities.AnimalCagesHistory
import com.example.lab1.Entities.RoomWithCages
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.AnimalType
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.Customer
import com.example.lab1.Model.Jewel
import com.example.lab1.Model.Listable
import com.example.lab1.Model.Order
import com.example.lab1.Model.RoomModel
import com.example.lab1.api.AppApi
import com.example.lab1.dto.CustomerDto
import com.example.lab1.dto.JewelDto
import com.example.lab1.dto.OrderDto
import com.example.lab1.util.toDomain
import com.example.lab1.util.toEntity

class AppRepositoryImpl(private val appDao: AppDao,private val appApi: AppApi):AppRepository {

    val roomList: List<RoomModel> = listOf(
        RoomModel(number = 1,id = 1)
    )

    val cageList: List<CageModel> = listOf(
        CageModel(number = 1, room = roomList[0],id=1),
        CageModel(number = 2, room = roomList[0],id=2),
        CageModel(number = 3, room = roomList[0],id=3),
        CageModel(number = 4, room = roomList[0],id=4),
        CageModel(number = 5, room = roomList[0],id=5)
    )

    val animalList: List<AnimalModel> = listOf(
        AnimalModel(name = "Барсік",breed="дворняга", AnimalType.Cat, cage = cageList[0], previousCages = null,id=1),
        AnimalModel(name = "Барсік",breed="дворняга", AnimalType.Cat, cage = cageList[0], previousCages =
        listOf(
            cageList[1],cageList[2]
        ), id = 2)
    )

    override suspend fun addAnimalsToDb(animals: List<AnimalModel>) {
        appDao.insertAllAnimals(animals.map{
            it.toEntity()
        })
        animals.forEach { animal ->
            animal.previousCages.orEmpty().forEach { prevCage ->
                appDao.insertHistory(
                    AnimalCagesHistory(
                        animalId = animal.id,
                        cageId = prevCage.id
                    )
                )
            }
        }
    }

    override suspend fun addRoomsToDb(rooms: List<RoomModel>) {
        appDao.insertAllRooms(rooms.map{
            it.toEntity()
        })
    }

    override suspend fun addCagesToDb(cages: List<CageModel>) {
        appDao.insertAllCages(cages.map{
            it.toEntity()
        })
    }

    override suspend fun getAnimalsFromDb(): List<AnimalModel> {
        return appDao.getAnimals().map{
            it.toDomain()
        }
    }

    override suspend fun getRoomsFromDb(): List<RoomModel> {
        return appDao.getRooms().map{
            it.toDomain()
        }
    }

    override suspend fun getCagesFromDb(): List<CageModel> {
        return appDao.getCages().map{
            it.toDomain()
        }
    }

    override suspend fun getRoomWithCages(id: Int): RoomWithCages {
        return appDao.getRoomWithCagesById(id)
    }

    override suspend fun getAllDataFromDb(): List<Listable> {
        val jewels = getJewelsFromDb()
        val customers = getCustomersFromDb()

        val jewelsById = jewels.associateBy { it.id }
        val customersById = customers.associateBy { it.id }
        return getAnimalsFromDb().plus(getCagesFromDb()).plus(getRoomsFromDb()).
                plus(jewels).plus(customers)
                    .plus(getOrdersFromDb(jewelsById,customersById).filterNotNull())
    }

    override suspend fun updateAnimalInDb(animal: AnimalModel) {
        var currentAnimal = appDao.getAnimalById(animal.id).toDomain()
        if (!currentAnimal.cage.id.equals(animal.cage.id)){
            val history = AnimalCagesHistory(cageId = animal.cage.id, animalId = animal.id)
            appDao.insertHistory(history)

        }
        appDao.updateAnimal(animal.toEntity())
    }

    override suspend fun deleteAnimal(animal: AnimalModel) {
        appDao.delAnimal(animal.toEntity())
    }

    override suspend fun deleteRoom(room: RoomModel) {
        appDao.delRoom(room.toEntity())
    }

    override suspend fun deleteCage(cage: CageModel) {
        appDao.delCage(cage.toEntity())
    }


    override fun getAllLocalData(): List<Listable> {
        return animalList.plus(cageList).plus(roomList)
    }

    override fun getLocalAnimals(): List<AnimalModel> {
        return animalList
    }

    override fun getLocalRooms(): List<RoomModel> {
        return roomList
    }

    override fun getLocalCages(): List<CageModel> {
        return cageList
    }

    override suspend fun loadJewelsFromApi(): List<JewelDto> {

        val response = appApi.getJewels()
        var jewels = emptyList<JewelDto>()
        response.onSuccess {
            jewels = it
        }.onFailure {
                e ->
            android.util.Log.e("API_ERR", "getJewels failed", e)
        }
        return jewels
    }



    override suspend fun loadOrdersFromApi(): List<OrderDto> {


        val response = appApi.getOrders()
        var orders = emptyList<OrderDto>()
        response.onSuccess {
            orders = it
        }
        return orders
    }

    override suspend fun loadCustomersFromApi(): List<CustomerDto> {

        val response = appApi.getCustomers()
        var customers = emptyList<CustomerDto>()
        response.onSuccess {
            customers = it
        }
        return customers
    }

    override suspend fun getJewelsFromDb(): List<Jewel> {
        return appDao.getJewels().map {
            it.toDomain()
        }
    }

    override suspend fun getOrdersFromDb(jewelsById: Map<Int, Jewel>,
                                         customersById: Map<Int, Customer>): List<Order?> {
        return appDao.getOrders().map {
            it.toDomain(jewelsById,customersById)
        }
    }

    override suspend fun getCustomersFromDb(): List<Customer> {
        return appDao.getCustomers().map {
            it.toDomain()
        }
    }

    override suspend fun clearAllData() {
        appDao.delAllCages()
        appDao.delAllRooms()
        appDao.delAllAnimals()
    }

    override suspend fun addJewelsFromDto(dtos: List<JewelDto>) {
        val entities = dtos
            .map { it.toDomain() }
            .map { it.toEntity() }

        if (entities.isNotEmpty()) {
            appDao.insertAllJewels(entities)
        }
    }

    override suspend fun addCustomersFromDto(dtos: List<CustomerDto>) {
        val entities = dtos
            .map { it.toDomain() }
            .map { it.toEntity() }

        if (entities.isNotEmpty()) {
            appDao.insertAllCustomers(entities)
        }
    }

    override suspend fun addOrdersFromDto(
        dtos: List<OrderDto>,
        jewelsById: Map<Int, Jewel>?,
        customersById: Map<Int, Customer>?
    ) {
        if (dtos.isEmpty()) return

        val resolvedJewelsById = jewelsById ?: getJewelsFromDb().associateBy { it.id }
        val resolvedCustomersById = customersById ?: getCustomersFromDb().associateBy { it.id }

        val entities = dtos
            .mapNotNull { it.toDomain(jewelsById = resolvedJewelsById, customersById =  resolvedCustomersById) }
            .map { it.toEntity() }

        if (entities.isNotEmpty()) {
            appDao.insertAllOrders(entities)
        }
    }

}