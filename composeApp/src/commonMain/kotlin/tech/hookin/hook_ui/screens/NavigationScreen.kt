package tech.hookin.hook_ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import tech.hookin.hook_ui.screens.HookUIShowcase
import tech.hookin.hook_ui.screens.MaterialUIShowcase
import tech.hookin.hook_ui.screens.MaterialUIShowcase

enum class ShowcaseTab {
    MATERIAL_COMPONENTS,
    HOOK_UI_COMPONENTS
}

@Composable
fun NavigationScreen() {
    var selectedTab by remember { mutableStateOf(ShowcaseTab.HOOK_UI_COMPONENTS) }
    val navigationColor = MaterialTheme.colorScheme.primaryContainer

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(navigationColor) // Hintergrund für die gesamte Column
    ) {
        // Statusleisten-Bereich mit gleicher Farbe
        Spacer(
            modifier = Modifier
                .windowInsetsTopHeight(WindowInsets.statusBars)
                .fillMaxWidth()
                .background(navigationColor)
        )

        // Tab Navigation
        TabRow(
            selectedTabIndex = selectedTab.ordinal,
            containerColor = navigationColor
        ) {
            Tab(
                selected = selectedTab == ShowcaseTab.MATERIAL_COMPONENTS,
                onClick = { selectedTab = ShowcaseTab.MATERIAL_COMPONENTS },
                text = { Text("Material Components") }
            )
            Tab(
                selected = selectedTab == ShowcaseTab.HOOK_UI_COMPONENTS,
                onClick = { selectedTab = ShowcaseTab.HOOK_UI_COMPONENTS },
                text = { Text("Hook-UI Components") }
            )
        }

        // Content
        Box(modifier = Modifier.fillMaxSize()) {
            when (selectedTab) {
                ShowcaseTab.MATERIAL_COMPONENTS -> MaterialUIShowcase()
                ShowcaseTab.HOOK_UI_COMPONENTS -> HookUIShowcase()
            }
        }
    }
}
