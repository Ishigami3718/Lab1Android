package com.example.lab1.Repositories

import com.example.lab1.Model.SpaceModel

class SpaceModelRepository {
    private val _space = listOf(SpaceModel(1,1),
        SpaceModel(1,2),
        SpaceModel(1,3),
        SpaceModel(1,4),
        SpaceModel(2,1),
        SpaceModel(2,2),
        SpaceModel(2,3),)

    public fun getAllSpace(): List<SpaceModel>{
        return _space
    }
}