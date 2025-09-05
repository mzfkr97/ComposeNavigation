package com.rzhurid.navigation

import androidx.navigation.NavController

fun NavController.handleNavigationIntent(
    intent: NavigationIntent,
    handleBackPressed: () -> Unit
) {
    when (intent) {
        is NavigationIntent.NavigateBack -> {
            handleBackPressed.invoke()

            intent.route?.let { route ->
                popBackStack(
                    route = route,
                    inclusive = intent.inclusive
                )
            } ?: run {
                popBackStack()
            }
        }
        is NavigationIntent.NavigateTo -> {
            navigate(
                route = intent.route,
            ) {
                intent.popUpToRoute?.let { route ->
                    popUpTo(route) {
                        inclusive = intent.inclusive
                    }
                }
            }
        }
    }
}
