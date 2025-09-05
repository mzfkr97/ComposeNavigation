package com.rzhurid.composemultimodulenavigation

import android.app.Application
import com.rzhurid.onboard.di.koinOnBoardingVMModule
import com.rzhurid.composemultimodulenavigation.di.koinAppActivityModule
import com.rzhurid.feature_c.di.koinFeatureLoginVMModule
import com.rzhurid.home.di.koinHomeViewModelModule
import com.rzhurid.navigation.di.koinNavigationModule
import com.rzhurid.profilefeature.di.koinProfileScreenViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@App)

            modules(
                koinAppActivityModule,
                koinOnBoardingVMModule,
                koinHomeViewModelModule,
                koinNavigationModule,
                koinFeatureLoginVMModule,
                koinProfileScreenViewModel,
            )
        }
    }
}