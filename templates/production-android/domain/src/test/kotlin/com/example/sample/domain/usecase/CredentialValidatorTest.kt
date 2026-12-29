package com.example.sample.domain.usecase

import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class CredentialValidatorTest {
    @Test fun validateEmail_commonValidAddresses_accepted() {
        listOf("a@b.co", "pat.o'brien@example.com", "first.last+tag@sub.example.org", "x_y@ex-ample.io").forEach { assertNull(it, CredentialValidator.validateEmail(it)) }
    }

    @Test fun validateEmail_invalidAddresses_rejected() {
        listOf("", "plain", "@no.local", "a@", "a@b", "a b@c.de", "a@.com").forEach { assertNotNull(it, CredentialValidator.validateEmail(it)) }
    }

    @Test fun validateEmail_overlongAddress_rejected() {
        assertNotNull(CredentialValidator.validateEmail("a".repeat(250) + "@b.co"))
    }

    @Test fun validatePassword_boundary() {
        assertNotNull(CredentialValidator.validatePassword("1234567"))
        assertNull(CredentialValidator.validatePassword("12345678"))
    }
}
