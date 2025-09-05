package com.rzhurid.onboard.vm

import androidx.lifecycle.ViewModel
import com.rzhurid.navigation.AppNavigator
import com.rzhurid.navigation.AppNavigator.Companion.POPUP_TO_ROOT
import com.rzhurid.navigation.GlobalNavGraph

class GetInStartedViewModel(
    private val appNavigator: AppNavigator,
): ViewModel() {

    fun onLetsStartActionClicked() {
        appNavigator.navigateTo(
            destination = GlobalNavGraph.Login,
            popUpToRoute = POPUP_TO_ROOT
        )
    }
}