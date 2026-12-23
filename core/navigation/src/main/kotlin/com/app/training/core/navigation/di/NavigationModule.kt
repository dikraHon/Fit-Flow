package com.app.training.core.navigation.di

import com.app.training.core.navigation.AppDrawerController
import com.app.training.core.navigation.AppNavigator
import com.app.training.core.navigation.BackStackAppNavigator
import com.app.training.core.navigation.DefaultAppDrawerController
import org.koin.dsl.module

val navigationModule = module {
    single<AppNavigator> { BackStackAppNavigator() }
    single<AppDrawerController> { DefaultAppDrawerController() }
}
