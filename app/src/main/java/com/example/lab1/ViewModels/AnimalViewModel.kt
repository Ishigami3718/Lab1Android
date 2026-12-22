package com.example.lab1.ViewModels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.lab1.Animal
import com.example.lab1.App
import com.example.lab1.Cat
import com.example.lab1.Dog
import com.example.lab1.Entities.RoomWithCages
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.Customer
import com.example.lab1.Model.Jewel
import com.example.lab1.Model.Listable
import com.example.lab1.Model.RoomModel
import com.example.lab1.Repositories.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class AnimalViewModel(private val application: Application): AndroidViewModel(application) {

    private var _currentIndx: Int = 0;
    private var _listOfAnimals: List<Animal> =  emptyList()

    var jewelsById: Map<Int, Jewel> = emptyMap()
    var customersById: Map<Int, Customer> = emptyMap()

    private val appRepository: AppRepository
        get() = (application as App).appRepository


    public fun getLabelText(): String
    {
       return when(_listOfAnimals.firstOrNull()){
            is Cat -> "ваша порода кота:"
            is Dog -> "ваша порода собаки:"
            else -> ""
        }
    }
    private val _currentAnimal
    = MutableStateFlow<Animal?>(null)
    val CurrentAnimal: StateFlow<Animal?> = _currentAnimal.asStateFlow()


    public fun changeAnimal() {
        _currentIndx=(_currentIndx+1)%3
        _currentAnimal.value = _listOfAnimals[_currentIndx]

    }

    private val _appLiveList = MutableLiveData<List<Listable>>(emptyList())
    val appLiveList: LiveData<List<Listable>> = _appLiveList

    fun addAnimalsToDb() {
        viewModelScope.launch {
            appRepository.addAnimalsToDb(appRepository.getLocalAnimals())
            getAllData()
        }
    }

    fun addAnimals(animals: List<AnimalModel>){
        viewModelScope.launch {
            appRepository.addAnimalsToDb(animals)
            getAllData()
        }
    }

    fun addRoomsToDb() {
        viewModelScope.launch {
            appRepository.addRoomsToDb(appRepository.getLocalRooms())
            getAllData()
        }
    }

    fun addCagesToDb() {
        viewModelScope.launch {
            appRepository.addCagesToDb(appRepository.getLocalCages())
            getAllData()
        }
    }
    suspend fun getAllData() {
        val data = appRepository.getAllDataFromDb()
        _appLiveList.postValue(data)
    }

    fun clearDataInToDb() {
        viewModelScope.launch {
            appRepository.clearAllData()
            getAllData()
        }
    }

    fun deleteAnimal(animal: AnimalModel) {
        viewModelScope.launch {
            appRepository.deleteAnimal(animal)
            getAllData()
        }
    }

    fun updateAnimal(animal: AnimalModel){
        viewModelScope.launch {
            appRepository.updateAnimalInDb(animal)
            getAllData()
        }
    }


    fun deleteRoom(room: RoomModel) {
        viewModelScope.launch {
            appRepository.deleteRoom(room)
            getAllData()
        }
    }

    fun deleteCage(cage: CageModel) {
        viewModelScope.launch {
            appRepository.deleteCage(cage)
            getAllData()
        }
    }

    fun addAllLocalData() {
        viewModelScope.launch {
            appRepository.addRoomsToDb(appRepository.getLocalRooms())
            appRepository.addCagesToDb(appRepository.getLocalCages())
            appRepository.addAnimalsToDb(appRepository.getLocalAnimals())
            getAllData()
        }
    }

    fun loadAllDataFromApiToDb() {
        android.util.Log.d("LAB1_DEBUG", "loadAllDataFromApiToDb start")
        viewModelScope.launch {
            try {
            val jewels = appRepository.loadJewelsFromApi()
                android.util.Log.d("LAB1_DEBUG", "jewels=${jewels.size}")
            val customers = appRepository.loadCustomersFromApi()
            val orders = appRepository.loadOrdersFromApi()

            appRepository.addJewelsFromDto(jewels)
            appRepository.addCustomersFromDto(customers)

            jewelsById = appRepository.getJewelsFromDb().associateBy { it.id }
            customersById = appRepository.getCustomersFromDb().associateBy { it.id }

            appRepository.addOrdersFromDto(
                dtos = orders,
                jewelsById = jewelsById,
                customersById = customersById
            )

            getAllData()}
            catch(e: Exception){
                android.util.Log.e("LAB1_DEBUG", "sync failed", e)
            }
        }
    }
}