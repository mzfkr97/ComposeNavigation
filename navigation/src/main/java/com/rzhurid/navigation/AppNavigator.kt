package com.rzhurid.navigation

import kotlinx.coroutines.channels.Channel

interface AppNavigator {

    companion object {
        const val POPUP_TO_ROOT = 0
    }

    val navigationChannel: Channel<NavigationIntent>

    fun navigateBack(
        route: String? = null,
        inclusive: Boolean = false
    )

    fun navigateTo(
        destination: Navigable,
        popUpToRoute: Int? = null,
        inclusive: Boolean = false,
        isSingleTop: Boolean = false,
    )
}
