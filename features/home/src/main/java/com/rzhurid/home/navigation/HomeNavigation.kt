package com.rzhurid.home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.rzhurid.navigation.NavigableRoute
import com.rzhurid.home.screens.HomeScreen

fun NavGraphBuilder.homeTabsGraph(onToolbarIconClicked: (() -> Unit)? = null) {
    composable<NavigableRoute.Home.Second> {
        HomeScreen("Shared Elements") {
            onToolbarIconClicked?.invoke()
        }
    }
    composable<NavigableRoute.Home.Third> {
        HomeScreen("Report") {
            onToolbarIconClicked?.invoke()
        }
    }
    composable<NavigableRoute.Home.Four> { navBackStackEntry ->
        HomeScreen("Notification") {
            onToolbarIconClicked?.invoke()
        }
    }
}
