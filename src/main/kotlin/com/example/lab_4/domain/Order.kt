package com.example.lab_4.domain

data class Order(
    val id: Long = 0,
    val userId: Long,
    val dishIds: List<Long> = emptyList(),
    val status: String = "PENDING"
)