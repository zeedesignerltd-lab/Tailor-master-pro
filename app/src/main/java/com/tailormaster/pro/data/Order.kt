package com.tailormaster.pro.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class OrderStatus { PENDING, READY, DELIVERED }

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerId: Long,
    val customerName: String,
    val dressType: String,
    val color: String,
    val quantity: Int,
    val advancePayment: Double,
    val totalAmount: Double,
    val deliveryDate: Long,
    val status: OrderStatus = OrderStatus.PENDING,
    val createdAt: Long = System.currentTimeMillis()
) {
    val remainingPayment: Double get() = totalAmount - advancePayment
}
