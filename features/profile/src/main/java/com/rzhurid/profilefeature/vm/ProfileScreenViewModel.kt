package com.rzhurid.profilefeature.vm

import androidx.lifecycle.ViewModel
import com.rzhurid.navigation.AppNavigator
import com.rzhurid.navigation.NavigableRoute
import com.rzhurid.navigation.params.User

class ProfileScreenViewModel(appNavigator: AppNavigator) :
    ViewModel(),
    AppNavigator by appNavigator {

    fun toDetailsScreen() {
        navigateTo(
            destination = NavigableRoute.Profile.Details(
                User(
                    useName = "Chingachgook",
                    userInfo = "die große Schlange",
                    imgUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRttkqmIlP0nsDqi0EcJvAOSn48rpY_wF8kdg&s"
                )
            ),
        )
    }
}