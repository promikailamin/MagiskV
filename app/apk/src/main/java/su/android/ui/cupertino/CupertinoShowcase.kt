package su.android.ui.cupertino

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.alexzhirkevich.cupertino.CupertinoActivityIndicator
import io.github.alexzhirkevich.cupertino.CupertinoButton
import io.github.alexzhirkevich.cupertino.CupertinoButtonDefaults
import io.github.alexzhirkevich.cupertino.CupertinoScaffold
import io.github.alexzhirkevich.cupertino.CupertinoSegmentedControl
import io.github.alexzhirkevich.cupertino.CupertinoSegmentedControlTab
import io.github.alexzhirkevich.cupertino.CupertinoSlider
import io.github.alexzhirkevich.cupertino.CupertinoSwitch
import io.github.alexzhirkevich.cupertino.CupertinoText
import io.github.alexzhirkevich.cupertino.CupertinoTopAppBar
import io.github.alexzhirkevich.cupertino.ExperimentalCupertinoApi
import io.github.alexzhirkevich.cupertino.theme.CupertinoColors
import io.github.alexzhirkevich.cupertino.theme.systemGray
import io.github.alexzhirkevich.cupertino.theme.CupertinoTheme

@OptIn(ExperimentalCupertinoApi::class)
@Composable
fun CupertinoShowcase() {
    CupertinoTheme {
        var notifications by remember { mutableStateOf(true) }
        var slider by remember { mutableFloatStateOf(0.4f) }
        var selectedTab by remember { mutableIntStateOf(0) }

        CupertinoScaffold(
            topBar = {
                CupertinoTopAppBar(title = {
                    CupertinoText(
                        text = "Cupertino",
                        style = CupertinoTheme.typography.headline
                    )
                })
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                CupertinoText(
                    text = "Cupertino Materials",
                    style = CupertinoTheme.typography.largeTitle
                )
                CupertinoText(
                    text = "iOS style controls rendered with the compose-cupertino library.",
                    style = CupertinoTheme.typography.body,
                    color = CupertinoColors.systemGray
                )

                CupertinoButton(onClick = {}) {
                    CupertinoText("Filled Button")
                }
                CupertinoButton(
                    onClick = {},
                    colors = CupertinoButtonDefaults.grayButtonColors()
                ) {
                    CupertinoText("Gray Button")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    CupertinoText(
                        text = "Notifications",
                        style = CupertinoTheme.typography.body,
                        modifier = Modifier.weight(1f)
                    )
                    CupertinoSwitch(
                        checked = notifications,
                        onCheckedChange = { notifications = it }
                    )
                }

                CupertinoText(
                    text = "Slider",
                    style = CupertinoTheme.typography.headline
                )
                CupertinoSlider(
                    value = slider,
                    onValueChange = { slider = it }
                )

                CupertinoSegmentedControl(selectedTabIndex = selectedTab) {
                    CupertinoSegmentedControlTab(
                        onClick = { selectedTab = 0 },
                        isSelected = selectedTab == 0
                    ) {
                        CupertinoText("One")
                    }
                    CupertinoSegmentedControlTab(
                        onClick = { selectedTab = 1 },
                        isSelected = selectedTab == 1
                    ) {
                        CupertinoText("Two")
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CupertinoActivityIndicator()
                    CupertinoText(
                        text = "Loading",
                        style = CupertinoTheme.typography.footnote
                    )
                }
            }
        }
    }
}
