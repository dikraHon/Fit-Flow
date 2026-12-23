package com.app.training

import android.app.Application
import android.content.pm.ApplicationInfo
import com.app.training.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class FitFlowApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val isDebuggable = (applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0

        startKoin {
            if (isDebuggable) {
                androidLogger(Level.INFO)
            }
            androidContext(this@FitFlowApplication)
            modules(appModules)
        }
    }
}
