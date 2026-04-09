package com.juanv.eam.actividadlistas

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class ProductViewModel : ViewModel() {

    val products = mutableStateListOf<Product>()

    fun addProduct(product: Product) {
        products.add(product)
    }
}