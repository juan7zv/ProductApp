package com.juanv.eam.actividadlistas


enum class ProductType(val label: String, val emoji: String) {
    TECH("Tecnología", "💻"),
    CLOTHING("Ropa", "👕"),
    FOOD("Alimento", "🍎"),
    HOME("Hogar", "🏠")
}

data class Product(
    val name: String,
    val price: Double,
    val type: ProductType
)