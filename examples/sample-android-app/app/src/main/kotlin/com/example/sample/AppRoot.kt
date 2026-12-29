package com.example.sample

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.sample.core.designsystem.LoadingIndicator
import com.example.sample.core.navigation.DashboardRoute
import com.example.sample.core.navigation.LoginRoute
import com.example.sample.feature.authentication.authenticationGraph
import com.example.sample.feature.dashboard.dashboardGraph
import com.example.sample.feature.profile.profileGraph
import com.example.sample.feature.settings.settingsGraph

@Composable
fun AppRoot(viewModel: AppViewModel) {
    val authState by viewModel.authState.collectAsStateWithLifecycle()
    if (authState == AuthState.Unknown) {
        LoadingIndicator(contentDescription = "Loading")
        return
    }
    val navController = rememberNavController()
    // Navigate whenever the session changes (login, logout, token revocation) rather than from click handlers.
    LaunchedEffect(authState) {
        val target = if (authState == AuthState.SignedIn) DashboardRoute else LoginRoute
        navController.navigate(target) {
            popUpTo(navController.graph.id) { inclusive = true }
            launchSingleTop = true
        }
    }
    NavHost(navController, startDestination = if (authState == AuthState.SignedIn) DashboardRoute else LoginRoute) {
        authenticationGraph(onLoggedIn = { /* session flow drives navigation */ })
        dashboardGraph()
        profileGraph()
        settingsGraph()
    }
}
