package com.sho.ecommerce.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.data.model.AuthResponse
import com.sho.ecommerce.data.model.LoginRequest
import com.sho.ecommerce.data.model.RegisterRequest
import com.sho.ecommerce.domain.use_case.LoginUseCase
import com.sho.ecommerce.domain.use_case.LogoutUseCase
import com.sho.ecommerce.domain.use_case.RegisterUseCase
import com.sho.ecommerce.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _loginState = MutableStateFlow<Resource<AuthResponse>?>(null)
    val loginState: StateFlow<Resource<AuthResponse>?> = _loginState.asStateFlow()

    private val _registerState = MutableStateFlow<Resource<AuthResponse>?>(null)
    val registerState: StateFlow<Resource<AuthResponse>?> = _registerState.asStateFlow()

    fun login(request: LoginRequest) {
        loginUseCase(request).onEach { result ->
            _loginState.value = result
        }.launchIn(viewModelScope)
    }

    fun register(request: RegisterRequest) {
        registerUseCase(request).onEach { result ->
            _registerState.value = result
        }.launchIn(viewModelScope)
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
        }
    }

    fun resetStates() {
        _loginState.value = null
        _registerState.value = null
    }
}
