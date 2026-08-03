package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case - Part of Domain Layer
 * Encapsulates the logic of fetching product categories.
 */
class GetCategoriesUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<Resource<List<String>>> {
        return repository.getCategories()
    }
}
