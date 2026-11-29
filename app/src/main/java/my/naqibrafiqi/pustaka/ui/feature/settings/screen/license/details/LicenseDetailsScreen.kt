package my.naqibrafiqi.pustaka.ui.feature.settings.screen.license.details

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import my.naqibrafiqi.pustaka.R
import my.naqibrafiqi.pustaka.ui.components.TopBar
import my.naqibrafiqi.pustaka.ui.components.centredContentWidth
import my.naqibrafiqi.pustaka.ui.feature.settings.screen.about.reflowLicence
import my.naqibrafiqi.pustaka.ui.feature.settings.screen.license.OpenSourceLibrary

/**
 * One library's details and the full text of its license.
 */
@SuppressLint("LocalContextResourcesRead")
@Composable
fun LicenseDetailsScreen(
    library: OpenSourceLibrary,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current

    val text = remember(library.licence) {
        reflowLicence(
            context.resources
                .openRawResource(library.licence.textRes)
                .bufferedReader()
                .use { it.readText() }
        )
    }

    Scaffold(
        topBar = {
            TopBar(
                title = library.name,
                subtitle = library.licence.title,
                onNavigateBack = onNavigateBack
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .centredContentWidth(),
        ) {
            ListItem(
                headlineContent = {
                    Text(text = library.author)
                },
                supportingContent = {
                    Text(text = library.url.removePrefix("https://"))
                },
                modifier = Modifier
                    .clickable(onClickLabel = stringResource(R.string.about_open_in_browser)) {
                        runCatching { uriHandler.openUri(library.url) }
                    },
            )

            SelectionContainer {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 8.dp
                    ),
                )
            }
        }
    }
}
