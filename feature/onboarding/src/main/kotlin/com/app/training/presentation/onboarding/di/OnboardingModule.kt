package com.app.training.presentation.onboarding.di

import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import com.app.training.presentation.onboarding.OnboardingScreen
import com.app.training.presentation.onboarding.OnboardingViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val onboardingModule = module {
    viewModel { OnboardingViewModel(get(), get()) }
    single<NavEntryContributor>(named("onboarding")) {
        NavEntryContributor { navigator ->
            entry<ScreenNavKey.Onboarding> {
                OnboardingScreen(
                    onNavigateToMainMenu = {
                        navigator.replaceAll(ScreenNavKey.MainMenu)
                    }
                )
            }
        }
    }
}
