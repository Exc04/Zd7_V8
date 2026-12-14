package com.example.zd7_v8.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "furniture_items",
    foreignKeys = [
        ForeignKey(
            entity = FurnitureType::class,
            parentColumns = ["id"],
            childColumns = ["typeId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("typeId")]
)
data class FurnitureItem(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var typeId: Int = 0,
    var model: String = "",
    var price: Double = 0.0,
    var description: String = ""
)
