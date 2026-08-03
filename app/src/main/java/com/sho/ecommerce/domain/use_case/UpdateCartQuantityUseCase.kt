package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.repository.CartRepository
import javax.inject.Inject

/**
 * Use case to update the quantity of an item in the cart.
 */
class UpdateCartQuantityUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(productId: Int, quantity: Int) {
        repository.updateQuantity(productId, quantity)
    }
}
