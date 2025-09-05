package com.rzhurid.onboard.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.rzhurid.navigation.GlobalNavGraph
import com.rzhurid.navigation.NavigableRoute.*
import com.rzhurid.onboard.screens.GetInStartedScreen

fun NavGraphBuilder.onBoardingFeatureGraph(): Unit =
    navigation<GlobalNavGraph.Onboarding>(
        startDestination = OnboardingRoute.Greeting,
    ) {
        composable<OnboardingRoute.Greeting> {
            GetInStartedScreen()
        }
    }
