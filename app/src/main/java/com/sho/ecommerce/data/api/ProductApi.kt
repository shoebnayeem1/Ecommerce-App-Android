package com.sho.ecommerce.data.api

import com.sho.ecommerce.data.model.Product
import com.sho.ecommerce.data.model.Cart
import com.sho.ecommerce.data.model.User
import retrofit2.http.GET
import retrofit2.http.Path

/*
* 2-Create for API INTERFACE
* Description : suspend → coroutine ke liye (background thread)
* */

interface ProductApi {

    @GET("products")
    suspend fun getProducts(): List<Product>

    @GET("products/categories")
    suspend fun getCategories(): List<String>

    @GET("products/category/{category}")
    suspend fun getProductsByCategory(
        @Path("category") category: String
    ): List<Product>

    @GET("products/{id}")
    suspend fun getProductDetail(
        @Path("id") id: Int
    ): Product

    @GET("carts")
    suspend fun getCarts(): List<Cart>

    @GET("users")
    suspend fun getUsers(): List<User>

    @GET("products?limit=5")
    suspend fun getLimitedProducts(): List<Product>

    @GET("products?sort=desc")
    suspend fun getSortedProducts(): List<Product>

    @GET("carts/user/{id}")
    suspend fun getUserCart(@Path("id") id: Int): List<Cart>

    @GET("users/{id}")
    suspend fun getUserDetail(@Path("id") id: Int): User
}