package com.sho.ecommerce.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.domain.model.Cart
import com.sho.ecommerce.domain.model.Product
import com.sho.ecommerce.domain.model.User
import com.sho.ecommerce.domain.use_case.GetCartItemsUseCase
import com.sho.ecommerce.domain.use_case.GetCategoriesUseCase
import com.sho.ecommerce.domain.use_case.GetProductsUseCase
import com.sho.ecommerce.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI State for the Home Screen
 */
data class HomeState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val filteredProducts: List<Product> = emptyList(),
    val categories: List<String> = emptyList(),
    val carts: List<Cart> = emptyList(),
    val users: List<User> = emptyList(),
    val userName: String = "Shoeb Nayeem",
    val searchQuery: String = "",
    val cartItemCount: Int = 0,
    val wishlistedProductIds: Set<Int> = emptySet(),
    val error: String? = null
)

/**
 * ProductViewModel - Part of Presentation Layer (MVVM)
 * Communicates with the Domain layer using Use Cases.
 */
@HiltViewModel
class ProductViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getCartItemsUseCase: GetCartItemsUseCase
) : ViewModel() {

    private companion object {
        const val TAG = "ProductViewModel"
    }

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    init {
        getHomeData()
        observeCartCount()
    }

    /*
    * Here getCartItem from api and store here in model class and send to classes
    * */
    private fun observeCartCount() {
        getCartItemsUseCase()
            .onEach { resource ->
                if (resource is Resource.Success) {
                    _state.update { it.copy(cartItemCount = resource.data.sumOf { item -> item.quantity }) }
                }
            }
            .launchIn(viewModelScope)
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

    /*
    *
    * This is only for search filter call from home screen
    * */
    fun onSearchQueryChange(query: String) {
        _state.value = _state.value.copy(searchQuery = query)
        filterProducts(query)
    }

    private fun filterProducts(query: String) {
        val filtered = if (query.isEmpty()) {
            _state.value.products
        } else {
            _state.value.products.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.category.contains(query, ignoreCase = true)
            }
        }
        _state.value = _state.value.copy(filteredProducts = filtered)
    }
    /*
       * Here getProductsUseCase from api and store here in model class and send to classes
       * */
    fun getHomeData() {
        viewModelScope.launch {
            getProductsUseCase().collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isLoading = true, error = null)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            isLoading = false,
                            products = result.data,
                            filteredProducts = result.data,
                            error = null
                        )
                        loadCategories()
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }

    /**
     * Private helper to load categories after products are fetched or separately.
     * Here getCategoriesUseCase from api and store here in model class and send to classes
     */
    private fun loadCategories() {
        Log.d(TAG, "loadCategories: Triggered")
        viewModelScope.launch {
            getCategoriesUseCase().collect { result ->
                if (result is Resource.Success) {
                    Log.d(TAG, "loadCategories: Categories loaded successfully")
                    _state.value = _state.value.copy(categories = result.data)
                } else if (result is Resource.Error) {
                    Log.e(TAG, "loadCategories: Error loading categories: ${result.message}")
                }
            }
        }
    }
}
