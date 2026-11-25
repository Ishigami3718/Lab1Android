package com.example.lab1.Routing

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    public data object Home:Route
    @Serializable
    public data class Greetings(val name: String):Route
}