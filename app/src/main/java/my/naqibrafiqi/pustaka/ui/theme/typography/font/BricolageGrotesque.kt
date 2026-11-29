package my.naqibrafiqi.pustaka.ui.theme.typography.font

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import my.naqibrafiqi.pustaka.R
import my.naqibrafiqi.pustaka.ui.theme.typography.font.helper.variableTypefaceFamily

fun bricolageGrotesqueFamily(
    opticalSize: Float = 12f,
    width: Float = 100f
): FontFamily = variableTypefaceFamily(
    resId = R.font.bricolage_grotesque_variable,
    weights = listOf(
        FontWeight.Bold,
        FontWeight.ExtraBold
    ),
    opticalSize = opticalSize,
    width = width
)
