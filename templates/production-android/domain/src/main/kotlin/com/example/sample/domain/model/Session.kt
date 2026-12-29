package com.example.sample.domain.model

/** Authenticated session as seen by the UI. Tokens are intentionally NOT part of the domain model. */
data class Session(val userId: String, val email: String)
