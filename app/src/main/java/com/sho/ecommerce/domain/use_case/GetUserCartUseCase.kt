package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.model.Cart
import com.sho.ecommerce.domain.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case to fetch a specific user's cart.
 */
class GetUserCartUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(userId: Int): Flow<Resource<List<Cart>>> {
        return repository.getUserCart(userId)
    }
}
