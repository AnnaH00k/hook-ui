package tech.hookin.hook_ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import tech.hookin.hook_ui.components.buttons.AnimatedXMenuButton
import tech.hookin.hook_ui.components.common.CodeSnippet
import tech.hookin.hook_ui.components.common.ComponentSection
import tech.hookin.hook_ui.components.showcases.MaterialUI.HookButtonShowcase
import tech.hookin.hook_ui.components.showcases.HookUI.AnimatedXMenuButtonShowcase


@Composable
fun HookUIShowcase() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .safeContentPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        HookShowcaseHeader()

        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))

        ComponentSection(title = "Buttons") {
            HookButtonShowcase()

            // Animated X Menu Button Showcase
            AnimatedXMenuButtonShowcase()
        }

    }
}

@Composable
private fun HookShowcaseHeader() {
    Text(
        text = "Hook UI Cheat Sheet",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.primary
    )

    Text(
        text = "Custom components built specifically for Hook-UI with code examples",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}