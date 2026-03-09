package com.example.lab_4.domain

interface UserRepositoryPort {
    fun save(user: User): User
    fun findAll(): List<User>
    fun findById(id: Long): User?
    fun deleteById(id: Long)
}

interface DishRepositoryPort {
    fun findByRestaurant(restaurantId: Long): List<Dish>
    fun findAll(): List<Dish>
    fun findById(id: Long): Dish?
    fun save(dish: Dish): Dish
    fun deleteById(id: Long)
}

interface RestaurantRepositoryPort {
    fun create(restaurant: Restaurant): Restaurant
    fun findById(id: Long): Restaurant?
    fun findAll(): List<Restaurant>
}

interface OrderRepositoryPort {
    fun save(order: Order): Order
    fun findById(id: Long): Order?
    fun findAll(): List<Order>
}