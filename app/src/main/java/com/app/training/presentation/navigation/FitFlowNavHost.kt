package com.app.training.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.app.training.core.navigation.AppNavigator
import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import org.koin.compose.getKoin
import org.koin.compose.koinInject

@Composable
fun FitFlowNavHost(
    modifier: Modifier = Modifier,
    navigator: AppNavigator = koinInject()
) {
    val koin = getKoin()
    val entryContributors = remember(koin) { koin.getAll<NavEntryContributor>() }

    val provider = remember(entryContributors, navigator) {
        entryProvider<ScreenNavKey> {
            entryContributors.forEach { contributor ->
                with(contributor) {
                    register(navigator)
                }
            }
        }
    }

    NavDisplay(
        backStack = navigator.backStack,
        onBack = { navigator.navigateBack() },
        entryProvider = provider,
        modifier = modifier
    )
}
