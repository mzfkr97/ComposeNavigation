package com.rzhurid.composemultimodulenavigation

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.rzhurid.core.components.theme.AppTheme
import com.rzhurid.home.navigation.homeTabsGraph
import com.rzhurid.navigation.NavigableRoute
import com.rzhurid.profilefeature.navigation.profileFeatureGraph
import kotlinx.coroutines.launch

@Composable
internal fun HomeScreen() {

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val view = LocalView.current
    val window = (view.context as Activity).window

    LaunchedEffect(Unit) {
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
    }

    val onToolbarIconClicked: () -> Unit = {
        scope.launch {
            drawerState.open()
        }
    }
    val navController = rememberNavController()
    val startDestination = items.first()
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.hashCode()) }

    DisposableEffect(navController) {
        val listener = NavController.OnDestinationChangedListener { _, destination, _ ->
            val index =
                items.indexOfFirst { items.first().javaClass.canonicalName == destination.route }
            if (index != -1) {
                selectedDestination = index
            }
        }

        navController.addOnDestinationChangedListener(listener)

        onDispose {
            navController.removeOnDestinationChangedListener(listener)
        }
    }

    BackHandler(enabled = drawerState.isOpen) {
        scope.launch {
            drawerState.close()
        }
    }

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Drawer Title",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleLarge
                    )
                    HorizontalDivider()

                    Text(
                        "Section 1",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleMedium
                    )
                    NavigationDrawerItem(
                        label = { Text("Item 1") },
                        selected = false,
                        onClick = { /* Handle click */ }
                    )
                }
            }
        },
        drawerState = drawerState,
    ) {
        Scaffold(
            bottomBar = {
                NavigationBar(
                    windowInsets = NavigationBarDefaults.windowInsets,
                    containerColor = AppTheme.colorScheme.onPrimary
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        items.forEachIndexed { index, destination ->
                            NavigationBarItem(
                                selected = selectedDestination == index,
                                colors = NavigationBarItemDefaults.colors().copy(
                                    selectedIconColor = AppTheme.colorScheme.onBackground,
                                    selectedTextColor = AppTheme.colorScheme.onBackground,
                                    unselectedIconColor = AppTheme.colorScheme.outline,
                                    unselectedTextColor = AppTheme.colorScheme.outline,
                                    selectedIndicatorColor = AppTheme.colorScheme.surfaceBright,
                                ),
                                onClick = {
                                    selectedDestination = index
                                    navController.navigate(destination) {
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = getIcon(destination),
                                        contentDescription = null
                                    )
                                },
                                label = {
                                    Text(
                                        fontSize = AppTheme.localFontsSize.xSmall,
                                        textAlign = TextAlign.Center,
                                        text = getTitle(destination)
                                    )
                                }
                            )
                        }
                    }
                }
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = NavigableRoute.Profile.Main,
                Modifier.padding(bottom = paddingValues.calculateBottomPadding())
            ) {
                profileFeatureGraph(onToolbarIconClicked)
                homeTabsGraph(onToolbarIconClicked)
            }
        }
    }
}

private val items =
    listOf(
        NavigableRoute.Profile.Main,
        NavigableRoute.Home.Second,
        NavigableRoute.Home.Third,
        NavigableRoute.Home.Four,
    )

@Composable
private fun getIcon(route: NavigableRoute): ImageVector {
    return when (route) {
        NavigableRoute.Profile.Main -> Icons.Default.Menu
        NavigableRoute.Home.Second -> Icons.Default.Menu
        NavigableRoute.Home.Third -> Icons.Default.Menu
        NavigableRoute.Home.Four -> Icons.Default.Menu
        else -> {
            Icons.Default.Menu
        }
    }
}
@Composable
private fun getTitle(route: NavigableRoute): String {
    return when (route) {
        NavigableRoute.Profile.Main -> "Profile"
        NavigableRoute.Home.Second-> "Second"
        NavigableRoute.Home.Third -> "Third"
        NavigableRoute.Home.Four -> "Four"
        else -> {
            "Profile"
        }
    }
}
