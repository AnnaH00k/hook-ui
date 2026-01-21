package tech.hookin.hook_ui.components.showcases.MaterialUI

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import tech.hookin.hook_ui.components.common.ResponsiveComponentShowcase
import tech.hookin.hook_ui.theme.HookUIDefaults

@Composable
fun TextFieldShowcase() {
    var text by remember { mutableStateOf("") }
    var outlinedText by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // Standard TextField mit grünen Farben
        ResponsiveComponentShowcase(
            preview = {
                TextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("Standard TextField") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = HookUIDefaults.GreenSurface,
                        unfocusedContainerColor = HookUIDefaults.GreenSurface,
                        disabledContainerColor = HookUIDefaults.GreenSurface,
                        focusedIndicatorColor = HookUIDefaults.DarkGreen,
                        unfocusedIndicatorColor = HookUIDefaults.MediumGreen,
                        focusedLabelColor = HookUIDefaults.DarkGreen,
                        unfocusedLabelColor = HookUIDefaults.MediumGreen,
                        cursorColor = HookUIDefaults.DarkGreen
                    )
                )
            },
            code = """
                var text by remember { mutableStateOf("") }
                TextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("Label") },
                    modifier = Modifier.fillMaxWidth()
                )
            """.trimIndent()
        )

        // Outlined TextField
        ResponsiveComponentShowcase(
            preview = {
                OutlinedTextField(
                    value = outlinedText,
                    onValueChange = { outlinedText = it },
                    label = { Text("Outlined TextField") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = HookUIDefaults.DarkGreen,
                        unfocusedBorderColor = HookUIDefaults.MediumGreen,
                        focusedLabelColor = HookUIDefaults.DarkGreen,
                        unfocusedLabelColor = HookUIDefaults.MediumGreen,
                        cursorColor = HookUIDefaults.DarkGreen
                    )
                )
            },
            code = """
                var text by remember { mutableStateOf("") }
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("Label") },
                    modifier = Modifier.fillMaxWidth()
                )
            """.trimIndent()
        )
    }
}
