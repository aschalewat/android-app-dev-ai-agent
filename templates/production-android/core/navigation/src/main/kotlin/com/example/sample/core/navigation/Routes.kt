package com.example.sample.core.navigation

import kotlinx.serialization.Serializable

/** Type-safe destinations (Navigation Compose type-safe routes). Pass IDs, never objects. */
@Serializable data object LoginRoute

@Serializable data object DashboardRoute

@Serializable data object ProfileRoute

@Serializable data object SettingsRoute
