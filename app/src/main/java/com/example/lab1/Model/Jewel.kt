package com.example.lab1.Model

data class Jewel(
    override val id: Int,
    val name: String,
    val type: String,
    val price: Double,
): Listable
