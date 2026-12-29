package com.example.sample.feature.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.sample.core.designsystem.Spacing
import com.example.sample.core.navigation.SettingsRoute

/** TEMPLATE PLACEHOLDER: replace with the real screen specified in docs/design/screens/settings.md. */
@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(Spacing.lg)) {
        Text(stringResource(R.string.settings_title), style = MaterialTheme.typography.headlineMedium)
    }
}

fun NavGraphBuilder.settingsGraph() {
    composable<SettingsRoute> { SettingsScreen() }
}
