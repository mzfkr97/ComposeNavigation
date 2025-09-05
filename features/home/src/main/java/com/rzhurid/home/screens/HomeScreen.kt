package com.rzhurid.home.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rzhurid.core.components.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HomeScreen(
    value: String,
    onIconClicked: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppTheme.colorScheme.background),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "ProfileDetailsScreen",
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors().copy(
                    containerColor = AppTheme.colorScheme.background
                ),
                actions = {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(AppTheme.colorScheme.primary)
                            .border(
                                width = AppTheme.dimensions.micro,
                                color = AppTheme.colorScheme.primary,
                                shape = CircleShape
                            )
                            .padding(
                                start = AppTheme.dimensions.xxxMicro,
                                top = AppTheme.dimensions.xxMicro,
                                end = AppTheme.dimensions.xxxMicro,
                                bottom = AppTheme.dimensions.xxMicro,
                            )
                    ) {
                        Text(
                            text = "Apply",
                            color = AppTheme.colorScheme.onPrimary,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                },
            )
            Text(
                text = "Onboarding - ${value}",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {

            }) {
                Text("Next")
            }
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = {

            }) {
                Text("Cancel")
            }
        }
    }
}