package com.app.training

import com.app.training.core.navigation.AppNavigator
import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import com.app.training.core.navigation.di.navigationModule
import com.app.training.presentation.mainmenu.di.mainMenuModule
import com.app.training.presentation.onboarding.di.onboardingModule
import com.app.training.presentation.settings.di.settingsModule
import com.app.training.presentation.statistics.di.statisticsModule
import com.app.training.presentation.timer.di.timerModule
import org.junit.Assert.assertEquals
import org.junit.Test
import org.koin.dsl.koinApplication

class NavEntryContributorsTest {

    @Test
    fun allFiveFeatureModulesRegisterNavEntryContributors() {
        val koinApp = koinApplication {
            modules(
                navigationModule,
                onboardingModule,
                mainMenuModule,
                timerModule,
                settingsModule,
                statisticsModule
            )
        }
        try {
            val contributors = koinApp.koin.getAll<NavEntryContributor>()
            assertEquals(5, contributors.size)

            val navigator = koinApp.koin.get<AppNavigator>()
            assertEquals(listOf(ScreenNavKey.Onboarding), navigator.backStack.toList())

            navigator.replaceAll(ScreenNavKey.MainMenu)
            assertEquals(listOf(ScreenNavKey.MainMenu), navigator.backStack.toList())

            navigator.navigate(ScreenNavKey.Settings)
            assertEquals(2, navigator.backStack.size)
            navigator.navigate(ScreenNavKey.Settings) // duplicate guard
            assertEquals(2, navigator.backStack.size)
            navigator.navigateBack()
            assertEquals(listOf(ScreenNavKey.MainMenu), navigator.backStack.toList())

            navigator.navigate(ScreenNavKey.Timer(isContinue = true))
            navigator.navigate(ScreenNavKey.Statistics)
            navigator.returnToRoot()
            assertEquals(listOf(ScreenNavKey.MainMenu), navigator.backStack.toList())

            val drawer = koinApp.koin.get<com.app.training.core.navigation.AppDrawerController>()
            assertEquals(false, drawer.isOpen.value)
            drawer.open()
            assertEquals(true, drawer.isOpen.value)
            drawer.close()
            assertEquals(false, drawer.isOpen.value)
            drawer.toggle()
            assertEquals(true, drawer.isOpen.value)
        } finally {
            koinApp.close()
        }
    }
}
