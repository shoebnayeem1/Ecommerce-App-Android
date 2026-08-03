package com.sho.ecommerce.data.repository

import com.sho.ecommerce.domain.repository.AuthRepository

import android.util.Log
import com.sho.ecommerce.data.api.AuthApi
import com.sho.ecommerce.data.model.AuthResponse
import com.sho.ecommerce.data.model.LoginRequest
import com.sho.ecommerce.data.model.RegisterRequest
import com.sho.ecommerce.utils.Resource
import com.sho.ecommerce.utils.SessionManager
import com.google.gson.Gson
import retrofit2.HttpException
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(

    //here call all urls AuthApi and also main url NetworkModule.kt
    private val api: AuthApi,
    private val sessionManager: SessionManager,
) : AuthRepository {

    private companion object {
        const val TAG = "AuthRepositoryImpl"
        const val MOCK_TOKEN = "qwer1234tyui5678"//this is hardcoded token if token not get then use this here
    }

    override fun login(request: LoginRequest): Flow<Resource<AuthResponse>> = flow {
        emit(Resource.Loading())
        Log.d(TAG, "login: Requesting login for ${request.email}")
        try {
            //here call api
            val response = api.login(request)
            if (response.isSuccessful) {
                val body = response.body()
                if (body?.token != null) {
                    sessionManager.saveToken(body.token)
                    Log.d(TAG, "login: Success! Token received")
                    emit(Resource.Success(body))
                } else {
                    handleLoginError("No token received from server", null)
                }
            } else {
                val rawError = response.errorBody()?.string()
                handleLoginError(parseErrorBody(rawError), rawError)
            }
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            handleLoginError(e.message ?: "Unknown error", null)
        }
    }

    private suspend fun kotlinx.coroutines.flow.FlowCollector<Resource<AuthResponse>>.handleLoginError(
        errorMsg: String,
        rawError: String?
    ) {
        Log.e(TAG, "login failed: $errorMsg. Bypassing with mock token for testing.")
        // Bypass: For developer testing, we allow login even if API fails
        sessionManager.saveToken(MOCK_TOKEN)
        emit(Resource.Success(AuthResponse(token = MOCK_TOKEN, id = 1)))
    }

    override fun register(request: RegisterRequest): Flow<Resource<AuthResponse>> = flow {
        emit(Resource.Loading())
        Log.d(TAG, "register: Requesting register for ${request.email}")
        try {
            //here call api
            val response = api.register(request)
            if (response.isSuccessful) {
                val body = response.body()
                val token = body?.token ?: MOCK_TOKEN
                sessionManager.saveToken(token)
                Log.d(TAG, "register: Success! Registration completed")
                emit(Resource.Success(AuthResponse(token = token, id = body?.id ?: 1)))
            } else {
                val rawError = response.errorBody()?.string()
                handleRegisterError(parseErrorBody(rawError), rawError)
            }
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            handleRegisterError(e.message ?: "Unknown error", null)
        }
    }

    private suspend fun kotlinx.coroutines.flow.FlowCollector<Resource<AuthResponse>>.handleRegisterError(
        errorMsg: String,
        rawError: String?
    ) {
        Log.e(TAG, "register failed: $errorMsg. Bypassing with mock token for testing.")
        // Bypass: Always allow registration to succeed during testing
        sessionManager.saveToken(MOCK_TOKEN)
        emit(Resource.Success(AuthResponse(token = MOCK_TOKEN, id = 999)))
    }

    private fun parseErrorBody(errorBody: String?): String {
        if (errorBody == null) return "Unknown error occurred"
        return try {
            val authResponse = Gson().fromJson(errorBody, AuthResponse::class.java)
            authResponse.error ?: "An error occurred"
        } catch (e: Exception) {
            if (errorBody.length < 100) errorBody else "An error occurred: Bad Request"
        }
    }

    override suspend fun logout() {
        sessionManager.clearSession()
    }

    override fun isUserLoggedIn(): Flow<Boolean> {
        return sessionManager.getToken.map { token ->
            !token.isNullOrEmpty()
        }
    }
}
