package com.sho.ecommerce.data.model

data class User(
    val id: Int,
    val email: String,
    val username: String,
    val name: Name? = null,
    val address: Address? = null,
    val phone: String? = null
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