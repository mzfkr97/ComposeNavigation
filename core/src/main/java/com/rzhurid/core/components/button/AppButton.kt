package com.rzhurid.core.components.button

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.rzhurid.core.components.theme.AppTheme

@Composable
fun AppButton(
    modifier: Modifier = Modifier,
    text: String,
    isEnabled: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    Button(
        modifier = modifier
            .fillMaxWidth(),
        enabled = isEnabled,
        colors = ButtonColors(
            containerColor = AppTheme.colorScheme.primary,
            contentColor = AppTheme.colorScheme.onPrimary,
            disabledContainerColor = AppTheme.colorScheme.secondary,
            disabledContentColor = AppTheme.colorScheme.onPrimary,
        ),
        shape = RoundedCornerShape(AppTheme.dimensions.xxMedium),
        onClick = {
            onClick?.invoke()
        }
    ) {
        Text(
            modifier = Modifier.padding(AppTheme.dimensions.small),
            text = text,
            textAlign = TextAlign.Center,
            fontSize = AppTheme.localFontsSize.xxxSmall
        )
    }
}