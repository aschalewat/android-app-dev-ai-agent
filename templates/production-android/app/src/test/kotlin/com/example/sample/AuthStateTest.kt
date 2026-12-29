package com.example.sample

import org.junit.Assert.assertNotEquals
import org.junit.Test

class AuthStateTest {
    @Test fun states_areDistinct() {
        assertNotEquals(AuthState.Unknown, AuthState.SignedOut)
        assertNotEquals(AuthState.SignedOut, AuthState.SignedIn)
    }
}
