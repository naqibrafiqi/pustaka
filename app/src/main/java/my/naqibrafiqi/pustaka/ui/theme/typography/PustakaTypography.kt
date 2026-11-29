package my.naqibrafiqi.pustaka.ui.theme.typography

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import my.naqibrafiqi.pustaka.ui.theme.typography.font.bricolageGrotesqueFamily
import my.naqibrafiqi.pustaka.ui.theme.typography.font.PlusJakartaSansFamily
import my.naqibrafiqi.pustaka.ui.theme.typography.font.dmMonoFont

val PustakaTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = bricolageGrotesqueFamily(opticalSize = 34f),
        fontSize = 34.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = (-0.8).sp,
        lineHeight = 36.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = bricolageGrotesqueFamily(opticalSize = 30f),
        fontSize = 30.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = (-0.6).sp,
        lineHeight = 32.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = bricolageGrotesqueFamily(opticalSize = 22f),
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 26.sp
    ),
    titleLarge = TextStyle(
        fontFamily = bricolageGrotesqueFamily(opticalSize = 20f),
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 22.sp
    ),
    titleSmall = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 21.sp
    ),
    bodySmall = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 16.sp
    ),
    labelLarge = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 18.sp
    ),
    labelSmall = TextStyle(
        fontFamily = dmMonoFont,
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = (1.2).sp,
        lineHeight = 14.sp
    )
)