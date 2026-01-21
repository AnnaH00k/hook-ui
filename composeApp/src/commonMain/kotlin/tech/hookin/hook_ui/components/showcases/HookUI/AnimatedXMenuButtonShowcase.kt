package tech.hookin.hook_ui.components.showcases.HookUI

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adamglin.PhosphorIcons
import com.adamglin.phosphoricons.Regular
import com.adamglin.phosphoricons.regular.House
import com.adamglin.phosphoricons.regular.User
import com.adamglin.phosphoricons.regular.Gear
import com.adamglin.phosphoricons.regular.Info
import tech.hookin.hook_ui.components.buttons.AnimatedXMenuButton
import tech.hookin.hook_ui.components.buttons.MenuItem
import tech.hookin.hook_ui.components.common.CodeSnippet

@Composable
fun AnimatedXMenuButtonShowcase() {
    var demoMenuOpen by remember { mutableStateOf(false) }
    var menuWithItemsOpen by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf("None") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Animated X Menu Button",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = "A menu button that animates between hamburger (three lines) and X shape. Top and bottom lines (50% width) puzzle together to form one diagonal, while the middle line rotates to form the other diagonal. Supports optional dropdown menu with navigation.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Basic Demo (No Menu)
        Text(
            text = "Basic (No Menu)",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AnimatedXMenuButton(
                isMenuOpen = demoMenuOpen,
                onClick = { demoMenuOpen = !demoMenuOpen }
            )

            Text(
                text = if (demoMenuOpen) "Click to close" else "Click to open",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        CodeSnippet(
            code = """
var isMenuOpen by remember { mutableStateOf(false) }

AnimatedXMenuButton(
    isMenuOpen = isMenuOpen,
    onClick = { isMenuOpen = !isMenuOpen }
)
            """.trimIndent()
        )

        // With Dropdown Menu
        Text(
            text = "With Dropdown Menu",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AnimatedXMenuButton(
                isMenuOpen = menuWithItemsOpen,
                onClick = { menuWithItemsOpen = !menuWithItemsOpen },
                menuItems = listOf(
                    MenuItem(
                        text = "Home",
                        onClick = { selectedItem = "Home" },
                        icon = {
                            Icon(
                                PhosphorIcons.Regular.House,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    ),
                    MenuItem(
                        text = "Profile",
                        onClick = { selectedItem = "Profile" },
                        icon = {
                            Icon(
                                PhosphorIcons.Regular.User,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    ),
                    MenuItem(
                        text = "Settings",
                        onClick = { selectedItem = "Settings" },
                        icon = {
                            Icon(
                                PhosphorIcons.Regular.Gear,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    ),
                    MenuItem(
                        text = "About",
                        onClick = { selectedItem = "About" },
                        icon = {
                            Icon(
                                PhosphorIcons.Regular.Info,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    )
                ),
                onMenuDismiss = { menuWithItemsOpen = false }
            )

            Text(
                text = "Selected: $selectedItem",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        CodeSnippet(
            code = """
import com.adamglin.phosphoricons.PhosphorIcons
import com.adamglin.phosphoricons.regular.House
import com.adamglin.phosphoricons.regular.User

var isMenuOpen by remember { mutableStateOf(false) }
var selectedItem by remember { mutableStateOf("None") }

AnimatedXMenuButton(
    isMenuOpen = isMenuOpen,
    onClick = { isMenuOpen = !isMenuOpen },
    menuItems = listOf(
        MenuItem(
            text = "Home",
            onClick = { selectedItem = "Home" },
            icon = { 
                Icon(PhosphorIcons.Regular.House, null) 
            }
        ),
        MenuItem(
            text = "Profile",
            onClick = { selectedItem = "Profile" },
            icon = { 
                Icon(PhosphorIcons.Regular.User, null) 
            }
        )
    ),
    onMenuDismiss = { isMenuOpen = false }
)
            """.trimIndent()
        )

        // Navigation Example
        Text(
            text = "Navigation Integration",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        CodeSnippet(
            code = """
import com.adamglin.phosphoricons.PhosphorIcons
import com.adamglin.phosphoricons.regular.ChartBar
import com.adamglin.phosphoricons.regular.User

// With NavController
val navController = rememberNavController()
var isMenuOpen by remember { mutableStateOf(false) }

AnimatedXMenuButton(
    isMenuOpen = isMenuOpen,
    onClick = { isMenuOpen = !isMenuOpen },
    menuItems = listOf(
        MenuItem(
            text = "Dashboard",
            onClick = { navController.navigate("dashboard") },
            icon = { Icon(PhosphorIcons.Regular.ChartBar, null) }
        ),
        MenuItem(
            text = "Profile",
            onClick = { navController.navigate("profile") },
            icon = { Icon(PhosphorIcons.Regular.User, null) }
        )
    ),
    onMenuDismiss = { isMenuOpen = false }
)
            """.trimIndent()
        )

        // Customization Examples
        Text(
            text = "Customization",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            var custom1 by remember { mutableStateOf(false) }
            var custom2 by remember { mutableStateOf(false) }
            var custom3 by remember { mutableStateOf(false) }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AnimatedXMenuButton(
                    isMenuOpen = custom1,
                    onClick = { custom1 = !custom1 },
                    size = 48.dp,
                    backgroundColor = MaterialTheme.colorScheme.secondary,
                    iconColor = MaterialTheme.colorScheme.onSecondary
                )
                Text("Secondary", style = MaterialTheme.typography.bodySmall)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AnimatedXMenuButton(
                    isMenuOpen = custom2,
                    onClick = { custom2 = !custom2 },
                    size = 64.dp,
                    animationDuration = 1000
                )
                Text("Slow", style = MaterialTheme.typography.bodySmall)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AnimatedXMenuButton(
                    isMenuOpen = custom3,
                    onClick = { custom3 = !custom3 },
                    size = 64.dp,
                    animationDuration = 100
                )
                Text("Fast", style = MaterialTheme.typography.bodySmall)
            }
        }

        CodeSnippet(
            code = """
// Custom colors and size
AnimatedXMenuButton(
    isMenuOpen = isMenuOpen,
    onClick = { isMenuOpen = !isMenuOpen },
    size = 48.dp,
    backgroundColor = MaterialTheme.colorScheme.secondary,
    iconColor = MaterialTheme.colorScheme.onSecondary
)

// Slower animation
AnimatedXMenuButton(
    isMenuOpen = isMenuOpen,
    onClick = { isMenuOpen = !isMenuOpen },
    animationDuration = 1000
)

// Faster animation
AnimatedXMenuButton(
    isMenuOpen = isMenuOpen,
    onClick = { isMenuOpen = !isMenuOpen },
    animationDuration = 100
)
            """.trimIndent()
        )
    }
}
