package com.example.lab1.Model

import kotlinx.serialization.SerialName

data class Customer(
    override val id: Int,
    val name: String,
    val surname: String,
    val discount: Double,
): Listable
