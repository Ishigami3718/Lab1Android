package com.example.lab1.ViewModels

import androidx.lifecycle.ViewModel
import com.example.lab1.Animal
import com.example.lab1.Cat
import com.example.lab1.Dog
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.Listable
import com.example.lab1.Model.SpaceModel
import com.example.lab1.Repositories.AnimalModelRepository
import com.example.lab1.Repositories.AnimalRepository
import com.example.lab1.Repositories.SpaceModelRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AnimalViewModel(): ViewModel() {

    private var _currentIndx: Int = 0;
    private var _listOfAnimals: List<Animal> =  emptyList()

    private val _listOfAnimalsModel: List<Listable> = AnimalModelRepository().getAllAnimals()
    private val _listOfSpaces: List<Listable> = SpaceModelRepository().getAllSpace()

    private val _allData: MutableStateFlow<List<Listable>> =
        MutableStateFlow<List<Listable>>(_listOfAnimalsModel + _listOfSpaces)
    val AllData = _allData.asStateFlow()

    public fun setAnimalRepository(repository: AnimalRepository){
        _listOfAnimals = repository.getAnimals()
        _currentAnimal.value = _listOfAnimals[_currentIndx]
    }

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


}