package com.example.demo1_customtheme.ui.composables

import android.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.demo1_customtheme.ui.theme.AppTheme

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit
){
    Button(
        modifier = modifier,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = AppTheme.colorScheme.primary,
            contentColor = AppTheme.colorScheme.onPrimary
        ),
        shape = AppTheme.shape.button,
        border = BorderStroke(4.dp, AppTheme.colorScheme.onPrimary)
    ){
        Text(
            text = label,
            style = AppTheme.typography.labelLarge,
            color = AppTheme.colorScheme.onPrimary
        )
    }
}

@Composable
fun SecondaryButton(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit
){
    Button(
        modifier = modifier,
        onClick = onClick,
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = AppTheme.colorScheme.secondary,
            contentColor = AppTheme.colorScheme.onSecondary
        ),
        shape = AppTheme.shape.button,
        border = BorderStroke(4.dp, AppTheme.colorScheme.onSecondary)
    ){
        Text(
            text = label,
            style = AppTheme.typography.labelLarge,
            color = AppTheme.colorScheme.onSecondary
        )
    }
}