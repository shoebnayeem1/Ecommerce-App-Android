package com.sho.ecommerce.data.model

data class ApiResponse<T>(
    val status: Boolean,
    val statusCode: Int,
    val message: String,
    val data: T? = null
)
