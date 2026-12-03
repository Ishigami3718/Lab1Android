package com.example.lab1.Model

import java.util.Objects

enum class AnimalType(val label: String){
    Cat("Кіт"),
    Dog("Собака")
}

data class AnimalModel(val name: String,val breed: String,val animalType: AnimalType,
                       val previousSpaces: List<SpaceModel>?): Listable{
    override val id: Int = Objects.hash(name,breed)
}
