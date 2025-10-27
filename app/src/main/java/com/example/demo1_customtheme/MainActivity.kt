package com.example.demo1_customtheme

import android.R
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demo1_customtheme.ui.composables.PrimaryButton
import com.example.demo1_customtheme.ui.composables.SecondaryButton
import com.example.demo1_customtheme.ui.theme.AppTheme
// mode
// /Users/katiesanders/Library/Android/sdk/platform-tools/adb shell cmd uimode night yes
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = AppTheme.colorScheme.background
                ) {
                    Scaffold (containerColor = AppTheme.colorScheme.background){ innerPadding ->
                        Content(innerPadding)
                    }
                }
            }
        }
    }
}

@Composable
private fun Content(innerPadding: PaddingValues) {
    val isDark = isSystemInDarkTheme()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Large Custom title",
            color = AppTheme.colorScheme.onSecondary,
            style = AppTheme.typography.titleLarge
        )
        Text(
            text = "Normal Custom title",
            color = AppTheme.colorScheme.onSecondary,
            style = AppTheme.typography.titleNormal
        )
        PrimaryButton(
            modifier = Modifier.fillMaxWidth(),
            label = "I am a primary button",
            onClick = {
                Toast.makeText(
                    context,
                    "Primary button clicked",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        SecondaryButton(
            modifier = Modifier.fillMaxWidth(),
            label = "I am a secondary button",
            onClick = {
                Toast.makeText(
                    context,
                    "Secondary button clicked",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isSystemInDarkTheme()) "Dark Mode Active" else "Light Mode Active",
            color = AppTheme.colorScheme.onBackground
        )
    }
}