package com.example.testappfortren.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.testappfortren.R

private val quinoa = FontFamily(
    Font(R.font.fontspring_quinoasc_light, FontWeight.Light),
    Font(R.font.fontspring_quinoasc_medium, FontWeight.Medium),
    Font(R.font.fontspring_quinoasc_semibold, FontWeight.SemiBold),
    Font(R.font.fontspring_quinoasc_ultrabold, FontWeight.ExtraBold),

    )

data class Typography(
    val head1: TextStyle = TextStyle(
        fontFamily = quinoa,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 32.sp,
        lineHeight = 34.sp
    ),
    val body1: TextStyle = TextStyle(
        fontFamily = quinoa,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 14.sp
    ),
    val bodyAccent: TextStyle = TextStyle(
        fontFamily = quinoa,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 14.sp,
    ),
)
val LocalAppTypography = staticCompositionLocalOf {
    com.example.testappfortren.ui.theme.Typography()
}

val MaterialTypography = Typography()