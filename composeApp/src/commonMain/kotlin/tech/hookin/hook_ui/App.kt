package tech.hookin.hook_ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview
import tech.hookin.hook_ui.navigation.NavigationScreen
import tech.hookin.hook_ui.theme.HookUIDefaults

@Composable
@Preview
fun App() {
    MaterialTheme(
        colorScheme = HookUIDefaults.colorScheme
    ) {
        NavigationScreen()
    }
}