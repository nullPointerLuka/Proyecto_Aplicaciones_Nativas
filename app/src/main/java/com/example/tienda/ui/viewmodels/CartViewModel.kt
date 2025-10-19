package com.example.tienda.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.tienda.models.Product

class CartViewModel : ViewModel() {

    private val _cartItems = MutableLiveData<MutableList<Product>>(mutableListOf())
    val cartItems: LiveData<MutableList<Product>> get() = _cartItems

    fun addToCart(product: Product) {
        val current = _cartItems.value ?: mutableListOf()

        // 🔍 Buscar si ya existe
        val existing = current.find { it.name == product.name }
        if (existing != null) {
            existing.quantity += 1 // 👈 aumentar cantidad
        } else {
            // 👇 si no existe, lo agregamos con cantidad 1
            val newProduct = product.copy(quantity = 1)
            current.add(newProduct)
        }

        _cartItems.value = current
    }

    fun removeFromCart(product: Product) {
        val current = _cartItems.value ?: mutableListOf()
        val existing = current.find { it.name == product.name }

        if (existing != null) {
            if (existing.quantity > 1) {
                existing.quantity -= 1 // 👈 restar cantidad
            } else {
                current.remove(existing) // 👈 eliminar si llega a 0
            }
            _cartItems.value = current
        }
    }

    fun clearCart() {
        _cartItems.value = mutableListOf()
    }

    fun getTotal(): Double =
        _cartItems.value?.sumOf { it.price * it.quantity } ?: 0.0
}
