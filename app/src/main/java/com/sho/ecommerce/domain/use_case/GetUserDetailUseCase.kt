package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.model.User
import com.sho.ecommerce.domain.repository.ProductRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case to fetch user profile details.
 */
class GetUserDetailUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(userId: Int): Flow<Resource<User>> {
        return repository.getUserDetail(userId)
    }
}
