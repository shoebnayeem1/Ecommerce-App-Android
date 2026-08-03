package com.sho.ecommerce.domain.repository

import com.sho.ecommerce.domain.model.CartItem
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for cart operations.
 */
interface CartRepository {
    /**
     * Observes the list of cart items from the local database.
     */
    fun getCartItems(): Flow<Resource<List<CartItem>>>

    /**
     * Adds an item to the cart or updates quantity if it already exists.
     */
    suspend fun addToCart(cartItem: CartItem)

    /**
     * Removes an item from the cart.
     */
    suspend fun removeFromCart(productId: Int)

    /**
     * Updates the quantity of a cart item.
     */
    suspend fun updateQuantity(productId: Int, quantity: Int)

    /**
     * Clears all items from the cart.
     */
    suspend fun clearCart()
}
