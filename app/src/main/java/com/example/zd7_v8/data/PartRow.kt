package com.example.zd7_v8.data

/**
 * Строка для списка деталей с группировкой по типу детали.
 */
data class PartRow(
    var id: Int = 0,
    var name: String = "",
    var material: String = "",
    var weight: Double = 0.0,
    var diameter: Double = 0.0,
    var price: Double = 0.0,
    var typeName: String = "",
    var supplierNames: String? = null
)
