package tech.hookin.hook_ui.components.showcases.MaterialUI

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import tech.hookin.hook_ui.components.common.ResponsiveComponentShowcase

@Composable
fun CardShowcase() {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // Standard Card
        ResponsiveComponentShowcase(
            preview = {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Standard Card", style = MaterialTheme.typography.titleMedium)
                        Text("This is a card component", style = MaterialTheme.typography.bodySmall)
                    }
                }
            },
            code = """
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Title")
                        Text("Description")
                    }
                }
            """.trimIndent()
        )

        // Outlined Card
        ResponsiveComponentShowcase(
            preview = {
                OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Outlined Card", style = MaterialTheme.typography.titleMedium)
                        Text("This is an outlined card", style = MaterialTheme.typography.bodySmall)
                    }
                }
            },
            code = """
                OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Title")
                        Text("Description")
                    }
                }
            """.trimIndent()
        )

        // Elevated Card
        ResponsiveComponentShowcase(
            preview = {
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Elevated Card", style = MaterialTheme.typography.titleMedium)
                        Text("This is an elevated card", style = MaterialTheme.typography.bodySmall)
                    }
                }
            },
            code = """
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Title")
                        Text("Description")
                    }
                }
            """.trimIndent()
        )
    }
}
