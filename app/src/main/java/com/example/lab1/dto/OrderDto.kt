package com.example.lab1.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OrderDto(
    @SerialName("id")
    val id: Int,
    @SerialName("jewelId")
    val jewelId: Int,
    @SerialName("customerId")
    val customerId: Int,
    @SerialName("isActual")
    val isActual: Boolean,
)
