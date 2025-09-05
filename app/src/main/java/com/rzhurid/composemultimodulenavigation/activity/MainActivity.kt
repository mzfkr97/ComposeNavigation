package com.rzhurid.composemultimodulenavigation.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.rzhurid.composemultimodulenavigation.AppNavHost
import com.rzhurid.core.components.theme.ComposeMultimoduleNavigationTheme
import com.rzhurid.navigation.handleNavigationIntent
import kotlinx.coroutines.flow.receiveAsFlow
import org.koin.compose.viewmodel.koinViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            val navController = rememberNavController()
            val viewModel = koinViewModel<MainActivityViewModel>()

            LaunchedEffect(
                key1 = this,
                key2 = navController,
                key3 = viewModel.navigationChannel
            ) {
                viewModel.navigationChannel.receiveAsFlow().collect { intent ->
                    if (this@MainActivity.isFinishing) {
                        return@collect
                    }

                    navController.handleNavigationIntent(intent) {
                        // TODO handle back press
                    }
                }
            }
            ComposeMultimoduleNavigationTheme {
                Surface(
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                    ) {
                        AppNavHost(navController)
                    }
                }
            }
        }
    }
}