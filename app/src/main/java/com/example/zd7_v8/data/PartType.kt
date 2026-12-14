package com.example.zd7_v8.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "part_types")
data class PartType(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var name: String = ""
)
