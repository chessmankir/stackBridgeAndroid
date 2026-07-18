package com.example.domain.usecase

class ValidateEmailUseCase {
    operator fun invoke(email: String): Boolean = EMAIL.matches(email) && email.none { it in CYRILLIC }

    companion object {
        private val EMAIL = Regex("^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@[A-Za-z0-9-]+(?:\\.[A-Za-z0-9-]+)+$")
        private val CYRILLIC = '\u0400'..'\u052F'
    }
}
