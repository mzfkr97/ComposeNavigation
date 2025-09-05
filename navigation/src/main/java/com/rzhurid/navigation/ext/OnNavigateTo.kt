package com.rzhurid.navigation.ext

import androidx.navigation.NavOptionsBuilder
import com.rzhurid.navigation.NavigationIntent

typealias OnNavigateTo = (NavigationIntent, NavOptionsBuilder.() -> Unit) -> Unit
