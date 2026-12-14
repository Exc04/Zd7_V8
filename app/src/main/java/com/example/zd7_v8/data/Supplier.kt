package com.example.zd7_v8.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "suppliers")
data class Supplier(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var name: String = "",
    var contact: String = "",
    var phone: String = "",
    var email: String = "",
    var address: String = ""
)
