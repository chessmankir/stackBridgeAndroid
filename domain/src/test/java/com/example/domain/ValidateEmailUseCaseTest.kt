package com.example.domain

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidateEmailUseCaseTest {
    private val validate = ValidateEmailUseCase()

    @Test fun validEmailAccepted() = assertTrue(validate("test@example.com"))
    @Test fun missingDomainRejected() = assertFalse(validate("test@example"))
    @Test fun cyrillicRejected() = assertFalse(validate("тест@example.com"))
}
