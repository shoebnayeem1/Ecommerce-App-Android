package com.sho.ecommerce.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.domain.model.Product
import com.sho.ecommerce.domain.use_case.GetProductsByCategoryUseCase
import com.sho.ecommerce.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class CategoryState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val wishlistedProductIds: Set<Int> = emptySet(),
    val error: String? = null
)

/**
 * CategoryViewModel - Handles products by category.
 */
@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val getProductsByCategoryUseCase: GetProductsByCategoryUseCase
) : ViewModel() {

    private companion object {
        const val TAG = "CategoryViewModel"
    }

    private val _state = MutableStateFlow(CategoryState())
    val state: StateFlow<CategoryState> = _state.asStateFlow()

    fun getProductsByCategory(category: String) {
        Log.d(TAG, "getProductsByCategory: Requested for $category")
        viewModelScope.launch {
            getProductsByCategoryUseCase(category).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = CategoryState(isLoading = true)
                    }
                    is Resource.Success -> {
                        Log.d(TAG, "getProductsByCategory: Success for $category")
                        _state.value = CategoryState(products = result.data)
                    }
                    is Resource.Error -> {
                        Log.e(TAG, "getProductsByCategory: Error for $category: ${result.message}")
                        _state.value = CategoryState(error = result.message)
                    }
                }
            }
        }
    }

    fun toggleWishlist(productId: Int) {
        _state.update { currentState ->
            val currentWishlist = currentState.wishlistedProductIds.toMutableSet()
            if (currentWishlist.contains(productId)) {
                currentWishlist.remove(productId)
            } else {
                currentWishlist.add(productId)
            }
            currentState.copy(wishlistedProductIds = currentWishlist)
        }
    }
}
