package com.example.zd7_v8.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "furniture_types")
data class FurnitureType(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var name: String = "",
    var category: String = "",
    var imageUrl: String = "",
    var description: String = "",
    var price: Double = 0.0
)
