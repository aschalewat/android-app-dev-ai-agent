package com.example.sample.feature.authentication

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.sample.core.navigation.LoginRoute

fun NavGraphBuilder.authenticationGraph(onLoggedIn: () -> Unit) {
    composable<LoginRoute> { LoginScreen(onLoggedIn = onLoggedIn) }
}
