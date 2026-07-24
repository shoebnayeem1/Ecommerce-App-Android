package com.sho.ecommerce.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.data.model.Cart
import com.sho.ecommerce.data.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CartState(
    val isLoading: Boolean = false,
    val carts: List<Cart> = emptyList(),
    val error: String? = null
)
/*
* 6. Create ViewModel
* */
@HiltViewModel
class CartViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CartState())
    val state: StateFlow<CartState> = _state.asStateFlow()

    fun getCart(userId: Int) {
        viewModelScope.launch {
            repository.getUserCart(userId).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = CartState(isLoading = true)
                    }
                    is Resource.Success -> {
                        _state.value = CartState(carts = result.data)
                    }
                    is Resource.Error -> {
                        _state.value = CartState(error = result.message)
                    }
                }
            }
        }
    }
}
