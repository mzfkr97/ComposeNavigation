package com.rzhurid.navigation.di

import com.rzhurid.navigation.AppNavigator
import com.rzhurid.navigation.AppNavigatorImpl
import org.koin.core.module.Module
import org.koin.dsl.module

val koinNavigationModule: Module = module {
    single<AppNavigator> {
        AppNavigatorImpl()
    }
}