package tech.hookin.hook_ui.components.buttons

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

/**
 * Menu item data for AnimatedXMenuButton dropdown
 */
data class MenuItem(
    val text: String,
    val onClick: () -> Unit,
    val icon: (@Composable () -> Unit)? = null,
    val enabled: Boolean = true
)

/**
 * @param isMenuOpen Current state of the menu (true = open/X, false = closed/hamburger)
 * @param onClick Callback invoked when button is clicked
 * @param modifier Modifier to be applied to the button
 * @param size Size of the button (default 56.dp)
 * @param backgroundColor Background color of the button
 * @param iconColor Color of the menu lines/icon
 * @param lineWidth Width of each line in the icon
 * @param lineHeight Height/thickness of each line
 * @param animationDuration Duration of the animation in milliseconds
 * @param menuItems Optional list of menu items to display in dropdown. If null, no menu is shown.
 * @param menuOffset Offset for positioning the dropdown menu
 * @param onMenuDismiss Callback when menu is dismissed
 */
@Composable
fun AnimatedXMenuButton(
    isMenuOpen: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    backgroundColor: Color = MaterialTheme.colorScheme.primary,
    iconColor: Color = MaterialTheme.colorScheme.onPrimary,
    lineWidth: Dp = 24.dp,
    lineHeight: Dp = 3.dp,
    animationDuration: Int = 500,
    menuItems: List<MenuItem>? = null,
    menuOffset: DpOffset = DpOffset(0.dp, 0.dp),
    onMenuDismiss: (() -> Unit)? = null
) {
    val shortLineWidth = lineWidth * 0.45f

    val transition = updateTransition(
        targetState = isMenuOpen,
        label = "MenuButtonTransition"
    )

    val topLineRotation by transition.animateFloat(
        transitionSpec = {
            tween(durationMillis = animationDuration, easing = FastOutSlowInEasing)
        },
        label = "TopLineRotation"
    ) { menuOpen ->
        if (menuOpen) -45f else 0f
    }

    val bottomLineRotation by transition.animateFloat(
        transitionSpec = {
            tween(durationMillis = animationDuration, easing = FastOutSlowInEasing)
        },
        label = "BottomLineRotation"
    ) { menuOpen ->
        if (menuOpen) -45f else 0f
    }

    val middleLineRotation by transition.animateFloat(
        transitionSpec = {
            tween(durationMillis = animationDuration, easing = FastOutSlowInEasing)
        },
        label = "MiddleLineRotation"
    ) { menuOpen ->
        if (menuOpen) 45f else 0f
    }

    val topLineVerticalOffset by transition.animateDp(
        transitionSpec = {
            tween(durationMillis = animationDuration, easing = FastOutSlowInEasing)
        },
        label = "TopLineVerticalOffset"
    ) { menuOpen ->
        if (menuOpen) 6.dp else 8.dp
    }

    val bottomLineVerticalOffset by transition.animateDp(
        transitionSpec = {
            tween(durationMillis = animationDuration, easing = FastOutSlowInEasing)
        },
        label = "BottomLineVerticalOffset"
    ) { menuOpen ->
        if (menuOpen) -6.dp else -8.dp
    }


    val topLineHorizontalOffset by transition.animateDp(
        transitionSpec = {
            tween(durationMillis = animationDuration, easing = FastOutSlowInEasing)
        },
        label = "TopLineHorizontalOffset"
    ) { menuOpen ->
        if (menuOpen) -shortLineWidth / 2 else -lineWidth * 0.3f
    }


    val bottomLineHorizontalOffset by transition.animateDp(
        transitionSpec = {
            tween(durationMillis = animationDuration, easing = FastOutSlowInEasing)
        },
        label = "BottomLineHorizontalOffset"
    ) { menuOpen ->
        if (menuOpen) shortLineWidth / 2 else lineWidth * 0.3f
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable(
                onClick = onClick,
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.size(lineWidth, lineWidth),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .offset(y = topLineVerticalOffset, x = topLineHorizontalOffset)
                    .size(shortLineWidth, lineHeight)
                    .rotate(topLineRotation)
                    .background(iconColor)
            )

            Box(
                modifier = Modifier
                    .size(lineWidth, lineHeight)
                    .rotate(middleLineRotation)
                    .background(iconColor)
            )

            Box(
                modifier = Modifier
                    .offset(y = bottomLineVerticalOffset, x = bottomLineHorizontalOffset)
                    .size(shortLineWidth, lineHeight)
                    .rotate(bottomLineRotation)
                    .background(iconColor)
            )
        }
    }


// Dropdown menu if menuItems are provided
    if (menuItems != null) {
        DropdownMenu(
            expanded = isMenuOpen,
            onDismissRequest = {
                onMenuDismiss?.invoke()
            },
            offset = menuOffset
        ) {
            menuItems.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item.text) },
                    onClick = {
                        item.onClick()
                        onMenuDismiss?.invoke()
                    },
                    leadingIcon = item.icon,
                    enabled = item.enabled
                )
            }
        }
    }
}