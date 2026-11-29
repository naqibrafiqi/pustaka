package my.naqibrafiqi.pustaka.ui.theme

import android.animation.ValueAnimator
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LifecycleResumeEffect
import my.naqibrafiqi.pustaka.ui.theme.color.ErrorContainerDark
import my.naqibrafiqi.pustaka.ui.theme.color.ErrorContainerLight
import my.naqibrafiqi.pustaka.ui.theme.color.ErrorDark
import my.naqibrafiqi.pustaka.ui.theme.color.ErrorLight
import my.naqibrafiqi.pustaka.ui.theme.color.InverseOnSurfaceDark
import my.naqibrafiqi.pustaka.ui.theme.color.InverseOnSurfaceLight
import my.naqibrafiqi.pustaka.ui.theme.color.InversePrimaryDark
import my.naqibrafiqi.pustaka.ui.theme.color.InversePrimaryLight
import my.naqibrafiqi.pustaka.ui.theme.color.InverseSurfaceDark
import my.naqibrafiqi.pustaka.ui.theme.color.InverseSurfaceLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnErrorContainerDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnErrorContainerLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnErrorDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnErrorLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnPrimaryContainerDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnPrimaryContainerLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnPrimaryDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnPrimaryLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnSecondaryContainerDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnSecondaryContainerLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnSecondaryDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnSecondaryLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnSurfaceDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnSurfaceLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnSurfaceVariantDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnSurfaceVariantLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnTertiaryContainerDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnTertiaryContainerLight
import my.naqibrafiqi.pustaka.ui.theme.color.OnTertiaryDark
import my.naqibrafiqi.pustaka.ui.theme.color.OnTertiaryLight
import my.naqibrafiqi.pustaka.ui.theme.color.OutlineDark
import my.naqibrafiqi.pustaka.ui.theme.color.OutlineLight
import my.naqibrafiqi.pustaka.ui.theme.color.OutlineVariantDark
import my.naqibrafiqi.pustaka.ui.theme.color.OutlineVariantLight
import my.naqibrafiqi.pustaka.ui.theme.color.PrimaryContainerDark
import my.naqibrafiqi.pustaka.ui.theme.color.PrimaryContainerLight
import my.naqibrafiqi.pustaka.ui.theme.color.PrimaryDark
import my.naqibrafiqi.pustaka.ui.theme.color.PrimaryLight
import my.naqibrafiqi.pustaka.ui.theme.color.SecondaryContainerDark
import my.naqibrafiqi.pustaka.ui.theme.color.SecondaryContainerLight
import my.naqibrafiqi.pustaka.ui.theme.color.SecondaryDark
import my.naqibrafiqi.pustaka.ui.theme.color.SecondaryLight
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceBrightDark
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceBrightLight
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerDark
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerHighDark
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerHighLight
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerHighestDark
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerHighestLight
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerLight
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerLowDark
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerLowLight
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerLowestDark
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceContainerLowestLight
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceDark
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceDimDark
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceDimLight
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceLight
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceVariantDark
import my.naqibrafiqi.pustaka.ui.theme.color.SurfaceVariantLight
import my.naqibrafiqi.pustaka.ui.theme.color.TertiaryContainerDark
import my.naqibrafiqi.pustaka.ui.theme.color.TertiaryContainerLight
import my.naqibrafiqi.pustaka.ui.theme.color.TertiaryDark
import my.naqibrafiqi.pustaka.ui.theme.color.TertiaryLight
import my.naqibrafiqi.pustaka.ui.theme.color.extend.ExtendedColor
import my.naqibrafiqi.pustaka.ui.theme.color.extend.PustakaDarkExtendedColor
import my.naqibrafiqi.pustaka.ui.theme.color.extend.PustakaLightExtendedColor
import my.naqibrafiqi.pustaka.ui.theme.motion.LocalReduceMotion
import my.naqibrafiqi.pustaka.ui.theme.shape.PustakaShape
import my.naqibrafiqi.pustaka.ui.theme.shape.extend.ExtendedShape
import my.naqibrafiqi.pustaka.ui.theme.shape.extend.PustakaExtendedShape
import my.naqibrafiqi.pustaka.ui.theme.typography.PustakaTypography
import my.naqibrafiqi.pustaka.ui.theme.typography.extend.ExtendedTypography
import my.naqibrafiqi.pustaka.ui.theme.typography.extend.PustakaExtendedTypography

