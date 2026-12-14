package com.example.zd7_v8.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "furniture_parts",
    primaryKeys = ["itemId", "partId"],
    foreignKeys = [
        ForeignKey(
            entity = FurnitureItem::class,
            parentColumns = ["id"],
            childColumns = ["itemId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Part::class,
            parentColumns = ["id"],
            childColumns = ["partId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("partId")]
)
data class FurniturePart(
    var itemId: Int,
    var partId: Int,
    var quantity: Int
)
