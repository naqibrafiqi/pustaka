package my.naqibrafiqi.pustaka.ui.theme.shape.extend

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape

@Immutable
data class ExtendedShape(
    val pill: CornerBasedShape = CircleShape,
    val ticket: Shape = RectangleShape
)
