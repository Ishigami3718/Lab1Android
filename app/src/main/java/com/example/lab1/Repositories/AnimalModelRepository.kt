package com.example.lab1.Repositories

import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.AnimalType
import com.example.lab1.Model.SpaceModel

class AnimalModelRepository {
    private val _animals = listOf(AnimalModel("Барсік","Вуличиний", AnimalType.Cat,null),
        AnimalModel("Шарік","Вуличиний", AnimalType.Dog,null),
        AnimalModel("Рижик","Мейнкун", AnimalType.Cat,null),
        AnimalModel("Біляш","Вуличиний",AnimalType.Cat,
            listOf(SpaceModel(1,4),
                SpaceModel(2,1),
                SpaceModel(2,3),
                SpaceModel(2,4),
                SpaceModel(1,1))
            ),
        AnimalModel("Мурка","Вуличиний",AnimalType.Cat,null),
        AnimalModel("Тузік","Вуличиний",AnimalType.Dog,null))

    public fun getAllAnimals(): List<AnimalModel>{
        return _animals
    }
}