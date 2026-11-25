package com.example.lab1.Repositories

import com.example.lab1.Animal
import com.example.lab1.Cat
import com.example.lab1.R

class CatRepository: AnimalRepository {

    private val _cats = listOf("Сіамський", "Мейнкун", "Британець")
    private val _images = listOf(R.drawable.cat1,R.drawable.cat2,R.drawable.cat3)

    override fun getAnimals(): List<Animal> {
        return listOf(
            Cat(_cats[0],_images[0]),
            Cat(_cats[1],_images[1]),
            Cat(_cats[2],_images[2]))
    }
}