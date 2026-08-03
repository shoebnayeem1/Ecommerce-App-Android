package com.sho.ecommerce.data.repository

import android.util.Log
import com.sho.ecommerce.data.local.dao.CartDao
import com.sho.ecommerce.data.local.entity.CartEntity
import com.sho.ecommerce.data.mapper.toDomain
import com.sho.ecommerce.data.mapper.toEntity
import com.sho.ecommerce.domain.model.CartItem
import com.sho.ecommerce.domain.repository.CartRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of CartRepository using Room database.
 */
@Singleton
class CartRepositoryImpl @Inject constructor(
    private val cartDao: CartDao
) : CartRepository {

    private companion object {
        const val TAG = "DB_OPERATION"
    }

    override fun getCartItems(): Flow<Resource<List<CartItem>>> {
        return cartDao.getAllCartItems()
            .map { entities ->
                Resource.Success(entities.map { it.toDomain() }) as Resource<List<CartItem>>
            }
            .onStart { emit(Resource.Loading()) }
    }

    override suspend fun addToCart(cartItem: CartItem) {
        Log.d(TAG, "Adding to cart: $cartItem")
        val existingItem = cartDao.getCartItemById(cartItem.productId)
        if (existingItem != null) {
            val updatedItem = existingItem.copy(quantity = existingItem.quantity + cartItem.quantity)
            cartDao.updateCartItem(updatedItem)
            Log.d(TAG, "Updated existing item quantity in DB: $updatedItem")
        } else {
            cartDao.insertCartItem(cartItem.toEntity())
            Log.d(TAG, "Inserted new item into DB: $cartItem")
        }
    }

    override suspend fun removeFromCart(productId: Int) {
        Log.d(TAG, "Removing from cart: productId=$productId")
        cartDao.deleteCartItemById(productId)
    }

    override suspend fun updateQuantity(productId: Int, quantity: Int) {
        Log.d(TAG, "Updating quantity: productId=$productId, quantity=$quantity")
        val existingItem = cartDao.getCartItemById(productId)
        if (existingItem != null) {
            if (quantity <= 0) {
                cartDao.deleteCartItemById(productId)
                Log.d(TAG, "Quantity <= 0, removed item: productId=$productId")
            } else {
                val updatedItem = existingItem.copy(quantity = quantity)
                cartDao.updateCartItem(updatedItem)
                Log.d(TAG, "Updated quantity in DB: $updatedItem")
            }
        }
    }

    override suspend fun clearCart() {
        Log.d(TAG, "Clearing cart")
        cartDao.clearCart()
    }
}
