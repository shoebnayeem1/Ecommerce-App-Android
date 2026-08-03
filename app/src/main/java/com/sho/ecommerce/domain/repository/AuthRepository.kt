package com.sho.ecommerce.domain.repository

import com.sho.ecommerce.data.model.ApiResponse
import com.sho.ecommerce.data.model.AuthResponse
import com.sho.ecommerce.data.model.LoginRequest
import com.sho.ecommerce.data.model.RegisterRequest
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow

/**
 * Repository Interface:
 * This defines all authentication-related operations.
 *
 * Responsibilities:
 * - Acts as a single source of truth for authentication
 * - Abstracts data layer (API, local storage, etc.)
 *
 * Note:
 * - Implementation is written in AuthRepositoryImpl
 * - ViewModel -> UseCase -> Repository -> API
 */
interface AuthRepository {
    fun login(request: LoginRequest): Flow<Resource<AuthResponse>>
    fun register(request: RegisterRequest): Flow<Resource<AuthResponse>>
    suspend fun logout()
    fun isUserLoggedIn(): Flow<Boolean>
}
