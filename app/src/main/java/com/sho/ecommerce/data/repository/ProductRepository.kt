package com.sho.ecommerce.data.repository

import android.util.Log
import com.sho.ecommerce.data.api.ProductApi
import com.sho.ecommerce.data.model.Cart
import com.sho.ecommerce.data.model.Product
import com.sho.ecommerce.data.model.User
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

/*
* 7.Create Repository class
*
* */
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
/*
* 4.Create Repository class
*
* */
@Singleton
class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApi//call here Network and Repository Module
) : ProductRepository {

    private companion object {
        const val TAG = "ProductRepository"
    }

    override fun getProducts(): Flow<Resource<List<Product>>> = flow {
        Log.d(TAG, "getProducts: Requesting...")
        emit(Resource.Loading())
        try {
            val response = api.getProducts()
            Log.d(TAG, "getProducts: Success, items count: ${response.size}")
            emit(Resource.Success(response))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            Log.e(TAG, "getProducts: Error: ${e.message}")
            emit(Resource.Error(e.message ?: "An unknown error occurred"))
        }
    }

    override fun getCategories(): Flow<Resource<List<String>>> = flow {
        Log.d(TAG, "getCategories: Requesting...")
        emit(Resource.Loading())
        try {
            val response = api.getCategories()
            Log.d(TAG, "getCategories: Success, count: ${response.size}")
            emit(Resource.Success(response))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            Log.e(TAG, "getCategories: Error: ${e.message}")
            emit(Resource.Error(e.message ?: "An unknown error occurred"))
        }
    }

    override fun getProductsByCategory(category: String): Flow<Resource<List<Product>>> = flow {
        Log.d(TAG, "getProductsByCategory: Requesting for $category...")
        emit(Resource.Loading())
        try {
            val response = api.getProductsByCategory(category)
            Log.d(TAG, "getProductsByCategory: Success for $category, count: ${response.size}")
            emit(Resource.Success(response))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            Log.e(TAG, "getProductsByCategory: Error: ${e.message}")
            emit(Resource.Error(e.message ?: "An unknown error occurred"))
        }
    }

    override fun getProductDetail(id: Int): Flow<Resource<Product>> = flow {
        Log.d(TAG, "getProductDetail: Requesting for ID: $id...")
        emit(Resource.Loading())
        try {
            val response = api.getProductDetail(id)
            Log.d(TAG, "getProductDetail: Success for ID: $id")
            emit(Resource.Success(response))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            Log.e(TAG, "getProductDetail: Error: ${e.message}")
            emit(Resource.Error(e.message ?: "An unknown error occurred"))
        }
    }

    override fun getCarts(): Flow<Resource<List<Cart>>> = flow {
        Log.d(TAG, "getCarts: Requesting...")
        emit(Resource.Loading())
        try {
            val response = api.getCarts()
            Log.d(TAG, "getCarts: Success, count: ${response.size}")
            emit(Resource.Success(response))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            Log.e(TAG, "getCarts: Error: ${e.message}")
            emit(Resource.Error(e.message ?: "An unknown error occurred"))
        }
    }

    override fun getUsers(): Flow<Resource<List<User>>> = flow {
        Log.d(TAG, "getUsers: Requesting...")
        emit(Resource.Loading())
        try {
            val response = api.getUsers()
            Log.d(TAG, "getUsers: Success, count: ${response.size}")
            emit(Resource.Success(response))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            Log.e(TAG, "getUsers: Error: ${e.message}")
            emit(Resource.Error(e.message ?: "An unknown error occurred"))
        }
    }

    override fun getUserDetail(id: Int): Flow<Resource<User>> = flow {
        Log.d(TAG, "getUserDetail: Requesting for ID: $id...")
        emit(Resource.Loading())
        try {
            val response = api.getUserDetail(id)
            Log.d(TAG, "getUserDetail: Success for ID: $id")
            emit(Resource.Success(response))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            Log.e(TAG, "getUserDetail: Error: ${e.message}")
            emit(Resource.Error(e.message ?: "An unknown error occurred"))
        }
    }

    override fun getUserCart(id: Int): Flow<Resource<List<Cart>>> = flow {
        Log.d(TAG, "getUserCart: Requesting for User ID: $id...")
        emit(Resource.Loading())
        try {
            val response = api.getUserCart(id)
            Log.d(TAG, "getUserCart: Success for User ID: $id, count: ${response.size}")
            emit(Resource.Success(response))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            Log.e(TAG, "getUserCart: Error: ${e.message}")
            emit(Resource.Error(e.message ?: "An unknown error occurred"))
        }
    }
}
