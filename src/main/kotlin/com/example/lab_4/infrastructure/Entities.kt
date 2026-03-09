package com.example.lab_4.infrastructure

import jakarta.persistence.*
import com.example.lab_4.domain.* // Импорт всех моделей из domain

@Entity
@Table(name = "users")
open class UserEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    open var id: Long? = null,
    @Column(nullable = false, unique = true)
    open var email: String = ""
) {
    fun toDomain() = User(id ?: 0, email)
    companion object {
        fun fromDomain(u: User) = UserEntity(if(u.id == 0L) null else u.id, u.email)
    }
}

@Entity
@Table(name = "restaurants")
open class RestaurantEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    open var id: Long? = null,
    open var name: String = "",
    open var address: String = ""
) {
    fun toDomain() = Restaurant(id ?: 0, name, address)
    companion object {
        fun fromDomain(r: Restaurant) = RestaurantEntity(if(r.id == 0L) null else r.id, r.name, r.address)
    }
}

@Entity
@Table(name = "dishes")
open class DishEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    open var id: Long? = null,
    open var name: String = "",
    @Column(columnDefinition = "numeric")
    open var price: Double = 0.0,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id")
    open var restaurant: RestaurantEntity? = null
) {
    fun toDomain() = Dish(id ?: 0, name, price, restaurant?.id)
}

@Entity
@Table(name = "orders")
open class OrderEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    open var id: Long? = null,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    open var user: UserEntity? = null,
    @ManyToMany
    @JoinTable(
        name = "order_dishes",
        joinColumns = [JoinColumn(name = "order_id")],
        inverseJoinColumns = [JoinColumn(name = "dish_id")]
    )
    open var dishes: MutableList<DishEntity> = mutableListOf(),
    open var status: String = ""
) {
    fun toDomain() = Order(id ?: 0, user?.id ?: 0, dishes.map { it.id ?: 0 }, status)
}