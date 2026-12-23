package com.app.training.di

import com.app.training.core.common.di.commonModule
import com.app.training.core.designsystem.R as DesignR
import com.app.training.core.navigation.di.navigationModule
import com.app.training.data.di.dataModule
import com.app.training.data.local.datastore.DataStoreConfig
import com.app.training.data.local.db.DatabaseConfig
import com.app.training.data.reminder.NotificationConfig
import com.app.training.domain.di.domainModule
import com.app.training.presentation.mainmenu.di.mainMenuModule
import com.app.training.presentation.onboarding.di.onboardingModule
import com.app.training.presentation.settings.di.settingsModule
import com.app.training.presentation.statistics.di.statisticsModule
import com.app.training.presentation.timer.di.timerModule
import org.koin.core.module.Module
import org.koin.dsl.module

private val appConfigModule = module {
    single { DatabaseConfig(name = "fitflow_db") }
    single { DataStoreConfig(name = "fitflow_settings") }
    single { NotificationConfig(smallIconResId = DesignR.drawable.icon_logo_app) }
}

val appModules: List<Module> = listOf(
    appConfigModule,
    commonModule,
    domainModule,
    dataModule,
    navigationModule,
    onboardingModule,
    mainMenuModule,
    timerModule,
    settingsModule,
    statisticsModule,
)
