package com.app.training.core.common.di

import com.app.training.core.common.coroutines.AppDispatchers
import com.app.training.core.common.coroutines.DefaultAppDispatchers
import com.app.training.core.common.time.SystemTimeProvider
import com.app.training.core.common.time.TimeProvider
import org.koin.dsl.module

val commonModule = module {
    single<TimeProvider> { SystemTimeProvider() }
    single<AppDispatchers> { DefaultAppDispatchers() }
}
