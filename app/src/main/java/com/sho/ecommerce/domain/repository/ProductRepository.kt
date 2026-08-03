package com.sho.ecommerce.domain.repository

import com.sho.ecommerce.domain.model.Cart
import com.sho.ecommerce.domain.model.Product
import com.sho.ecommerce.domain.model.User
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow

/**
 * Repository Interface - Defined in Domain Layer
 * This defines 'what' the data source should provide without knowing 'how' (API/Database).
 */
interface ProductRepository {
    fun getProducts(): Flow<Resource<List<Product>>>
    fun getCategories(): Flow<Resource<List<String>>>
    fun getProductsByCategory(category: String): Flow<Resource<List<Product>>>
    fun getProductDetail(id: Int): Flow<Resource<Product>>
    fun getCarts(): Flow<Resource<List<Cart>>>
    fun getUsers(): Flow<Resource<List<User>>>
    fun getUserDetail(id: Int): Flow<Resource<User>>
    fun getUserCart(id: Int): Flow<Resource<List<Cart>>>
}
