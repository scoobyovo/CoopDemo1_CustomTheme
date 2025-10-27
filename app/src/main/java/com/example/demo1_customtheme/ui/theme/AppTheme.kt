package com.example.demo1_customtheme.ui.theme

import android.util.Log
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val darkColorScheme = AppColorScheme(
    background = Color(0xFF1E1F1D),
    onBackground = Color(0xFFE6E4DF),
    primary = Color(0xFF91BCA8),
    onPrimary = Color(0xFF1C1C1C),
    secondary = Color(0xFFA28E6A),
    onSecondary = Color(0xFFF6F4EE)
)
private val lightColorScheme = AppColorScheme(
    background = Color(0xFFF4F3EF),
    onBackground = Color(0xFF2E2E2E),
    primary = Color(0xFF5B8A72),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFFC9B79C),
    onSecondary = Color(0xFF3D3A35)
)

private val typography = AppTypography(
    titleLarge = TextStyle(
        fontFamily = PowerOfDragon,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
    ),
    titleNormal = TextStyle(
        fontFamily = PowerOfDragon,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp
    ),
    body = TextStyle(
        fontFamily = Gothikka,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    labelLarge = TextStyle(
        fontFamily = Gothikka,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp
    ),
    labelNormal = TextStyle(
        fontFamily = Gothikka,
        fontSize = 14.sp
    ),
    labelSmall = TextStyle(
        fontFamily = Gothikka,
        fontSize = 12.sp
    )
)

private val shape = AppShape(
    container = RoundedCornerShape(12.dp),
    button = RoundedCornerShape(50)
)

private val size = AppSize(
    large = 24.dp,
    medium = 16.dp,
    normal = 12.dp,
    small = 8.dp
)

@Composable
fun AppTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
){
    val colorScheme = remember(isDarkTheme){
        if (isDarkTheme) darkColorScheme else lightColorScheme
    }
    val rippleIndication = ripple()
    CompositionLocalProvider(
        LocalAppColorScheme provides colorScheme,
        LocalAppTypography provides typography,
        LocalAppShape provides shape,
        LocalAppSize provides size,
        LocalIndication provides rippleIndication,
    ) {
        content()
    }
}

object AppTheme{
    val colorScheme: AppColorScheme
        @Composable get() = LocalAppColorScheme.current

    val typography: AppTypography
        @Composable get() = LocalAppTypography.current

    val shape: AppShape
        @Composable get() = LocalAppShape.current

    val size: AppSize
        @Composable get() = LocalAppSize.current
}