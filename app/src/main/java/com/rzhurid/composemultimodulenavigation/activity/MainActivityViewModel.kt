package com.rzhurid.composemultimodulenavigation.activity

import androidx.lifecycle.ViewModel
import com.rzhurid.navigation.AppNavigator

class MainActivityViewModel(appNavigator: AppNavigator) : ViewModel(), AppNavigator by appNavigator