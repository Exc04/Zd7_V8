package com.example.zd7_v8.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clients")
data class Client(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var fullName: String = "",
    var email: String = "",
    var phone: String = "",
    var totalPurchases: Double = 0.0
) {
    /**
     * Скидка рассчитывается автоматически от суммы покупок клиента.
     */
    fun discountPercent(): Int = when {
        totalPurchases >= 300000 -> 15
        totalPurchases >= 150000 -> 10
        totalPurchases >= 50000 -> 5
        else -> 0
    }
}
