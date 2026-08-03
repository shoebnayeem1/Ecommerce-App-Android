package com.sho.ecommerce.domain.model

/**
 * Domain model for a Cart (from API).
 */
data class Cart(
    val id: Int,
    val userId: Int,
    val date: String,
    val products: List<CartProduct>
)

data class CartProduct(
    val productId: Int,
    val quantity: Int
)
