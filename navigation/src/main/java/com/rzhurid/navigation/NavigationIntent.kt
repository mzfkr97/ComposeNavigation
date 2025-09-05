package com.rzhurid.navigation

sealed interface NavigationIntent {

    data class NavigateTo(
        val route: Navigable,
        val popUpToRoute: Int? = null,
        val inclusive: Boolean = false,
        val isSingleTop: Boolean = false
    ) : NavigationIntent

    data class NavigateBack(
        val route: String? = null,
        val inclusive: Boolean = false
    ) : NavigationIntent
}
