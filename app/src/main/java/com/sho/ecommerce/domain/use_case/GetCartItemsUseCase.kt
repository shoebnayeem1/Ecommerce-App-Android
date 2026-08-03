package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.model.CartItem
import com.sho.ecommerce.domain.repository.CartRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case to get all items from the cart.
 */
class GetCartItemsUseCase @Inject constructor(
    private val repository: CartRepository
) {
    operator fun invoke(): Flow<Resource<List<CartItem>>> {
        return repository.getCartItems()
    }
}
