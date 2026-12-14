package com.example.zd7_v8.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "parts",
    foreignKeys = [
        ForeignKey(
            entity = PartType::class,
            parentColumns = ["id"],
            childColumns = ["partTypeId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("partTypeId")]
)
data class Part(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var partTypeId: Int = 0,
    var name: String = "",
    var material: String = "",
    var weight: Double = 0.0,
    var diameter: Double = 0.0,
    var price: Double = 0.0
)
