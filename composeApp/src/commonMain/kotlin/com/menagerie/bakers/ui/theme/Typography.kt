package com.menagerie.bakers.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.menagerie.bakers.SettingsHolder

fun getTypography(fontFamily: FontFamily): Typography {
    return Typography(
        headlineLarge = TextStyle(
            fontWeight = FontWeight.Light,
            fontSize = 45.sp.adjustFontSize(),
            letterSpacing = (-1.5).sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
        headlineMedium = TextStyle(
            fontWeight = FontWeight.Light,
            fontSize = 35.sp.adjustFontSize(),
            letterSpacing = (-0.5).sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
        headlineSmall = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 30.sp.adjustFontSize(),
            letterSpacing = 0.sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
        displayLarge = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 25.sp.adjustFontSize(),
            letterSpacing = 0.25.sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
        displayMedium = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 20.sp.adjustFontSize(),
            letterSpacing = 0.sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
        displaySmall = TextStyle(
            fontWeight = FontWeight.Medium,
            fontSize = 15.sp.adjustFontSize(),
            letterSpacing = 0.15.sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
        bodyLarge = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp.adjustFontSize(),
            letterSpacing = 0.5.sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
        bodyMedium = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp.adjustFontSize(),
            letterSpacing = 0.25.sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
        bodySmall = TextStyle(
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp.adjustFontSize(),
            letterSpacing = 1.25.sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
        labelSmall = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 10.sp.adjustFontSize(),
            letterSpacing = 0.4.sp.adjustFontSize(),
            fontFamily = fontFamily
        ),
    )
}

fun TextUnit.adjustFontSize(): TextUnit {
    return if (this.isSp) {
        (this.value * SettingsHolder.textScale.value).sp
    } else {
        this
    }
}