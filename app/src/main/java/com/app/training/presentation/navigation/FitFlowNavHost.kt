package com.app.training.presentation.navigation

import android.app.Activity
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.app.training.core.navigation.AppDrawerController
import com.app.training.core.navigation.AppNavigator
import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import com.app.training.ui.components.FitFlowDrawerContent
import com.app.training.ui.components.FitFlowDrawerItem
import org.koin.compose.getKoin
import org.koin.compose.koinInject

private const val ROUTE_MAIN_MENU = "mainmenu"
private const val ROUTE_STATISTICS = "statistics"
private const val ROUTE_SETTINGS = "settings"

@Composable
fun FitFlowNavHost(
    modifier: Modifier = Modifier,
    navigator: AppNavigator = koinInject(),
    drawerController: AppDrawerController = koinInject()
) {
    val context = LocalContext.current
    val koin = getKoin()
    val entryContributors = remember(koin) { koin.getAll<NavEntryContributor>() }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val isDrawerOpen by drawerController.isOpen.collectAsStateWithLifecycle()

    val currentKey = navigator.currentKey
    val isDrawerAllowed = currentKey != ScreenNavKey.Onboarding

    LaunchedEffect(isDrawerOpen, isDrawerAllowed) {
        if (!isDrawerAllowed && drawerState.isOpen) {
            drawerState.close()
            drawerController.close()
        } else if (isDrawerOpen && !drawerState.isOpen) {
            drawerState.open()
        } else if (!isDrawerOpen && drawerState.isOpen) {
            drawerState.close()
        }
    }

    LaunchedEffect(drawerState.currentValue) {
        if (drawerState.currentValue == DrawerValue.Closed && isDrawerOpen) {
            drawerController.close()
        }
    }

    val drawerItems = remember {
        listOf(
            FitFlowDrawerItem(
                id = ROUTE_MAIN_MENU,
                label = "Тренировка",
                icon = Icons.Outlined.Home
            ),
            FitFlowDrawerItem(
                id = ROUTE_STATISTICS,
                label = "Статистика",
                icon = Icons.Outlined.BarChart
            ),
            FitFlowDrawerItem(
                id = ROUTE_SETTINGS,
                label = "Настройки",
                icon = Icons.Outlined.Settings
            )
        )
    }

    val selectedId = when (currentKey) {
        ScreenNavKey.MainMenu, is ScreenNavKey.Timer, is ScreenNavKey.WorkoutResult -> ROUTE_MAIN_MENU
        ScreenNavKey.Statistics -> ROUTE_STATISTICS
        ScreenNavKey.Settings -> ROUTE_SETTINGS
        ScreenNavKey.Onboarding -> ""
    }

    val provider = remember(entryContributors, navigator) {
        entryProvider<ScreenNavKey> {
            entryContributors.forEach { contributor ->
                with(contributor) {
                    register(navigator)
                }
            }
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = isDrawerAllowed,
        scrimColor = Color.Black.copy(alpha = 0.55f),
        drawerContent = {
            FitFlowDrawerContent(
                items = drawerItems,
                selectedId = selectedId,
                onItemClick = { item ->
                    drawerController.close()
                    when (item.id) {
                        ROUTE_MAIN_MENU -> navigator.replaceAll(ScreenNavKey.MainMenu)
                        ROUTE_STATISTICS -> {
                            navigator.replaceAll(ScreenNavKey.MainMenu)
                            navigator.navigate(ScreenNavKey.Statistics)
                        }
                        ROUTE_SETTINGS -> {
                            navigator.replaceAll(ScreenNavKey.MainMenu)
                            navigator.navigate(ScreenNavKey.Settings)
                        }
                    }
                },
                onExitClick = {
                    drawerController.close()
                    (context as? Activity)?.finish()
                }
            )
        }
    ) {
        NavDisplay(
            backStack = navigator.backStack,
            onBack = {
                if (drawerState.isOpen) {
                    drawerController.close()
                } else {
                    navigator.navigateBack()
                }
            },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = provider,
            modifier = modifier
        )
    }
}
