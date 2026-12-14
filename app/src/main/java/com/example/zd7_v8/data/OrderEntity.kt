package com.example.zd7_v8.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var clientId: Int = 0,
    var clientName: String = "",
    var clientEmail: String = "",
    var furnitureName: String = "",
    var quantity: Int = 0,
    var discount: Int = 0,
    var total: Double = 0.0,
    var date: String = "",
    var status: String = ""
)
