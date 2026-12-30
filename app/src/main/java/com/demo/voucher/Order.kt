package com.demo.voucher

enum class OrderStatus { PENDING, CONFIRMED, DELIVERED, CANCELLED }

data class Order(val id: Int, val total: Long, val createdAt: Long, val status: OrderStatus)
