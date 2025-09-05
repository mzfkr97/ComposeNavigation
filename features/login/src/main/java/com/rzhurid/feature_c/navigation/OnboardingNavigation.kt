package com.rzhurid.feature_c.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.rzhurid.feature_c.LoginScreen
import com.rzhurid.navigation.GlobalNavGraph
import com.rzhurid.navigation.NavigableRoute.LoginRoute

fun NavGraphBuilder.loginFeatureGraph() =
    navigation<GlobalNavGraph.Login>(
        startDestination = LoginRoute.Login,
    ) {
        composable<LoginRoute.Login> {
            LoginScreen()
        }
    }
