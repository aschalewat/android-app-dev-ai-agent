package com.example.sample

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.compose.ui.res.stringResource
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
        LoadingIndicator(contentDescription = stringResource(R.string.loading))
        return
    }
    val navController = rememberNavController()
    // The start destination is fixed for the lifetime of the graph (first known auth state); later session
    // changes (login, logout, token revocation) navigate. Skip when already on the right side, so activity
    // recreation (rotation) keeps the restored back stack and the typed input.
    val startDestination = remember { if (authState == AuthState.SignedIn) DashboardRoute else LoginRoute }
    LaunchedEffect(authState) {
        val onLogin = navController.currentDestination?.hasRoute<LoginRoute>() == true
        val needLogin = authState == AuthState.SignedOut
        if (navController.currentDestination != null && onLogin != needLogin) {
            navController.navigate(if (needLogin) LoginRoute else DashboardRoute) {
                popUpTo(navController.graph.id) { inclusive = true }
                launchSingleTop = true
            }
        }
    }
    NavHost(navController, startDestination = startDestination) {
        authenticationGraph(onLoggedIn = { /* the session flow drives navigation */ })
        dashboardGraph(onLogout = viewModel::logout)
        profileGraph()
        settingsGraph()
    }
}
