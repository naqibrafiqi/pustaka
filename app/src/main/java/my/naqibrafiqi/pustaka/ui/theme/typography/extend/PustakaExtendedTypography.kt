package my.naqibrafiqi.pustaka.ui.theme.typography.extend

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import my.naqibrafiqi.pustaka.ui.theme.typography.font.dmMonoFont
import my.naqibrafiqi.pustaka.ui.theme.typography.font.literataFont

val PustakaExtendedTypography = ExtendedTypography(
    stamp = TextStyle(
        fontFamily = dmMonoFont,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = (1.5).sp,
        lineHeight = 16.sp
    ),
    quote = TextStyle(
        fontFamily = literataFont,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        fontStyle = FontStyle.Italic,
        lineHeight = 24.sp
    )
)
