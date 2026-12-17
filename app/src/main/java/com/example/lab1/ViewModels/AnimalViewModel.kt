package com.example.lab1.ViewModels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab1.Animal
import com.example.lab1.App
import com.example.lab1.Cat
import com.example.lab1.Dog
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.Listable
import com.example.lab1.Model.RoomModel
import com.example.lab1.Model.SpaceModel
import com.example.lab1.Repositories.AnimalRepository
import com.example.lab1.Repositories.AppRepository
import com.example.lab1.Repositories.SpaceModelRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class AnimalViewModel(private val application: Application): AndroidViewModel(application) {

    private var _currentIndx: Int = 0;
    private var _listOfAnimals: List<Animal> =  emptyList()

    private val appRepository: AppRepository = (application as App).appRepository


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

    val appLiveList: LiveData<List<Listable>>
        field = MutableLiveData(emptyList())

    fun addAnimalsToDb() {
        viewModelScope.launch {
            appRepository.addAnimalsToDb(appRepository.getLocalAnimals())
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
        appLiveList.postValue(appRepository.getAllDataFromDb())
    }

    fun clearDataInToDb() {
        viewModelScope.launch {
            appRepository.clearAllData()
            getAllData()
        }
    }

    fun deleteBook(animal: AnimalModel) {
        viewModelScope.launch {
            appRepository.deleteAnimal(animal)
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
            appRepository.addAnimalsToDb(appRepository.getLocalAnimals())
            appRepository.addRoomsToDb(appRepository.getLocalRooms())
            appRepository.addCagesToDb(appRepository.getLocalCages())
            getAllData()
        }
    }
}