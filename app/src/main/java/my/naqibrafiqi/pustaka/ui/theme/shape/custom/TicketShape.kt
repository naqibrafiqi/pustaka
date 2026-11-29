package my.naqibrafiqi.pustaka.ui.theme.shape.custom

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import my.naqibrafiqi.pustaka.ui.theme.PustakaTheme
import my.naqibrafiqi.pustaka.ui.theme.extendedTypography

class TicketShape(
    private val cornerRadius: Dp = 20.dp,
    private val notchRadius: Dp = 12.dp
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        // 1. Convert the Dp values to px using density.
        val cornerPx = with(density) { cornerRadius.toPx() }
        val notchPx = with(density) { notchRadius.toPx() }

        val width = size.width
        val height = size.height

        // 2. A Path with a RoundRect covering the whole size
        val rectPath = Path().apply {
            addRoundRect(
                RoundRect(
                    rect = Rect(
                        left = 0f,
                        top = 0f,
                        right = width,
                        bottom = height
                    ),
                    cornerRadius = CornerRadius(cornerPx)
                )
            )
        }

        // 3. A Path with an oval: a circle centered in the middle of the bottom edge
        val ovalPath = Path().apply {
            addOval(
                Rect(
                    left = (width / 2f) - notchPx,
                    top = height - notchPx,
                    right = (width / 2f) + notchPx,
                    bottom = height + notchPx
                )
            )
        }

        // 4. Combine them with PathOperation.Difference, then wrap the result in Outline.Generic
        val ticketPath = Path.combine(
            operation = PathOperation.Difference,
            path1 = rectPath,
            path2 = ovalPath
        )

        return Outline.Generic(ticketPath)
    }
}

@Preview(showBackground = true)
@Composable
private fun TicketShapePreview() {
    PustakaTheme {
        val shape = TicketShape(
            cornerRadius = 24.dp,
            notchRadius = 16.dp
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = shape,
            border = BorderStroke(
                width = 1.dp,
                color = Color.Black
            )
        ) {
            Column(
                modifier = Modifier.padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 18.dp,
                    bottom = 24.dp
                )
            ) {
                Text(
                    text = "TICKET CARD",
                    style = MaterialTheme.extendedTypography.stamp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "For the streak, the library summary and the catalogue card. It has a punched hole at the bottom.",
                    style = MaterialTheme.extendedTypography.quote
                )
            }
        }
    }
}
