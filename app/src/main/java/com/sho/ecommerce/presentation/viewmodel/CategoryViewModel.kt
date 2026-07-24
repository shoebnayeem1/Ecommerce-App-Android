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

data class CategoryState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null
)
/*
* 6. Create ViewModel
* */
@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CategoryState())
    val state: StateFlow<CategoryState> = _state.asStateFlow()

    fun getProductsByCategory(category: String) {
        viewModelScope.launch {
            repository.getProductsByCategory(category).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = CategoryState(isLoading = true)
                    }
                    is Resource.Success -> {
                        _state.value = CategoryState(products = result.data)
                    }
                    is Resource.Error -> {
                        _state.value = CategoryState(error = result.message)
                    }
                }
            }
        }
    }
}
