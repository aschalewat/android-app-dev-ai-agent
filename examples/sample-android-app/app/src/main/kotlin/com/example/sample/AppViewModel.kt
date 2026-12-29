package com.example.sample

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sample.domain.usecase.LogoutUseCase
import com.example.sample.domain.usecase.ObserveSessionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Tri-state: Unknown while the persisted session is loading, so we never flash the login screen for a signed-in user. */
sealed interface AuthState {
    data object Unknown : AuthState
    data object SignedOut : AuthState
    data object SignedIn : AuthState
}

@HiltViewModel
class AppViewModel @Inject constructor(
    observeSession: ObserveSessionUseCase,
    private val logoutUseCase: LogoutUseCase,
) : ViewModel() {
    val authState: StateFlow<AuthState> = observeSession()
        .map { if (it == null) AuthState.SignedOut else AuthState.SignedIn }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), AuthState.Unknown)

    fun logout() { viewModelScope.launch { logoutUseCase() } }

    private companion object { const val STOP_TIMEOUT_MS = 5_000L }
}
