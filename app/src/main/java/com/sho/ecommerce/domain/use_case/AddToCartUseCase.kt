package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.model.CartItem
import com.sho.ecommerce.domain.repository.CartRepository
import javax.inject.Inject

/**
 * Use case to add an item to the cart.
 */
class AddToCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(cartItem: CartItem) {
        repository.addToCart(cartItem)
    }
}
