package tech.hookin.hook_ui.components.showcases.MaterialUI

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import tech.hookin.hook_ui.components.common.ResponsiveComponentShowcase

@Composable
fun ProgressIndicatorShowcase() {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // Circular Progress
        ResponsiveComponentShowcase(
            preview = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            },
            code = """
                CircularProgressIndicator()
            """.trimIndent()
        )

        // Linear Progress (Determinate)
        ResponsiveComponentShowcase(
            preview = {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    progress = { 0.7f }
                )
            },
            code = """
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    progress = { 0.7f }
                )
            """.trimIndent()
        )

        // Linear Progress (Indeterminate)
        ResponsiveComponentShowcase(
            preview = {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth()
                )
            },
            code = """
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth()
                )
            """.trimIndent()
        )
    }
}
