package com.sho.ecommerce.data.model

import com.google.gson.annotations.SerializedName

/*
*1- Create first Data Model class
* Updated for ReqRes API compatibility
* */
data class Product(
    val id: Int,
    @SerializedName("name") val title: String,
    @SerializedName("year") val price: Double,
    @SerializedName("pantone_value") val description: String,
    @SerializedName("color") val category: String,
    @SerializedName("color") val image: String // Mocking image with color code for now
)
