package com.rzhurid.profilefeature.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.rzhurid.core.components.theme.AppTheme
import com.rzhurid.profilefeature.vm.ProfileScreenViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ProfileScreen(
    onIconClicked: (() -> Unit)? = null
) {
    val viewModel = koinViewModel<ProfileScreenViewModel>()
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "ProfileScreen",
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors().copy(
                    containerColor = AppTheme.colorScheme.background
                ),
                navigationIcon = {
                    IconButton(onClick = {
                        onIconClicked?.invoke()
                    }) {
                        AsyncImage(
                            modifier = Modifier
                                .clip(CircleShape)
                                .border(
                                    width = AppTheme.dimensions.micro,
                                    color = AppTheme.colorScheme.primary,
                                    shape = CircleShape
                                )
                                .size(AppTheme.dimensions.huge)
                                .clickable {
                                    onIconClicked?.invoke()
                                },
                            model = ImageRequest.Builder(LocalContext.current)
                                .data("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRttkqmIlP0nsDqi0EcJvAOSn48rpY_wF8kdg&s")
                                .crossfade(true)
                                .build(),
                            placeholder = null,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            contentPadding = innerPadding,
            modifier = Modifier.fillMaxSize()
        ) {
            (0 until 40 step 5).forEach { groupStart ->
                stickyHeader {
                    Text(
                        text = "Group ${groupStart / 5 + 1}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(12.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }

                items(5) { offset ->
                    val index = groupStart + offset
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .clickable {
                                viewModel.toDetailsScreen()
                            }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Иконка",
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Element #${index + 1}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }


}