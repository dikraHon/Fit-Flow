package com.app.training.presentation.statistics.di

import com.app.training.core.navigation.AppDrawerController
import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import com.app.training.presentation.statistics.StatisticsScreen
import com.app.training.presentation.statistics.StatisticsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val statisticsModule = module {
    viewModel { StatisticsViewModel(get(), get(), get(), get(), get()) }
    single<NavEntryContributor>(named("statistics")) {
        val drawerController = get<AppDrawerController>()
        NavEntryContributor { navigator ->
            entry<ScreenNavKey.Statistics> {
                StatisticsScreen(
                    onOpenMenu = { drawerController.open() },
                    onNavigateBack = { navigator.navigateBack() }
                )
            }
        }
    }
}
