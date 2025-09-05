package com.rzhurid.composemultimodulenavigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.rzhurid.onboard.navigation.onBoardingFeatureGraph
import com.rzhurid.feature_c.navigation.loginFeatureGraph
import com.rzhurid.navigation.GlobalNavGraph
import com.rzhurid.profilefeature.navigation.profileFeatureGraph

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = GlobalNavGraph.Onboarding
    ) {
        onBoardingFeatureGraph()

        loginFeatureGraph()

        composable<GlobalNavGraph.Home> {
            HomeScreen()
        }

        profileFeatureGraph()
    }
}