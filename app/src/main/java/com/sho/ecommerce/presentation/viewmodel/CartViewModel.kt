package com.sho.ecommerce.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.data.model.Cart
import com.sho.ecommerce.data.model.Product
import com.sho.ecommerce.data.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CartState(
    val isLoading: Boolean = false,
    val carts: List<Cart> = emptyList(),
    val products: Map<Int, Product> = emptyMap(),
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
                        _state.value = _state.value.copy(isLoading = true)
                    }
                    is Resource.Success -> {
                        val carts = result.data
                        _state.value = _state.value.copy(carts = carts, isLoading = false)
                        fetchProductDetails(carts)
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(error = result.message, isLoading = false)
                    }
                }
            }
        }
    }

    private fun fetchProductDetails(carts: List<Cart>) {
        val productIds = carts.flatMap { it.products }.map { it.productId }.distinct()
        viewModelScope.launch {
            val productMap = mutableMapOf<Int, Product>()
            productIds.forEach { id ->
                val productResult = repository.getProductDetail(id).first { it !is Resource.Loading }
                if (productResult is Resource.Success) {
                    productResult.data?.let { product ->
                        productMap[id] = product
                    }
                }
            }
            _state.value = _state.value.copy(products = productMap)
        }
    }
}
