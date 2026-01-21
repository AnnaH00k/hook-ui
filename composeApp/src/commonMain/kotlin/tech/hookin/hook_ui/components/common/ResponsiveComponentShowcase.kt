package tech.hookin.hook_ui.components.common

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ResponsiveComponentShowcase(
    preview: @Composable () -> Unit,
    code: String,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val isLargeScreen = maxWidth >= 900.dp

        if (isLargeScreen) {
            // Side by side layout für große Bildschirme
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    preview()
                }
                Box(modifier = Modifier.weight(1f)) {
                    CodeSnippet(code = code)
                }
            }
        } else {
            // Stacked layout für kleine Bildschirme
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                preview()
                CodeSnippet(code = code)
            }
        }
    }
}
