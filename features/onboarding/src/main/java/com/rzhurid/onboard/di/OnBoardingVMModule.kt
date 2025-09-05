package com.rzhurid.onboard.di

import com.rzhurid.onboard.vm.GetInStartedViewModel
import org.koin.dsl.module

val koinOnBoardingVMModule = module {
    factory {
        GetInStartedViewModel(
            appNavigator = get(),
        )
    }
}