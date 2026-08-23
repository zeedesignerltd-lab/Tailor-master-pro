package com.tailormaster.pro.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customers")
data class Customer(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerCode: String,      // e.g. Zeeshan-001
    val name: String,
    val phone: String,
    val address: String,
    val photoPath: String? = null,
    val notes: String = "",

    // Measurements
    val shoulder: String = "",
    val chest: String = "",
    val waist: String = "",
    val hip: String = "",
    val neck: String = "",
    val sleeve: String = "",
    val shirtLength: String = "",
    val shalwarLength: String = "",
    val bottomWidth: String = "",
    val cuff: String = "",
    val pocket: String = "",
    val collar: String = "",

    val createdAt: Long = System.currentTimeMillis()
)
