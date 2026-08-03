package com.sho.ecommerce.data.model

import com.google.gson.annotations.SerializedName

/**
 * User Data Model
 * Updated for ReqRes API compatibility
 */
data class User(
    val id: Int,
    val email: String,
    @SerializedName("first_name") val firstName: String,
    @SerializedName("last_name") val lastName: String,
    @SerializedName("avatar") val username: String, // Mapping avatar to username for UI display
    val avatar: String
)

data class Name(
    val firstname: String,
    val lastname: String
)

data class Address(
    val city: String,
    val street: String,
    val number: Int,
    val zipcode: String
)
