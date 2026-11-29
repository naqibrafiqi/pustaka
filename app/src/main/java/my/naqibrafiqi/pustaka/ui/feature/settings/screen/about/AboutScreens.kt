package my.naqibrafiqi.pustaka.ui.feature.settings.screen.about

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import my.naqibrafiqi.pustaka.R
import my.naqibrafiqi.pustaka.ui.components.TopBar
import my.naqibrafiqi.pustaka.ui.components.centredContentWidth
import my.naqibrafiqi.pustaka.ui.theme.PustakaTheme

/** Where Pustaka's source code is. */
const val SOURCE_CODE_URL = "https://github.com/naqibrafiqi/pustaka"

@Composable
fun AboutScreen(
    onOpenLicences: () -> Unit,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current

    val version = remember(context) {
        runCatching {
            context.packageManager
                .getPackageInfo(
                    context.packageName,
                    0
                )
                .versionName
        }.getOrNull()
    }

    Scaffold(
        topBar = {
            TopBar(
                title = stringResource(R.string.about_title),
                onNavigateBack = onNavigateBack
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .centredContentWidth(),
        ) {
            Column(
                modifier = Modifier.padding(
                    horizontal = 24.dp,
                    vertical = 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineMedium
                )

                version?.let {
                    Text(
                        text = stringResource(R.string.about_version, it),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                Text(
                    text = stringResource(R.string.about_description),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 12.dp),
                )
            }

            ListItem(
                headlineContent = {
                    Text(text = stringResource(R.string.about_source_code))
                },
                supportingContent = {
                    Text(text = SOURCE_CODE_URL.removePrefix("https://"))
                },
                leadingContent = {
                    Icon(
                        painterResource(R.drawable.article),
                        contentDescription = null
                    )
                },
                modifier = Modifier
                    .clickable(onClickLabel = stringResource(R.string.about_open_in_browser)) {
                        runCatching { uriHandler.openUri(SOURCE_CODE_URL) }
                    },
            )

            ListItem(
                headlineContent = {
                    Text(text = stringResource(R.string.licences_title))
                },
                supportingContent = {
                    Text(text = stringResource(R.string.licences_summary))
                },
                leadingContent = {
                    Icon(
                        painterResource(R.drawable.info),
                        contentDescription = null
                    )
                },
                modifier = Modifier.clickable(onClick = onOpenLicences),
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Column(
                modifier = Modifier.padding(
                    horizontal = 24.dp,
                    vertical = 8.dp
                ),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = stringResource(R.string.about_how_made_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.semantics { heading() },
                )

                Text(
                    text = stringResource(R.string.about_how_made),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

/**
 * License files are wrapped at about 80 characters, which breaks lines in odd places on a phone.
 * This joins the lines of each paragraph, keeping paragraphs and list items ("* ", "1. ", "(a) ")
 * on lines of their own.
 */
internal fun reflowLicence(text: String): String =
    text.trim()
        .lines()
        .joinToString("\n")
        .split(Regex("""\n\s*\n"""))
        .joinToString("\n\n") { paragraph ->
            val lines = paragraph.lines()
                .map { it.trim() }
                .filter { it.isNotEmpty() }

            buildString {
                lines.forEach { line ->
                    if (isNotEmpty()) append(if (LIST_ITEM.containsMatchIn(line)) "\n" else " ")
                    append(line)
                }
            }
        }

private val LIST_ITEM = Regex("""^(\*|-|\d+\.|\([a-z0-9]+\))\s""")

@Preview(showBackground = true)
@Composable
private fun AboutScreenPreview() {
    PustakaTheme {
        AboutScreen(
            onOpenLicences = {},
            onNavigateBack = {}
        )
    }
}
