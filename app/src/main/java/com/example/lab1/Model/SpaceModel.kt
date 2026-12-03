package com.example.lab1.Model

import java.util.Objects

data class SpaceModel(val room: Int,val cageNumber: Int): Listable{
    override val id: Int = Objects.hash(room,cageNumber)
}
