package my.naqibrafiqi.pustaka.ui.theme.typography.font.helper

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

fun variableTypefaceFamily(
    resId: Int,
    weights: List<FontWeight>,
    opticalSize: Float = 12f,
    width: Float = 100f
): FontFamily = FontFamily(
    weights.map { weight ->
        Font(
            resId = resId,
            weight = weight,
            variationSettings = FontVariation.Settings(
                FontVariation.weight(weight.weight),
                FontVariation.opticalSizing(opticalSize.sp),
                FontVariation.width(width)
            )
        )
    }
)
