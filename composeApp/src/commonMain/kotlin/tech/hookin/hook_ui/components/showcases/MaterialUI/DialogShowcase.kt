package tech.hookin.hook_ui.components.showcases.MaterialUI

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import tech.hookin.hook_ui.components.common.ResponsiveComponentShowcase

@Composable
fun DialogShowcase() {
    var showDialog by remember { mutableStateOf(false) }

    ResponsiveComponentShowcase(
        preview = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { showDialog = true }) {
                    Text("Show Dialog")
                }

                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = { Text("Dialog Title") },
                        text = { Text("This is a dialog component") },
                        confirmButton = {
                            TextButton(onClick = { showDialog = false }) {
                                Text("Confirm")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showDialog = false }) {
                                Text("Cancel")
                            }
                        }
                    )
                }
            }
        },
        code = """
            var showDialog by remember { mutableStateOf(false) }
            
            Button(onClick = { showDialog = true }) {
                Text("Show Dialog")
            }
            
            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text("Dialog Title") },
                    text = { Text("Dialog message") },
                    confirmButton = {
                        TextButton(onClick = { showDialog = false }) {
                            Text("Confirm")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDialog = false }) {
                            Text("Cancel")
                        }
                    }
                )
            }
        """.trimIndent()
    )
}
