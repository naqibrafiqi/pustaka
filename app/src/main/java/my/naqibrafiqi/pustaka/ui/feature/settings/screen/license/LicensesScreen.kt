package my.naqibrafiqi.pustaka.ui.feature.settings.screen.license

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import my.naqibrafiqi.pustaka.R
import my.naqibrafiqi.pustaka.ui.components.TopBar
import my.naqibrafiqi.pustaka.ui.components.centredContentWidth
import my.naqibrafiqi.pustaka.ui.theme.PustakaTheme

@Composable
fun LicensesScreen(
    onOpenLibrary: (Int) -> Unit,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopBar(
                title = stringResource(R.string.licences_title),
                onNavigateBack = onNavigateBack
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .centredContentWidth(),
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding(),
                bottom = innerPadding.calculateBottomPadding() + 16.dp,
            ),
        ) {
            item {
                Text(
                    text = stringResource(R.string.licences_explanation),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
            }

            itemsIndexed(
                OpenSourceLibraries,
                key = { _, library -> library.name }
            ) { index, library ->
                ListItem(
                    headlineContent = {
                        Text(text = library.name)
                    },
                    overlineContent = {
                        Text(
                            text = stringResource(
                                id = R.string.common_dot_separated,
                                library.author,
                                library.licence.title
                            )
                        )
                    },
                    supportingContent = {
                        Text(text = stringResource(library.description))
                    },
                    modifier = Modifier.clickable(
                        onClickLabel = stringResource(R.string.licences_read)
                    ) {
                        onOpenLibrary(index)
                    },
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LicensesScreenPreview() {
    PustakaTheme {
        LicensesScreen(
            onOpenLibrary = {},
            onNavigateBack = {}
        )
    }
}