package com.rzhurid.feature_c

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.rzhurid.core.components.button.AppButton
import com.rzhurid.core.components.theme.AppTheme
import com.rzhurid.feature_c.vm.LoginViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
internal fun LoginScreen() {
    val viewModel = koinViewModel<LoginViewModel>()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    bottom = AppTheme.dimensions.buttonHeightLarge,
                    start = AppTheme.dimensions.xxMedium,
                    end = AppTheme.dimensions.xxMedium
                ),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Hello, this is login feature!",
                fontSize = AppTheme.localFontsSize.xxMedium,
                textAlign = TextAlign.Center,
                color = Color.Black,
                modifier = Modifier.fillMaxWidth()
            )
        }

        AppButton(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(
                    start = AppTheme.dimensions.xxMedium,
                    end = AppTheme.dimensions.xxMedium,
                    bottom = AppTheme.dimensions.xxMedium,
                ),
            text = "Continue"
        ) {
            viewModel.navigate()
        }
    }
}