/** Pustaka's own light colors. */
internal val PustakaLightColorScheme: ColorScheme = lightColorScheme(
    primary = PrimaryLight,
    onPrimary = OnPrimaryLight,
    primaryContainer = PrimaryContainerLight,
    onPrimaryContainer = OnPrimaryContainerLight,
    inversePrimary = InversePrimaryLight,
    secondary = SecondaryLight,
    onSecondary = OnSecondaryLight,
    secondaryContainer = SecondaryContainerLight,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = TertiaryLight,
    onTertiary = OnTertiaryLight,
    tertiaryContainer = TertiaryContainerLight,
    onTertiaryContainer = OnTertiaryContainerLight,
    background = SurfaceLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    surfaceTint = PrimaryLight,
    inverseSurface = InverseSurfaceLight,
    inverseOnSurface = InverseOnSurfaceLight,
    error = ErrorLight,
    onError = OnErrorLight,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
    surfaceBright = SurfaceBrightLight,
    surfaceDim = SurfaceDimLight,
    surfaceContainerLowest = SurfaceContainerLowestLight,
    surfaceContainerLow = SurfaceContainerLowLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight,
    surfaceContainerHighest = SurfaceContainerHighestLight,
)

/** Pustaka's own dark colors. */
internal val PustakaDarkColorScheme: ColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    inversePrimary = InversePrimaryDark,
    secondary = SecondaryDark,
    onSecondary = OnSecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = TertiaryDark,
    onTertiary = OnTertiaryDark,
    tertiaryContainer = TertiaryContainerDark,
    onTertiaryContainer = OnTertiaryContainerDark,
    background = SurfaceDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    surfaceTint = PrimaryDark,
    inverseSurface = InverseSurfaceDark,
    inverseOnSurface = InverseOnSurfaceDark,
    error = ErrorDark,
    onError = OnErrorDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = OnErrorContainerDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    surfaceBright = SurfaceBrightDark,
    surfaceDim = SurfaceDimDark,
    surfaceContainerLowest = SurfaceContainerLowestDark,
    surfaceContainerLow = SurfaceContainerLowDark,
    surfaceContainer = SurfaceContainerDark,
    surfaceContainerHigh = SurfaceContainerHighDark,
    surfaceContainerHighest = SurfaceContainerHighestDark,
)

internal val LocalExtendedType = staticCompositionLocalOf {
    ExtendedTypography()
}

internal val LocalExtendedColor = staticCompositionLocalOf {
    ExtendedColor()
}

internal val LocalExtendedShape = staticCompositionLocalOf {
    ExtendedShape()
}

/**
 * The app's Material theme. [dynamicColor] uses the wallpaper's colors on Android 12 and newer
 * instead of Pustaka's own. It's off unless switched on in Settings (decision D20).
 */
@Composable
fun PustakaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> PustakaDarkColorScheme
        else -> PustakaLightColorScheme
    }

    val extendedColor = if (darkTheme) PustakaDarkExtendedColor else PustakaLightExtendedColor

    // LocalReduceMotion
    var reduceMotion by remember { mutableStateOf(!ValueAnimator.areAnimatorsEnabled()) }

    LifecycleResumeEffect(Unit) {
        reduceMotion = !ValueAnimator.areAnimatorsEnabled()
        onPauseOrDispose { }
    }

    CompositionLocalProvider(
        LocalExtendedType provides PustakaExtendedTypography,
        LocalExtendedColor provides extendedColor,
        LocalExtendedShape provides PustakaExtendedShape,
        LocalReduceMotion provides reduceMotion
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            shapes = PustakaShape,
            typography = PustakaTypography,
            content = content
        )
    }
}

/**
 * [MaterialTheme] extension properties to access the extended typographies.
 */
val MaterialTheme.extendedTypography: ExtendedTypography
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedType.current

/**
 * [MaterialTheme] extension properties to access the extended colors.
 */
val MaterialTheme.extendedColor: ExtendedColor
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColor.current

/**
 * [MaterialTheme] extension properties to access the extended shapes.
 */
val MaterialTheme.extendedShape: ExtendedShape
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedShape.current
