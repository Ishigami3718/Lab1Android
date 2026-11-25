package com.example.lab1

abstract class Animal(private val _name: String, private val _image: Int){

    public fun getName(): String{
        return _name
    }

    public fun getImage(): Int{
        return _image
    }
}
