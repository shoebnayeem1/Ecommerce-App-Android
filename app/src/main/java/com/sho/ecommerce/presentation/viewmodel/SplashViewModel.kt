package com.sho.ecommerce.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sho.ecommerce.domain.use_case.CheckSessionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

/*
* Get all values model class and send it to splash screen
* */
@HiltViewModel
class SplashViewModel @Inject constructor(
    //get value from CheeckSessionUseCase class
    private val checkSessionUseCase: CheckSessionUseCase//check heree login or not
) : ViewModel() {

    private val _isLoggedIn = MutableStateFlow<Boolean?>(null)
    val isLoggedIn: StateFlow<Boolean?> = _isLoggedIn.asStateFlow()

    init {
        checkSession()
    }

    private fun checkSession() {
        viewModelScope.launch {
            delay(2000) // Minimum splash duration
            val loggedIn = checkSessionUseCase().first()
            _isLoggedIn.value = loggedIn
        }
    }
}
