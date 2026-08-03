package com.sho.ecommerce.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.domain.model.User
import com.sho.ecommerce.domain.use_case.GetUserDetailUseCase
import com.sho.ecommerce.utils.Resource
import com.sho.ecommerce.utils.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UserState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val profileImage: String? = null,
    val error: String? = null
)

/**
 * UserViewModel - Manages User Profile data.
 */
@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUserDetailUseCase: GetUserDetailUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private companion object {
        const val TAG = "UserViewModel"
    }

    private val _state = MutableStateFlow(UserState())
    val state: StateFlow<UserState> = _state.asStateFlow()

    init {
        observeProfileImage()
    }

    private fun observeProfileImage() {
        viewModelScope.launch {
            sessionManager.getProfileImage.collectLatest { uri ->
                _state.value = _state.value.copy(profileImage = uri)
            }
        }
    }

    fun saveProfileImage(uri: String) {
        viewModelScope.launch {
            sessionManager.saveProfileImage(uri)
        }
    }

    fun getUserDetail(id: Int) {
        Log.d(TAG, "getUserDetail: Requested for User ID: $id")
        viewModelScope.launch {
            getUserDetailUseCase(id).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = UserState(isLoading = true)
                    }
                    is Resource.Success -> {
                        Log.d(TAG, "getUserDetail: Success for User ID: $id")
                        _state.value = UserState(user = result.data)
                    }
                    is Resource.Error -> {
                        Log.e(TAG, "getUserDetail: Error for User ID $id: ${result.message}")
                        _state.value = UserState(error = result.message)
                    }
                }
            }
        }
    }
}
