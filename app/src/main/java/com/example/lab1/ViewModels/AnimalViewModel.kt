package com.example.lab1.ViewModels

import androidx.lifecycle.ViewModel
import com.example.lab1.Animal
import com.example.lab1.Cat
import com.example.lab1.Dog
import com.example.lab1.Repositories.AnimalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AnimalViewModel(): ViewModel() {

    private var _currentIndx: Int = 0;
    private var _listOfAnimals: List<Animal> =  emptyList()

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