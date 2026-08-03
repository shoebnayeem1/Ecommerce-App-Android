package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.repository.CartRepository
import javax.inject.Inject

/**
 * Use case to remove an item from the cart.
 */
class RemoveFromCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(productId: Int) {
        repository.removeFromCart(productId)
    }
}
