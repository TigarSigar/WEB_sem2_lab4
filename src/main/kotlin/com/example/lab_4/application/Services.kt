package com.example.lab_4.application

import com.example.lab_4.domain.*
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepositoryPort) {
    fun createUser(user: User): User = userRepository.save(user)
    fun getAllUsers(): List<User> = userRepository.findAll()
    fun getUserById(id: Long): User? = userRepository.findById(id)
    fun deleteUser(id: Long) = userRepository.deleteById(id)
}

@Service
class DishService(private val dishRepository: DishRepositoryPort) {
    fun getAllDishes(): List<Dish> = dishRepository.findAll()
    fun getDishById(id: Long): Dish? = dishRepository.findById(id)
    fun createDish(dish: Dish): Dish = dishRepository.save(dish)
    fun deleteDish(id: Long) = dishRepository.deleteById(id)
    fun getMenu(restaurantId: Long): List<Dish> = dishRepository.findByRestaurant(restaurantId)
}

@Service
class RestaurantService(private val restaurantRepository: RestaurantRepositoryPort) {
    fun createRestaurant(restaurant: Restaurant) = restaurantRepository.create(restaurant)
    fun findAll() = restaurantRepository.findAll()
}

@Service
class OrderService(
    private val orderPort: OrderRepositoryPort,
    private val userPort: UserRepositoryPort,
    private val dishPort: DishRepositoryPort
) {
    fun createOrder(order: Order): Order = orderPort.save(order)
    fun getOrderById(id: Long): Order = orderPort.findById(id) ?: throw RuntimeException("Order not found")
    fun getAllOrders(): List<Order> = orderPort.findAll()
}