package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.data.model.AuthResponse
import com.sho.ecommerce.data.model.RegisterRequest
import com.sho.ecommerce.domain.repository.AuthRepository
import com.sho.ecommerce.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(request: RegisterRequest): Flow<Resource<AuthResponse>> {
        return repository.register(request)
    }
}
