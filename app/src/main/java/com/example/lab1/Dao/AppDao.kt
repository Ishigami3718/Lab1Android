package com.example.lab1.Dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import com.example.lab1.Entities.AnimalCagesHistory
import com.example.lab1.Entities.AnimalEntity
import com.example.lab1.Entities.AnimalWithCages
import com.example.lab1.Entities.CageEntity
import com.example.lab1.Entities.CageWithRoom
import com.example.lab1.Entities.RoomEntity
import com.example.lab1.Entities.RoomWithCages

@Dao
interface AppDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnimal(animalEntity: AnimalEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllAnimals(animalsEntity: List<AnimalEntity>)

    @Update
    suspend fun updateAnimal(animalEntity: AnimalEntity)

    @Delete
    suspend fun delAnimal(animalEntity: AnimalEntity)

    @Delete
    suspend fun delAnimalAll(animalsEntity: List<AnimalEntity>)

    @Query("DELETE FROM animals")
    suspend fun delAllAnimals()

    @Transaction
    @Query("SELECT * FROM animals WHERE id = :animalId")
    suspend fun getAnimalById(animalId: Int): AnimalWithCages

    @Transaction
    @Query("SELECT * FROM animals")
    suspend fun getAnimals() : List<AnimalWithCages>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoom(roomEntity: RoomEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllRooms(roomsEntity: List<RoomEntity>)

    @Update
    suspend fun updateRoom(roomEntity: RoomEntity)

    @Delete
    suspend fun delRoom(roomEntity: RoomEntity)

    @Query("DELETE FROM rooms")
    suspend fun delAllRooms()

    @Transaction
    @Query("SELECT * FROM rooms ORDER BY number")
    suspend fun getRooms() : List<RoomEntity>

    @Transaction
    @Query("SELECT * FROM rooms WHERE id = :roomId")
    suspend fun getRoomWithCagesById(roomId: Int) : RoomWithCages

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCage(cagesEntity: CageEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllCages(cagesEntity: List<CageEntity>)

    @Update
    suspend fun updateCage(cageEntity: CageEntity)

    @Delete
    suspend fun delCage(cageEntity: CageEntity)

    @Query("DELETE FROM cages")
    suspend fun delAllCages()

    @Transaction
    @Query("SELECT * FROM cages ORDER BY number")
    suspend fun getCages() : List<CageWithRoom>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: AnimalCagesHistory)
}