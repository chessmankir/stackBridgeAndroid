package com.example.stackbridgeandroid.presentation.login

import androidx.lifecycle.ViewModel
import com.example.domain.usecase.ValidateEmailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class LoginState(
    val email: String = "",
    val password: String = "",
    val loginEnabled: Boolean = false
)

class LoginViewModel(
    private val validateEmail: ValidateEmailUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    fun changeEmail(email: String) = update(email = email)

    fun changePassword(password: String) = update(password = password)

    private fun update(
        email: String = _state.value.email,
        password: String = _state.value.password
    ) {
        _state.value = LoginState(
            email = email,
            password = password,
            loginEnabled = validateEmail(email) && password.isNotEmpty()
        )
    }
}
