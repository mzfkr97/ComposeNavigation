package com.rzhurid.feature_c.vm

import androidx.lifecycle.ViewModel
import com.rzhurid.navigation.AppNavigator
import com.rzhurid.navigation.AppNavigator.Companion.POPUP_TO_ROOT
import com.rzhurid.navigation.GlobalNavGraph

class LoginViewModel(
    private val appNavigator: AppNavigator,
) : ViewModel() {

    fun navigate() {
        appNavigator.navigateTo(
            destination = GlobalNavGraph.Home,
            popUpToRoute = POPUP_TO_ROOT
        )
    }
}