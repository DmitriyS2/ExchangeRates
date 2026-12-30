package com.sd.exchangerates.presentation.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80,
)

//private val LightColorScheme = lightColorScheme(
//    primary = Purple40,
//    secondary = PurpleGrey40,
//    tertiary = Pink40
//
//    /* Other default colors to override
//    background = Color(0xFFFFFBFE),
//    surface = Color(0xFFFFFBFE),
//    onPrimary = Color.White,
//    onSecondary = Color.White,
//    onTertiary = Color.White,
//    onBackground = Color(0xFF1C1B1F),
//    onSurface = Color(0xFF1C1B1F),
//    */
//)
private val LightColorScheme = lightColorScheme(
    primary = Color.Yellow,          // фон кнопок (swap, refresh, change)
    onPrimary = Color.Black,         // цвет текста на кнопках
    background = Color.LightGray,    // фон экрана
    onBackground = Color.Black,      // основной текст
    surface = Color.LightGray,       // фон поверхностей (TextField и т.д.)
    onSurface = Color.Black,         // текст на поверхностях
    surfaceVariant = Color.LightGray,
    onSurfaceVariant = Color.Black,
)

@Composable
fun ExchangeRatesTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme

//    val view = LocalView.current
//    if (!view.isInEditMode) {
//        SideEffect {
//            val activity = view.context as Activity
//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//                activity.window.navigationBarColor = Color.Black.toArgb()
//                activity.window.statusBarColor = Color.Black.toArgb()
//            }
//        }
//    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}