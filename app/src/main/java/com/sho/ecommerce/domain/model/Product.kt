package com.sho.ecommerce.domain.model

/**
 * Domain model for a Product.
 */
data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String
)
