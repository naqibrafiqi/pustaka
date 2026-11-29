package my.naqibrafiqi.pustaka.ui.theme.motion

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Immutable

@Immutable
object PustakaMotion {

    val spatial: FiniteAnimationSpec<Float> = spring(
        dampingRatio = .8f,
        stiffness = 380f
    )

    val spatialBouncy: FiniteAnimationSpec<Float> = spring(
        dampingRatio = .6f,
        stiffness = 500f
    )

    val effects: FiniteAnimationSpec<Float> = tween(
        durationMillis = 200,
        easing = FastOutSlowInEasing
    )

    object Stamp {
        const val INITIAL_SCALE: Float = 1.6f

        const val TARGET_SCALE: Float = 1f

        const val INITIAL_ROTATION: Float = 8f

        val spec: FiniteAnimationSpec<Float> = spring(
            dampingRatio = .45f,
            stiffness = 600f
        )
    }

    object Stagger {
        const val ITEM_DELAY_MILLIS: Int = 40

        const val MAX_ITEMS: Int = 8

        fun delayMillis(index: Int): Int {
            val clampedIndex = index.coerceIn(0, MAX_ITEMS - 1)

            return clampedIndex * ITEM_DELAY_MILLIS
        }
    }
}
