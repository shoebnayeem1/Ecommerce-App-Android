package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.data.model.AuthResponse
import com.sho.ecommerce.data.model.LoginRequest
import com.sho.ecommerce.domain.repository.AuthRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
/**
 * UseCase layer:
 * This class acts as a bridge between ViewModel and Repository.
 * It executes the login operation by calling the AuthRepository.
 *
 * Note:
 * - We usually create two classes in Repository layer:
 *   1. AuthRepository (Interface)
 *   2. AuthRepositoryImpl (Implementation)
 */
class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(request: LoginRequest): Flow<Resource<AuthResponse>> {
        return repository.login(request)
    }
}
