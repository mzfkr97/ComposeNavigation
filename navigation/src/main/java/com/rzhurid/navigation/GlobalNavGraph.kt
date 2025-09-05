package com.rzhurid.navigation

import kotlinx.serialization.Serializable

sealed interface GlobalNavGraph : Navigable {

    @Serializable
    data object Onboarding : GlobalNavGraph

    @Serializable
    data object Login : GlobalNavGraph

    @Serializable
    data object Home : GlobalNavGraph
}
