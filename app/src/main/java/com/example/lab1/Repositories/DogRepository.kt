package com.example.lab1.Repositories

import com.example.lab1.Animal
import com.example.lab1.Dog
import com.example.lab1.R

class DogRepository: AnimalRepository {
    private val _dogs = listOf("Лабратор", "такса", "Пікінес")
    private val _images = listOf(R.drawable.dog1,R.drawable.dog2,R.drawable.dog3)
    override fun getAnimals(): List<Animal> {
        return listOf(
            Dog(_dogs[0],_images[0]),
            Dog(_dogs[1],_images[1]),
            Dog(_dogs[2], _images[2])
        )
    }

}