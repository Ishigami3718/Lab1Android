package com.example.lab1.util

import com.example.lab1.Entities.AnimalEntity
import com.example.lab1.Entities.AnimalWithCages
import com.example.lab1.Entities.CageEntity
import com.example.lab1.Entities.CageWithRoom
import com.example.lab1.Entities.HistoryItemWithCageAndRoom
import com.example.lab1.Entities.RoomEntity
import com.example.lab1.Entities.RoomWithCages
import com.example.lab1.Entities.externalAPIEntities.CustomerEntity
import com.example.lab1.Entities.externalAPIEntities.JewelEntity
import com.example.lab1.Entities.externalAPIEntities.OrderEntity
import com.example.lab1.Model.AnimalModel
import com.example.lab1.Model.CageModel
import com.example.lab1.Model.Customer
import com.example.lab1.Model.Jewel
import com.example.lab1.Model.Order
import com.example.lab1.Model.RoomModel
import com.example.lab1.dto.CustomerDto
import com.example.lab1.dto.JewelDto
import com.example.lab1.dto.OrderDto

fun AnimalModel.toEntity() =
    AnimalEntity(
        name = this.name,
        breed = this.breed,
        animalType = this.animalType,
        cageId = this.cage.id,
        id = this.id
    )

fun RoomModel.toEntity() =
    RoomEntity(
        number = this.number,
        id = this.id
    )

fun CageModel.toEntity() =
    CageEntity(
        number = this.number,
        id = this.id,
        roomId = this.room.id

    )

fun AnimalWithCages.toDomain() =
    AnimalModel(
        name = this.animal.name,
        breed = this.animal.breed,
        animalType = this.animal.animalType,
        previousCages = cageHistoryToCageModel(this.cageHistory),
        cage = this.cageAndRoom.toDomain(),
        id = this.animal.id
    )

fun CageWithRoom.toDomain() =
    CageModel(
        number = this.cage.number,
        room = this.room.toDomain(),
        id = this.cage.id
    )

fun RoomEntity.toDomain() =
    RoomModel(
        number = this.number,
        id = this.id
    )

fun cageHistoryToCageModel(history: List<HistoryItemWithCageAndRoom>?): List<CageModel>{
    return history.orEmpty().mapNotNull { item ->
        val cageWithRoom = item.cageWithRoom ?: return@mapNotNull null
        CageModel(
            id = cageWithRoom.cage.id,
            number = cageWithRoom.cage.number,
            room = cageWithRoom.room.toDomain()
        )
    }
}

fun RoomWithCages.toDomain(): List<CageModel>{
    val roomModel = this.room.toDomain()
    return this.cage.map { cageEntity ->
        CageModel(
            id = cageEntity.id,
            number = cageEntity.number,
            room = roomModel
        )
    }
}

fun JewelDto.toDomain() =
    Jewel(
    id = this.id,
        name = this.name,
        type = this.type,
        price = this.price

    )

fun CustomerDto.toDomain() =
    Customer(
        id = this.id,
        name = this.name,
        surname = this.surname,
        discount = this.discount
    )

fun OrderDto.toDomain(
    customersById: Map<Int, Customer>,
    jewelsById: Map<Int, Jewel>
): Order? {
    val customer = customersById[this.customerId] ?: return null
    val jewels = jewelsById[this.jewelId] ?: return null

    return Order(
        id = this.id,
        customer = customer,
        jewel = jewels,
        isActual = this.isActual
    )
}

fun Jewel.toEntity() =
    JewelEntity(
        id = this.id,
        name = this.name,
        type = this.type,
        price = this.price
    )

fun Customer.toEntity() =
    CustomerEntity(
        id = this.id,
        name = this.name,
        surname = this.surname,
        discount = this.discount
    )

fun Order.toEntity() =
    OrderEntity(
        id = this.id,
        jewelId = this.jewel.id,
        customerId = this.customer.id,
        isActual = this.isActual
    )

fun JewelEntity.toDomain() =
    Jewel(
        id = this.id,
        name = this.name,
        type = this.type,
        price = this.price
    )

fun CustomerEntity.toDomain() =
    Customer(
        id = this.id,
        name = this.name,
        surname = this.surname,
        discount = this.discount
    )

fun OrderEntity.toDomain(
    jewelsById: Map<Int, Jewel>,
    customersById: Map<Int, Customer>
): Order? {
    val jewel = jewelsById[this.jewelId] ?: return null
    val customer = customersById[this.customerId] ?: return null

    return Order(
        id = this.id,
        jewel = jewel,
        customer = customer,
        isActual = this.isActual
    )
}