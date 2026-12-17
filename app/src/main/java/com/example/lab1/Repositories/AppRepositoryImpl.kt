package com.example.lab1.Repositories

import com.example.lab1.Dao.AppDao
import com.example.lab1.Entities.AnimalCagesHistory
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.Listable
import com.example.lab1.Model.RoomModel
import com.example.lab1.util.toDomain
import com.example.lab1.util.toEntity

class AppRepositoryImpl(private val appDao: AppDao):AppRepository {
    override suspend fun addAnimalsToDb(animals: List<AnimalModel>) {
        appDao.insertAllAnimals(animals.map{
            it.toEntity()
        })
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

    override suspend fun getAllDataFromDb(): List<Listable> {
        return getAnimalsFromDb().plus(getCagesFromDb()).plus(getRoomsFromDb())
    }

    override suspend fun updateAnimalInDb(animal: AnimalModel) {
        var currentAnimal = appDao.getAnimalById(animal.id).toDomain()
        if (!currentAnimal.cage.id.equals(animal.cage.id)){
            val history = AnimalCagesHistory(cageId = animal.cage.id, animalId = animal.id)
            appDao.insertHistory(history)
            appDao.updateAnimal(animal.toEntity())

        }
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
        TODO("Not yet implemented")
    }

    override fun getLocalAnimals(): List<AnimalModel> {
        TODO("Not yet implemented")
    }

    override fun getLocalRooms(): List<RoomModel> {
        TODO("Not yet implemented")
    }

    override fun getLocalCages(): List<CageModel> {
        TODO("Not yet implemented")
    }

    override suspend fun clearAllData() {
        TODO("Not yet implemented")
    }

}