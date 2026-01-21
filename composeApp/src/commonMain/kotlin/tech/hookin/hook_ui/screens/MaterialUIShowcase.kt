package tech.hookin.hook_ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import tech.hookin.hook_ui.components.common.ComponentSection
import tech.hookin.hook_ui.components.showcases.MaterialUI.ButtonShowcase
import tech.hookin.hook_ui.components.showcases.MaterialUI.TextFieldShowcase
import tech.hookin.hook_ui.components.showcases.MaterialUI.CardShowcase
import tech.hookin.hook_ui.components.showcases.MaterialUI.ChipShowcase
import tech.hookin.hook_ui.components.showcases.MaterialUI.ProgressIndicatorShowcase
import tech.hookin.hook_ui.components.showcases.MaterialUI.DialogShowcase

@Composable
fun MaterialUIShowcase() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .safeContentPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        ShowcaseHeader()

        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))

        ComponentSection(title = "Buttons") {
            ButtonShowcase()
        }

        ComponentSection(title = "Text Fields") {
            TextFieldShowcase()
        }

        ComponentSection(title = "Cards") {
            CardShowcase()
        }

        ComponentSection(title = "Chips") {
            ChipShowcase()
        }

        ComponentSection(title = "Progress Indicators") {
            ProgressIndicatorShowcase()
        }

        ComponentSection(title = "Dialogs") {
            DialogShowcase()
        }
    }
}

@Composable
private fun ShowcaseHeader() {
    Text(
        text = "Material3 Cheat Sheet",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.primary
    )

    Text(
        text = "A comprehensive UI component library for Kotlin Multiplatform",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}
