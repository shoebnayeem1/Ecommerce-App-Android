package com.sho.ecommerce.domain.model

/**
 * Domain model for a User.
 */
data class User(
    val id: Int,
    val email: String,
    val firstName: String,
    val lastName: String,
    val username: String,
    val avatar: String
)
