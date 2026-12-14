package com.example.zd7_v8.data

import androidx.room.Embedded

data class SupplierWithCount(
    @Embedded val supplier: Supplier,
    val partsCount: Int
)
