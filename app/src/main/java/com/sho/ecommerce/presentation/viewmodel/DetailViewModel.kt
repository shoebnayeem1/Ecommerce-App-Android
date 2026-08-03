package com.sho.ecommerce.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.domain.model.Product
import com.sho.ecommerce.domain.use_case.GetProductDetailUseCase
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

/**
 * DetailViewModel - Manages State for Product Detail Screen.
 */
@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getProductDetailUseCase: GetProductDetailUseCase
) : ViewModel() {

    private companion object {
        const val TAG = "DetailViewModel"
    }

    private val _state = MutableStateFlow(ProductDetailState())
    val state: StateFlow<ProductDetailState> = _state.asStateFlow()

    fun getProductDetail(id: Int) {
        Log.d(TAG, "getProductDetail: Requesting product ID: $id")
        viewModelScope.launch {
            getProductDetailUseCase(id).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = ProductDetailState(isLoading = true)
                    }
                    is Resource.Success -> {
                        Log.d(TAG, "getProductDetail: Success for ID: $id")
                        _state.value = ProductDetailState(product = result.data)
                    }
                    is Resource.Error -> {
                        Log.e(TAG, "getProductDetail: Error for ID $id: ${result.message}")
                        _state.value = ProductDetailState(error = result.message)
                    }
                }
            }
        }
    }
}
