package com.example.zd7_v8

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

/**
 * Форматирование чисел и цен для вывода на экран.
 */
object Format {

    private fun symbols(): DecimalFormatSymbols {
        val symbols = DecimalFormatSymbols(Locale.forLanguageTag("ru-RU"))
        symbols.groupingSeparator = ' '
        return symbols
    }

    @JvmStatic
    fun money(value: Double): String = DecimalFormat("#,##0", symbols()).format(value) + " ₽"

    @JvmStatic
    fun number(value: Double): String = DecimalFormat("#,##0.##", symbols()).format(value)
}
