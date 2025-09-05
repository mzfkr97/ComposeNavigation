package com.rzhurid.profilefeature.vm

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import com.rzhurid.core.UiStateDelegate
import com.rzhurid.core.UiStateDelegateImpl
import com.rzhurid.navigation.AppNavigator
import com.rzhurid.navigation.params.User

class ProfileDetailScreenViewModel(
    private val user: User,
    private val appNavigator: AppNavigator,
) : ViewModel(),
    UiStateDelegate<ProfileDetailScreenViewModel.ViewState, Unit> by UiStateDelegateImpl(
        initialViewState = ViewState(user)
    ) {

    @Immutable
    data class ViewState(
        val user: User,
    )

    fun back() {
        appNavigator.navigateBack()
    }
}