package tech.hookin.hook_ui.components.showcases.MaterialUI

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import tech.hookin.hook_ui.components.common.ResponsiveComponentShowcase

@Composable
fun ChipShowcase() {
    var filterSelected by remember { mutableStateOf(false) }
    var inputSelected by remember { mutableStateOf(true) }

    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // Assist Chip
        ResponsiveComponentShowcase(
            preview = {
                AssistChip(
                    onClick = {},
                    label = { Text("Assist Chip") }
                )
            },
            code = """
                AssistChip(
                    onClick = { /* action */ },
                    label = { Text("Assist") }
                )
            """.trimIndent()
        )

        // Filter Chip
        ResponsiveComponentShowcase(
            preview = {
                FilterChip(
                    selected = filterSelected,
                    onClick = { filterSelected = !filterSelected },
                    label = { Text("Filter Chip") }
                )
            },
            code = """
                var selected by remember { mutableStateOf(false) }
                FilterChip(
                    selected = selected,
                    onClick = { selected = !selected },
                    label = { Text("Filter") }
                )
            """.trimIndent()
        )

        // Input Chip
        ResponsiveComponentShowcase(
            preview = {
                InputChip(
                    selected = inputSelected,
                    onClick = { inputSelected = !inputSelected },
                    label = { Text("Input Chip") }
                )
            },
            code = """
                var selected by remember { mutableStateOf(true) }
                InputChip(
                    selected = selected,
                    onClick = { selected = !selected },
                    label = { Text("Input") }
                )
            """.trimIndent()
        )
    }
}
