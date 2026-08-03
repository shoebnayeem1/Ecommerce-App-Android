package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.model.Product
import com.sho.ecommerce.domain.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case - Part of Domain Layer
 * Encapsulates the logic of fetching all products.
 */
class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<Resource<List<Product>>> {
        return repository.getProducts()
    }
}
