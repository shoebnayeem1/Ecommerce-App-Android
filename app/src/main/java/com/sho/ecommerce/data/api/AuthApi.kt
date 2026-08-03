package com.sho.ecommerce.data.api

import com.sho.ecommerce.data.model.AuthResponse
import com.sho.ecommerce.data.model.LoginRequest
import com.sho.ecommerce.data.model.RegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("api/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>

    @POST("api/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<AuthResponse>
}
