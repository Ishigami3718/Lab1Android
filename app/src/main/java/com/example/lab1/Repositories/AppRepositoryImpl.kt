package com.example.lab1.Repositories

import com.example.lab1.Dao.AppDao
import com.example.lab1.Entities.AnimalCagesHistory
import com.example.lab1.Entities.RoomWithCages
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.AnimalType
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.Listable
import com.example.lab1.Model.RoomModel
import com.example.lab1.util.toDomain
import com.example.lab1.util.toEntity

class AppRepositoryImpl(private val appDao: AppDao):AppRepository {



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
        return getAnimalsFromDb().plus(getCagesFromDb()).plus(getRoomsFromDb())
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

    override suspend fun clearAllData() {
        appDao.delAllCages()
        appDao.delAllRooms()
        appDao.delAllAnimals()
    }

}