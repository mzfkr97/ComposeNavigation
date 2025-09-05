package com.rzhurid.feature_c.di

import com.rzhurid.feature_c.vm.LoginViewModel
import org.koin.dsl.module

val koinFeatureLoginVMModule = module {
    factory {
        LoginViewModel(
            appNavigator = get(),
        )
    }
}