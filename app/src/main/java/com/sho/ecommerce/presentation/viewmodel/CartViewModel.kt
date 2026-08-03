package com.sho.ecommerce.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.domain.model.CartItem
import com.sho.ecommerce.domain.model.Product
import com.sho.ecommerce.domain.use_case.AddToCartUseCase
import com.sho.ecommerce.domain.use_case.GetCartItemsUseCase
import com.sho.ecommerce.domain.use_case.RemoveFromCartUseCase
import com.sho.ecommerce.domain.use_case.UpdateCartQuantityUseCase
import com.sho.ecommerce.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI State for the Cart Screen.
 */
data class CartState(
    val isLoading: Boolean = false,
    val cartItems: List<CartItem> = emptyList(),
    val error: String? = null
)

/**
 * ViewModel for managing cart operations and UI state.
 */
@HiltViewModel
class CartViewModel @Inject constructor(
    private val getCartItemsUseCase: GetCartItemsUseCase,
    private val addToCartUseCase: AddToCartUseCase,
    private val removeFromCartUseCase: RemoveFromCartUseCase,
    private val updateCartQuantityUseCase: UpdateCartQuantityUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CartState())
    val state: StateFlow<CartState> = _state.asStateFlow()

    init {
        loadCart()
    }

    /**
     * Observes cart items from the local database.
     */
    fun loadCart() {
        getCartItemsUseCase()
            .onEach { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _state.update { it.copy(isLoading = true) }
                    }
                    is Resource.Success -> {
                        _state.update { 
                            it.copy(
                                cartItems = resource.data,
                                isLoading = false,
                                error = null
                            )
                        }
                    }
                    is Resource.Error -> {
                        _state.update { 
                            it.copy(
                                isLoading = false,
                                error = resource.message
                            )
                        }
                    }
                }
            }
            .catch { e ->
                _state.update { 
                    it.copy(
                        isLoading = false,
                        error = e.localizedMessage ?: "An unexpected error occurred"
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    /**
     * Adds a product to the cart.
     */
    fun addToCart(product: Product) {
        viewModelScope.launch {
            val cartItem = CartItem(
                productId = product.id,
                title = product.title,
                price = product.price,
                image = product.image,
                quantity = 1,
                category = product.category
            )
            addToCartUseCase(cartItem)
        }
    }

    /**
     * Removes an item from the cart.
     */
    fun removeFromCart(productId: Int) {
        viewModelScope.launch {
            removeFromCartUseCase(productId)
        }
    }

    /**
     * Increments the quantity of an item.
     */
    fun incrementQuantity(productId: Int, currentQuantity: Int) {
        viewModelScope.launch {
            updateCartQuantityUseCase(productId, currentQuantity + 1)
        }
    }

    /**
     * Decrements the quantity of an item.
     */
    fun decrementQuantity(productId: Int, currentQuantity: Int) {
        viewModelScope.launch {
            if (currentQuantity > 1) {
                updateCartQuantityUseCase(productId, currentQuantity - 1)
            } else {
                removeFromCartUseCase(productId)
            }
        }
    }

    /**
     * Calculates the total price of all items in the cart.
     */
    fun calculateTotal(): Double {
        return _state.value.cartItems.sumOf { it.price * it.quantity }
    }
}
