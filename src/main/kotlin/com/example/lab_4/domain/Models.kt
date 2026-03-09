package com.example.lab_4.domain

data class User(val id: Long = 0, val email: String)
data class Restaurant(val id: Long = 0, val name: String, val address: String)
data class Dish(val id: Long = 0, val name: String, val price: Double, val restaurantId: Long? = null)