package com.example.testappfortren.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val GreenMain = Color(0xFF2a3016)

val GrayMain = Color(0xFF1f1f1f)

val WhiteMain = Color(0xFFfbfbfb)

val GraySecondary = Color(0xFF3a3a3a)

val BackGroundBlack = Color(0xFF000000)
@Immutable
data class Colors(
    val greenMain: Color,
    val grayMain: Color,
    val whiteMain: Color,
    val graySecondary: Color,
    val backGroundBlack: Color,

)
val colors = Colors(
    greenMain = GreenMain,
    grayMain = GrayMain,
    whiteMain = WhiteMain,
    graySecondary = GraySecondary,
    backGroundBlack = BackGroundBlack
)

val LocalAppColors = staticCompositionLocalOf<Colors>{
    colors
}