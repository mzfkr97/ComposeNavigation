package com.rzhurid.home.vm

import androidx.lifecycle.ViewModel
import com.rzhurid.navigation.AppNavigator
import com.rzhurid.navigation.GlobalNavGraph

class HomeViewModel(
    private val appNavigator: AppNavigator,
): ViewModel() {

    fun onLetsStartActionClicked() {
        appNavigator.navigateTo(
            destination = GlobalNavGraph.Login,
        )
    }
}