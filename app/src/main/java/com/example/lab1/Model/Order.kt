package com.example.lab1.Model

data class Order(
    override val id: Int,
    val jewel: Jewel,
    val customer: Customer,
    val isActual: Boolean
): Listable
