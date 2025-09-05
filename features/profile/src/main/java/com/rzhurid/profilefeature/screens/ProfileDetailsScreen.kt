package com.rzhurid.profilefeature.screens

import android.R.attr.text
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.rzhurid.core.components.theme.AppTheme
import com.rzhurid.navigation.params.User
import com.rzhurid.profilefeature.vm.ProfileDetailScreenViewModel
import com.rzhurid.profilefeature.vm.ProfileDetailScreenViewModel.ViewState
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ProfileDetailsScreen(user: User) {
    val viewModel = koinViewModel<ProfileDetailScreenViewModel>(
        parameters = { parametersOf(user) }
    )

    val viewState: ViewState by viewModel.uiState.collectAsStateWithLifecycle(
        initialValue = viewModel.stateValue,
        minActiveState = Lifecycle.State.STARTED,
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "ProfileDetailsScreen")
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors().copy(
                    containerColor = AppTheme.colorScheme.background
                ),
            )
        },
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                AsyncImage(
                    modifier = Modifier
                        .clip(CircleShape)
                        .border(
                            width = AppTheme.dimensions.micro,
                            color = AppTheme.colorScheme.primary,
                            shape = CircleShape
                        )
                        .size(AppTheme.dimensions.huge),
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(viewState.user.imgUrl)
                        .crossfade(true)
                        .build(),
                    placeholder = null,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "${viewState.user.useName}\n${viewState.user.userInfo}",
                    style = AppTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Apply",
                    color = AppTheme.colorScheme.primary,
                    modifier = Modifier.clickable {
                        viewModel.back()
                    }
                )
            }
        }
    }
}

