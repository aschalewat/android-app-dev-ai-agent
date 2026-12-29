package com.example.sample.domain.usecase

import com.example.sample.domain.model.Session
import com.example.sample.domain.repository.AuthRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveSessionUseCase @Inject constructor(private val repository: AuthRepository) {
    operator fun invoke(): Flow<Session?> = repository.session
}
