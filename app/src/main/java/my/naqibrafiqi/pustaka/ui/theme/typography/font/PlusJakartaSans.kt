package my.naqibrafiqi.pustaka.ui.theme.typography.font

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import my.naqibrafiqi.pustaka.R
import my.naqibrafiqi.pustaka.ui.theme.typography.font.helper.variableTypefaceFamily

val PlusJakartaSansFamily: FontFamily = variableTypefaceFamily(
    resId = R.font.plus_jakarta_sans_variable,
    weights = listOf(
        FontWeight.Normal,
        FontWeight.SemiBold,
        FontWeight.Bold,
        FontWeight.ExtraBold
    )
)
