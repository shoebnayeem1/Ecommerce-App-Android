package com.sho.ecommerce.domain.use_case

import com.sho.ecommerce.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/*
* Here get value from AuthRepository class
* */
class CheckSessionUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(): Flow<Boolean> {
        return repository.isUserLoggedIn()
    }
}
