package com.example.lab_4.infrastructure

import com.example.lab_4.domain.*
import org.springframework.context.annotation.Primary
import org.springframework.stereotype.Component

@Component @Primary
class UserJpaAdapter(private val repository: UserJpaRepository) : UserRepositoryPort {
    override fun save(user: User) = repository.save(UserEntity.fromDomain(user)).toDomain()
    override fun findAll() = repository.findAll().map { it.toDomain() }
    override fun findById(id: Long) = repository.findById(id).map { it.toDomain() }.orElse(null)
    override fun deleteById(id: Long) = repository.deleteById(id)
}

@Component @Primary
class RestaurantJpaAdapter(private val repository: RestaurantJpaRepository) : RestaurantRepositoryPort {
    override fun create(restaurant: Restaurant) = repository.save(RestaurantEntity.fromDomain(restaurant)).toDomain()
    override fun findById(id: Long) = repository.findById(id).map { it.toDomain() }.orElse(null)
    override fun findAll() = repository.findAll().map { it.toDomain() }
}

@Component @Primary
class DishJpaAdapter(
    private val dishRepo: DishJpaRepository,
    private val restRepo: RestaurantJpaRepository
) : DishRepositoryPort {
    override fun findAll() = dishRepo.findAll().map { it.toDomain() }
    override fun findById(id: Long) = dishRepo.findById(id).map { it.toDomain() }.orElse(null)
    override fun findByRestaurant(restaurantId: Long) = dishRepo.findAll().filter { it.restaurant?.id == restaurantId }.map { it.toDomain() }
    override fun save(dish: Dish): Dish {
        val rest = dish.restaurantId?.let { restRepo.findById(it).orElse(null) }
        val entity = DishEntity(if (dish.id == 0L) null else dish.id, dish.name, dish.price, rest)
        return dishRepo.save(entity).toDomain()
    }
    override fun deleteById(id: Long) = dishRepo.deleteById(id)
}

@Component @Primary
class OrderJpaAdapter(
    private val orderRepo: OrderJpaRepository,
    private val userRepo: UserJpaRepository,
    private val dishRepo: DishJpaRepository
) : OrderRepositoryPort {
    override fun save(order: Order): Order {
        val user = userRepo.findById(order.userId).orElseThrow { RuntimeException("User not found") }
        val dishes = dishRepo.findAllById(order.dishIds)
        val entity = OrderEntity(if (order.id == 0L) null else order.id, user, dishes.toMutableList(), order.status)
        return orderRepo.save(entity).toDomain()
    }
    override fun findById(id: Long) = orderRepo.findById(id).map { it.toDomain() }.orElse(null)
    override fun findAll() = orderRepo.findAll().map { it.toDomain() }
}