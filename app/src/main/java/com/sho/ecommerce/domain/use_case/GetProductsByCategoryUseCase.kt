package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.model.Product
import com.sho.ecommerce.domain.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case to fetch products by category.
 */
class GetProductsByCategoryUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(category: String): Flow<Resource<List<Product>>> {
        return repository.getProductsByCategory(category)
    }
}
