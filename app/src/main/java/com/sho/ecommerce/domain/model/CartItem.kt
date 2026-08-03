package com.sho.ecommerce.domain.model

/**
 * Domain model for a cart item.
 */
data class CartItem(
    val productId: Int,
    val title: String,
    val price: Double,
    val image: String,
    val quantity: Int,
    val category: String
)
