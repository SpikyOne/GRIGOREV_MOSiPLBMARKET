package ru.grigorev.market.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.grigorev.market.ui.theme.MarketGreenDark

@Composable
fun CounterActionButton(
    symbol: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val shape = MaterialTheme.shapes.small

    val faceColor =
        if (enabled) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.surfaceVariant

    val baseColor =
        if (enabled) MarketGreenDark
        else MaterialTheme.colorScheme.outline

    val contentColor =
        if (enabled) MaterialTheme.colorScheme.onPrimary
        else MaterialTheme.colorScheme.onSurfaceVariant

    Box(
        modifier = Modifier
            .size(width = 48.dp, height = 54.dp)
            .clip(shape)
            .background(baseColor)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .align(Alignment.TopCenter)
                .clip(shape)
                .background(faceColor)
                .clickable(
                    enabled = enabled,
                    role = Role.Button,
                    onClick = onClick
                ),

            contentAlignment = Alignment.Center
        ) {

            Text(
                text = symbol,
                color = contentColor,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )
        }
    }
}
