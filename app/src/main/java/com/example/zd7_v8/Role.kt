package com.example.zd7_v8

/**
 * Роли пользователя приложения.
 */
object Role {

    const val WORKER = "worker"
    const val CLIENT = "client"
    const val SUPPLIER = "supplier"

    fun title(role: String?): String = when (role) {
        CLIENT -> "Клиент"
        SUPPLIER -> "Поставщик"
        else -> "Работник производства"
    }

    fun titles(): Array<String> = arrayOf(
        "Работник производства",
        "Клиент",
        "Поставщик"
    )

    fun valueAt(position: Int): String = when (position) {
        1 -> CLIENT
        2 -> SUPPLIER
        else -> WORKER
    }
}
