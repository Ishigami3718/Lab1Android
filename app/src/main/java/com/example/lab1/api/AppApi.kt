package com.example.lab1.api

import com.example.lab1.dto.CustomerDto
import com.example.lab1.dto.JewelDto
import com.example.lab1.dto.OrderDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class AppApi(private val httpClient: HttpClient) {


    suspend fun getJewels(): Result<List<JewelDto>> {
        return runCatching {
            val response: List<JewelDto> = httpClient.get("/api/Jewel") {
            }.body()
            response
        }
    }

    suspend fun getOrders(): Result<List<OrderDto>> {
        return runCatching {
            val response: List<OrderDto> = httpClient.get("/api/Order") {
            }.body()
            response
        }
    }

    suspend fun getCustomers(): Result<List<CustomerDto>> {
        return runCatching {
            val response: List<CustomerDto> = httpClient.get("/api/Customer") {
            }.body()
            response
        }
    }
}