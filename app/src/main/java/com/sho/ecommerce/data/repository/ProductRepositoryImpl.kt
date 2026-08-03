package com.sho.ecommerce.data.repository

import com.sho.ecommerce.data.api.ProductApi
import com.sho.ecommerce.data.mapper.toDomain
import com.sho.ecommerce.domain.model.Cart
import com.sho.ecommerce.domain.model.Product
import com.sho.ecommerce.domain.model.User
import com.sho.ecommerce.domain.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton


/*
* This class get data from api or hard coded data and send to ProductRepository.kt class and that class send to useCase class and useCase class send to Model class and model class send to ui class
* */
@Singleton
class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApi,
) : ProductRepository {

    private companion object {
        const val TAG = "ProductRepositoryImpl"
    }

    // High quality dummy data with Reliable Unsplash images
    private val dummyProducts = listOf(
        Product(1, "Premium Cotton T-Shirt", 599.0, "High quality cotton shirt", "Fashion", "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?q=80&w=500&auto=format&fit=crop"),
        Product(2, "Wireless Headphones", 2499.0, "Noise cancelling over-ear headphones", "Electronics", "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?q=80&w=500&auto=format&fit=crop"),
        Product(3, "Smart Watch", 3999.0, "Fitness tracker with AMOLED display", "Electronics", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?q=80&w=500&auto=format&fit=crop"),
        Product(4, "Leather Wallet", 899.0, "Genuine leather slim wallet", "Accessories", "https://images.unsplash.com/photo-1627123424574-724758594e93?q=80&w=500&auto=format&fit=crop"),
        Product(5, "Running Shoes", 1899.0, "Lightweight breathable mesh shoes", "Fashion", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?q=80&w=500&auto=format&fit=crop"),
        Product(6, "Blue Denim Jacket", 1299.0, "Classic blue denim jacket", "Fashion", "https://images.unsplash.com/photo-1576995853123-5a10305d93c0?q=80&w=500&auto=format&fit=crop"),
        Product(7, "Casual Backpack", 999.0, "Durable everyday backpack", "Accessories", "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?q=80&w=500&auto=format&fit=crop"),
        Product(8, "Gaming Mouse", 1499.0, "RGB high precision gaming mouse", "Electronics", "https://images.unsplash.com/photo-1527814732934-9ad92a19eac8?q=80&w=500&auto=format&fit=crop"),
        Product(9, "Casual Shirt", 799.0, "Modern fit casual shirt", "Fashion", "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?q=80&w=500&auto=format&fit=crop"),
        Product(10, "Digital Camera", 15999.0, "High resolution compact camera", "Electronics", "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?q=80&w=500&auto=format&fit=crop")
    )

    private val dummyUser = User(
        id = 1,
        email = "shoeb.dev@gmail.com",
        firstName = "Shoeb",
        lastName = "Nayeem",
        username = "shoebnayeem",
        avatar = "https://reqres.in/img/faces/1-image.jpg"
    )

    override fun getProducts(): Flow<Resource<List<Product>>> = flow {
        emit(Resource.Loading())
        try {
            // In a real production app, we would call the API here:
            // val response = api.getProducts()
            // val products = response.data.map { it.toDomain() }
            // emit(Resource.Success(products))
            
            // ReqRes doesn't have real products, so we always use dummy data for better UX
            emit(Resource.Success(dummyProducts))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            emit(Resource.Success(dummyProducts))
        }
    }

    override fun getCategories(): Flow<Resource<List<String>>> = flow {
        emit(Resource.Loading())
        emit(Resource.Success(listOf("Electronics", "Fashion", "Accessories", "Home", "Sports", "Books", "Beauty", "Toys")))
    }

    override fun getProductsByCategory(category: String): Flow<Resource<List<Product>>> = flow {
        emit(Resource.Loading())
        val filtered = dummyProducts.filter { it.category.equals(category, ignoreCase = true) }
        emit(Resource.Success(filtered.ifEmpty { dummyProducts }))
    }

    override fun getProductDetail(id: Int): Flow<Resource<Product>> = flow {
        emit(Resource.Loading())
        val dummy = dummyProducts.find { it.id == id } ?: dummyProducts.first()
        emit(Resource.Success(dummy))
    }

    override fun getCarts(): Flow<Resource<List<Cart>>> = flow {
        emit(Resource.Loading())
        emit(Resource.Success(emptyList()))
    }

    override fun getUsers(): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loading())
        emit(Resource.Success(listOf(dummyUser)))
    }

    override fun getUserDetail(id: Int): Flow<Resource<User>> = flow {
        emit(Resource.Loading())
        emit(Resource.Success(dummyUser))
    }

    override fun getUserCart(id: Int): Flow<Resource<List<Cart>>> = flow {
        emit(Resource.Loading())
        emit(Resource.Success(emptyList()))
    }
}
