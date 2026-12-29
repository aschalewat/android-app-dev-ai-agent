package com.example.sample.feature.profile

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
import com.example.sample.core.navigation.ProfileRoute

/** TEMPLATE PLACEHOLDER: replace with the real screen specified in docs/design/screens/profile.md. */
@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(Spacing.lg)) {
        Text(stringResource(R.string.profile_title), style = MaterialTheme.typography.headlineMedium)
    }
}

fun NavGraphBuilder.profileGraph() {
    composable<ProfileRoute> { ProfileScreen() }
}
