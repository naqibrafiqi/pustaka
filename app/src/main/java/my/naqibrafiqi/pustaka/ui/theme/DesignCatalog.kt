package my.naqibrafiqi.pustaka.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalGridApi::class)
@PreviewLightDark
@Composable
private fun ColorsPreview() {
    PustakaTheme {
        Surface(modifier = Modifier.fillMaxWidth()) {
            Grid(
                config = {
                    repeat(2) {
                        column(.5f)
                    }
                    gap(16.dp)
                },
                modifier = Modifier.padding(16.dp)
            ) {
                Swatch(
                    name = "primary",
                    color = MaterialTheme.colorScheme.primary,
                    onColor = MaterialTheme.colorScheme.onPrimary
                )

                Swatch(
                    name = "primaryContainer",
                    color = MaterialTheme.colorScheme.primaryContainer,
                    onColor = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Swatch(
                    name = "secondary",
                    color = MaterialTheme.colorScheme.secondary,
                    onColor = MaterialTheme.colorScheme.onSecondary
                )

                Swatch(
                    name = "secondaryContainer",
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    onColor = MaterialTheme.colorScheme.onSecondaryContainer
                )

                Swatch(
                    name = "tertiary",
                    color = MaterialTheme.colorScheme.tertiary,
                    onColor = MaterialTheme.colorScheme.onTertiary
                )

                Swatch(
                    name = "tertiaryContainer",
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    onColor = MaterialTheme.colorScheme.onTertiaryContainer
                )

                Swatch(
                    name = "surface",
                    color = MaterialTheme.colorScheme.surface,
                    onColor = MaterialTheme.colorScheme.onSurface
                )

                Swatch(
                    name = "surfaceVariant",
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    onColor = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Swatch(
                    name = "navContainer",
                    color = MaterialTheme.extendedColor.navContainer,
                    onColor = MaterialTheme.extendedColor.onNavContainer
                )

                Swatch(
                    name = "highlight:yellow",
                    color = MaterialTheme.extendedColor.highlightYellow,
                    onColor = MaterialTheme.extendedColor.onHighlight
                )

                Swatch(
                    name = "highlight:green",
                    color = MaterialTheme.extendedColor.highlightGreen,
                    onColor = MaterialTheme.extendedColor.onHighlight
                )

                Swatch(
                    name = "highlight:blue",
                    color = MaterialTheme.extendedColor.highlightBlue,
                    onColor = MaterialTheme.extendedColor.onHighlight
                )

                Swatch(
                    name = "highlight:pink",
                    color = MaterialTheme.extendedColor.highlightPink,
                    onColor = MaterialTheme.extendedColor.onHighlight
                )

                Swatch(
                    name = "plank",
                    color = MaterialTheme.extendedColor.plank,
                    onColor = MaterialTheme.colorScheme.onSurface
                )

                Swatch(
                    name = "cardRule",
                    color = MaterialTheme.extendedColor.cardRule,
                    onColor = MaterialTheme.colorScheme.onSurface
                )

                Swatch(
                    name = "indexRule",
                    color = MaterialTheme.extendedColor.indexRule,
                    onColor = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun Swatch(
    name: String,
    color: Color,
    onColor: Color
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
            .background(color)
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = name,
            color = onColor,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@PreviewLightDark
@Composable
private fun TypesPreview() {
    PustakaTheme {
        val typographies = mapOf(
            "displaySmall" to MaterialTheme.typography.displaySmall,
            "headlineMedium" to MaterialTheme.typography.headlineMedium,
            "headlineSmall" to MaterialTheme.typography.headlineSmall,
            "titleLarge" to MaterialTheme.typography.titleLarge,
            "titleMedium" to MaterialTheme.typography.titleMedium,
            "titleSmall" to MaterialTheme.typography.titleSmall,
            "bodyLarge" to MaterialTheme.typography.bodyLarge,
            "bodyMedium" to MaterialTheme.typography.bodyMedium,
            "bodySmall" to MaterialTheme.typography.bodySmall,
            "labelLarge" to MaterialTheme.typography.labelLarge,
            "labelMedium" to MaterialTheme.typography.labelMedium,
            "labelSmall" to MaterialTheme.typography.labelSmall
        )

        Surface(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                typographies.forEach { (label, style) ->
                    Text(
                        text = label,
                        style = style
                    )
                }

                Text(
                    text = "read • 18 Nov".uppercase(),
                    style = MaterialTheme.extendedTypography.stamp
                )

                Text(
                    text = "Nothing could exceed his energy...",
                    style = MaterialTheme.extendedTypography.quote
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun ShapesPreview() {
    PustakaTheme {
        Surface(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ShapeBox(
                    label = "shape:extraLarge",
                    shape = MaterialTheme.shapes.extraLarge
                )

                ShapeBox(
                    label = "shape:large",
                    shape = MaterialTheme.shapes.large
                )

                ShapeBox(
                    label = "shape:medium",
                    shape = MaterialTheme.shapes.medium
                )

                ShapeBox(
                    label = "shape:small",
                    shape = MaterialTheme.shapes.small
                )

                ShapeBox(
                    label = "shape:extraSmall",
                    shape = MaterialTheme.shapes.extraSmall
                )

                ShapeBox(
                    label = "extendedShape:pill",
                    shape = MaterialTheme.extendedShape.pill
                )

                ShapeBox(
                    label = "pill",
                    shape = MaterialTheme.extendedShape.pill,
                    modifier = Modifier.width(45.dp)
                )

                ShapeBox(
                    label = "extendedShape:ticket",
                    shape = MaterialTheme.extendedShape.ticket
                )

                ShapeBox(
                    label = "ticket",
                    shape = MaterialTheme.extendedShape.ticket,
                    modifier = Modifier.width(45.dp)
                )
            }
        }
    }
}

@Composable
private fun ShapeBox(
    label: String,
    shape: Shape,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = shape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(vertical = 16.dp)
        )
    }
}
