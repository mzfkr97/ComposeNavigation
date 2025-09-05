package com.rzhurid.profilefeature.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.rzhurid.navigation.NavigableRoute.Profile
import com.rzhurid.profilefeature.screens.ProfileDetailsScreen
import com.rzhurid.profilefeature.screens.ProfileScreen

fun NavGraphBuilder.profileFeatureGraph(onToolbarIconClicked: (() -> Unit)? = null) {
    composable<Profile.Main> {
        ProfileScreen(onIconClicked = onToolbarIconClicked)
    }
    composable<Profile.Details>(
        typeMap = Profile.Details.typeMap,
        enterTransition = {
            return@composable slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Up,
                tween(300)
            ) + fadeIn()
        },
        popExitTransition = {
            return@composable slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Down,
                tween(300)
            )+ fadeOut()
        }
    ) { navBackStackEntry ->
        ProfileDetailsScreen(navBackStackEntry.toRoute<Profile.Details>().user)
    }
}