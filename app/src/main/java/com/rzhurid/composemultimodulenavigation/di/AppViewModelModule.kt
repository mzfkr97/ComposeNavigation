package com.rzhurid.composemultimodulenavigation.di

import com.rzhurid.composemultimodulenavigation.activity.MainActivityViewModel
import org.koin.dsl.module

val koinAppActivityModule = module {
    factory {
        MainActivityViewModel(
            appNavigator = get()
        )
    }
}