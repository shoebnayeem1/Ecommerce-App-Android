package com.sho.ecommerce.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.data.model.Product
import com.sho.ecommerce.data.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProductDetailState(
    val isLoading: Boolean = false,
    val product: Product? = null,
    val error: String? = null
)
/*
* 6. Create ViewModel
* */
@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProductDetailState())
    val state: StateFlow<ProductDetailState> = _state.asStateFlow()

    fun getProductDetail(id: Int) {
        viewModelScope.launch {
            repository.getProductDetail(id).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = ProductDetailState(isLoading = true)
                    }
                    is Resource.Success -> {
                        _state.value = ProductDetailState(product = result.data)
                    }
                    is Resource.Error -> {
                        _state.value = ProductDetailState(error = result.message)
                    }
                }
            }
        }
    }
}
