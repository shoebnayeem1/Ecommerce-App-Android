package com.sho.ecommerce.data.model

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    val token: String? = null,
    val id: Int? = null,
    val error: String? = null
)
