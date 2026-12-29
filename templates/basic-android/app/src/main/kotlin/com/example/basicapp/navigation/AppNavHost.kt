package com.example.basicapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.basicapp.ui.home.HomeScreen
import kotlinx.serialization.Serializable

@Serializable data object HomeRoute

@Composable
fun AppNavHost() {
    val nav = rememberNavController()
    NavHost(nav, startDestination = HomeRoute) {
        composable<HomeRoute> { HomeScreen() }
    }
}
