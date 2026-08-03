package com.sho.ecommerce.data.api

import com.sho.ecommerce.data.model.Product
import com.sho.ecommerce.data.model.User
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Wrapper for ReqRes list responses
 */
data class ReqResListResponse<T>(
    val data: List<T>
)

/**
 * Wrapper for ReqRes single object responses
 */
data class ReqResResponse<T>(
    val data: T
)

/**
 * Retrofit API Interface - Data Layer
 * Updated to use ReqRes public API endpoints.
 */
interface ProductApi {

    @GET("api/unknown")
    suspend fun getProducts(): ReqResListResponse<Product>

    @GET("api/unknown")
    suspend fun getCategories(): ReqResListResponse<Product> // Using resources as categories for now

    @GET("api/users")
    suspend fun getUsers(): ReqResListResponse<User>

    @GET("api/unknown/{id}")
    suspend fun getProductDetail(
        @Path("id") id: Int
    ): ReqResResponse<Product>

    @GET("api/users/{id}")
    suspend fun getUserDetail(@Path("id") id: Int): ReqResResponse<User>
}
