package com.example.lab_4.controller

import com.example.lab_4.application.*
import com.example.lab_4.domain.*
import org.springframework.web.bind.annotation.*

@RestController @RequestMapping("/api/v1/users")
class UserController(private val userService: UserService) {
    @GetMapping fun getAll() = userService.getAllUsers()
    @PostMapping fun create(@RequestBody user: User) = userService.createUser(user)
}

@RestController @RequestMapping("/api/v1/restaurants")
class RestaurantController(private val restaurantService: RestaurantService) {
    @GetMapping fun getAll() = restaurantService.findAll()
    @PostMapping fun create(@RequestBody restaurant: Restaurant) = restaurantService.createRestaurant(restaurant)
}

@RestController @RequestMapping("/api/v1/restaurants/{restaurantId}/dishes")
class DishController(private val dishService: DishService) {
    @PostMapping fun create(@PathVariable restaurantId: Long, @RequestBody dish: Dish) =
        dishService.createDish(dish.copy(restaurantId = restaurantId))
    @GetMapping fun getMenu(@PathVariable restaurantId: Long) = dishService.getMenu(restaurantId)
}

@RestController @RequestMapping("/api/v1/orders")
class OrderController(private val orderService: OrderService) {
    @PostMapping fun create(@RequestBody order: Order) = orderService.createOrder(order)
    @GetMapping fun getAll() = orderService.getAllOrders()
}