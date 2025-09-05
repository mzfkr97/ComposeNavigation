package com.rzhurid.profilefeature.di

import com.rzhurid.navigation.params.User
import com.rzhurid.profilefeature.vm.ProfileDetailScreenViewModel
import com.rzhurid.profilefeature.vm.ProfileScreenViewModel
import org.koin.dsl.module

val koinProfileScreenViewModel = module {
    factory {
        ProfileScreenViewModel(
            appNavigator = get(),
        )
    }
    factory { (user: User) ->
        ProfileDetailScreenViewModel(
            user = get(),
            appNavigator = get(),
        )
    }
}