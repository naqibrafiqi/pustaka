package my.naqibrafiqi.pustaka.ui.theme

import my.naqibrafiqi.pustaka.ui.theme.color.extend.ExtendedColor
import my.naqibrafiqi.pustaka.ui.theme.color.extend.PustakaDarkExtendedColor
import my.naqibrafiqi.pustaka.ui.theme.color.extend.PustakaLightExtendedColor
import org.junit.Assert.assertTrue
import org.junit.Test

class ExtendedColorSchemeContrastTest {

    @Test
    fun lightExtendedColorHasReadableText() = assertReadable(
        scheme = PustakaLightExtendedColor,
        name = "light_extended"
    )

    @Test
    fun darkExtendedColorHasReadableText() = assertReadable(
        scheme = PustakaDarkExtendedColor,
        name = "dark_extended"
    )

    private fun assertReadable(
        scheme: ExtendedColor,
        name: String
    ) {
        val highlightColors = with(scheme) {
            listOf(
                "yellow" to highlightYellow,
                "green" to highlightGreen,
                "blue" to highlightBlue,
                "pink" to highlightPink
            )
        }

        // Test contrast for container
        val navContainer = scheme.navContainer
        val onNavContainer = scheme.onNavContainer

        val ratio = contrast(onNavContainer, navContainer)
        val containerResult =
            if (ratio < 4.5) "onNavContainer on navContainer: %.2f".format(ratio) else null

        val highlightResults = highlightColors.mapNotNull { (highlightName, highlightColor) ->
            val ratio = contrast(scheme.onHighlight, highlightColor)
            if (ratio < 4.5) "onHighlight on $highlightName: %.2f".format(ratio) else null
        }

        val failures =
            if (containerResult != null) highlightResults + containerResult else highlightResults

        assertTrue(
            "Low contrast in the $name scheme:\n" + failures.joinToString("\n"),
            failures.isEmpty()
        )
    }
}