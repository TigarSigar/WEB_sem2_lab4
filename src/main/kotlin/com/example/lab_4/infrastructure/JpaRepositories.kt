package com.example.lab_4.infrastructure

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserJpaRepository : JpaRepository<UserEntity, Long>

@Repository
interface RestaurantJpaRepository : JpaRepository<RestaurantEntity, Long>

@Repository
interface DishJpaRepository : JpaRepository<DishEntity, Long>

@Repository
interface OrderJpaRepository : JpaRepository<OrderEntity, Long>