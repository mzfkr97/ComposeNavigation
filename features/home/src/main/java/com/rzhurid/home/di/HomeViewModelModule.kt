package com.rzhurid.home.di

import com.rzhurid.home.vm.HomeViewModel
import org.koin.dsl.module

val koinHomeViewModelModule = module {

    factory {
        HomeViewModel(
            appNavigator = get(),
        )
    }
}