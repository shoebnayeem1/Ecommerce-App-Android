package com.sho.ecommerce.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.data.model.User
import com.sho.ecommerce.data.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UserState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null
)
/*
* 6. Create ViewModel
* */
@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _state = MutableStateFlow(UserState())
    val state: StateFlow<UserState> = _state.asStateFlow()

    fun getUserDetail(id: Int) {
        viewModelScope.launch {
            repository.getUserDetail(id).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = UserState(isLoading = true)
                    }
                    is Resource.Success -> {
                        _state.value = UserState(user = result.data)
                    }
                    is Resource.Error -> {
                        _state.value = UserState(error = result.message)
                    }
                }
            }
        }
    }
}
