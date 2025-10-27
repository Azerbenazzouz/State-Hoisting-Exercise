package com.example.exercisestatehoisting.data

import java.text.NumberFormat

data class Product(
    val id: Int,
    val name: String,
    val price: Double
)

class Datasource() {
    fun getProducts(): List<Product> {
        val sampleProducts = listOf(
            Product(1, "Laptop", 999.99),
            Product(2, "Wireless Mouse", 29.99),
            Product(3, "Keyboard", 79.99),
            Product(4, "USB-C Cable", 12.99),
            Product(5, "Headphones", 149.99)
        )
        return sampleProducts
    }

    private fun formatPrice(price: Double): String {
        return NumberFormat.getCurrencyInstance().format(price)
    }

}