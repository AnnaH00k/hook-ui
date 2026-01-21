package tech.hookin.hook_ui.components.showcases.MaterialUI

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import tech.hookin.hook_ui.components.common.ResponsiveComponentShowcase

@Composable
fun ButtonShowcase() {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // Filled Button
        ResponsiveComponentShowcase(
            preview = {
                Button(onClick = {}) {
                    Text("Filled Button")
                }
            },
            code = """
                Button(onClick = { /* action */ }) {
                    Text("Filled Button")
                }
            """.trimIndent()
        )

        // Outlined Button
        ResponsiveComponentShowcase(
            preview = {
                OutlinedButton(onClick = {}) {
                    Text("Outlined Button")
                }
            },
            code = """
                OutlinedButton(onClick = { /* action */ }) {
                    Text("Outlined Button")
                }
            """.trimIndent()
        )

        // Text Button
        ResponsiveComponentShowcase(
            preview = {
                TextButton(onClick = {}) {
                    Text("Text Button")
                }
            },
            code = """
                TextButton(onClick = { /* action */ }) {
                    Text("Text Button")
                }
            """.trimIndent()
        )

        // Filled Tonal Button
        ResponsiveComponentShowcase(
            preview = {
                FilledTonalButton(onClick = {}) {
                    Text("Tonal Button")
                }
            },
            code = """
                FilledTonalButton(onClick = { /* action */ }) {
                    Text("Tonal Button")
                }
            """.trimIndent()
        )

        // Elevated Button
        ResponsiveComponentShowcase(
            preview = {
                ElevatedButton(
                    onClick = {},
                    colors = ButtonDefaults.elevatedButtonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Elevated Button")
                }
            },
            code = """
                ElevatedButton(onClick = { /* action */ }) {
                    Text("Elevated Button")
                }
            """.trimIndent()
        )
    }
}
