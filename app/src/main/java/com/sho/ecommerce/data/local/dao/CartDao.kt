package com.sho.ecommerce.data.local.dao

import androidx.room.*
import com.sho.ecommerce.data.local.entity.CartEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for the cart_items table.
 */
@Dao
interface CartDao {

    @Query("SELECT * FROM cart_items")
    fun getAllCartItems(): Flow<List<CartEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(cartItem: CartEntity)

    @Update
    suspend fun updateCartItem(cartItem: CartEntity)

    @Delete
    suspend fun deleteCartItem(cartItem: CartEntity)

    @Query("DELETE FROM cart_items WHERE productId = :productId")
    suspend fun deleteCartItemById(productId: Int)

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()
    
    @Query("SELECT * FROM cart_items WHERE productId = :productId")
    suspend fun getCartItemById(productId: Int): CartEntity?
}
