package com.rzhurid.navigation

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.rzhurid.navigation.ext.serializableType
import com.rzhurid.navigation.params.User
import kotlinx.serialization.Serializable
import kotlin.reflect.typeOf

sealed interface NavigableRoute : Navigable {

    sealed interface OnboardingRoute : Navigable {

        @Serializable
        data object Greeting : OnboardingRoute
    }

    sealed interface LoginRoute : Navigable {

        @Serializable
        data object Login : LoginRoute

    }

    sealed interface Home : NavigableRoute {

        @Serializable
        data object First : Home

        @Serializable
        data object Second : Home

        @Serializable
        data object Third : Home

        @Serializable
        data object Four : Home
    }

    sealed interface Profile : NavigableRoute {

        @Serializable
        data object Main : Profile

        @Serializable
        data class Details(val user: User) : Profile {
            companion object {
                val typeMap = mapOf(typeOf<User>() to serializableType<User>())

                fun from(savedStateHandle: SavedStateHandle) =
                    savedStateHandle.toRoute<User>(typeMap)
            }
        }
    }

}
