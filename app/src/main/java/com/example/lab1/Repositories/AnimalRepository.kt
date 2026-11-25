package com.example.lab1.Repositories

import com.example.lab1.Animal

interface AnimalRepository {
    public fun getAnimals(): List<Animal>
}