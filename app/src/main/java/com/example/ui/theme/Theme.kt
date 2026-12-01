package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme =
  lightColorScheme(
    primary = ExamRed,
    onPrimary = PureWhite,
    primaryContainer = ExamRedContainer,
    onPrimaryContainer = OnExamRedContainer,
    secondary = AccentBlue,
    onSecondary = PureWhite,
    secondaryContainer = AccentBlueContainer,
    onSecondaryContainer = OnAccentBlueContainer,
    tertiary = ExamRedDeep,
    onTertiary = PureWhite,
    background = SoftWhiteBackground,
    onBackground = SlateInk,
    surface = PureWhite,
    onSurface = SlateInk,
    surfaceVariant = SoftGraySurface,
    onSurfaceVariant = SlateSecondary,
    outline = SoftGrayBorder,
    outlineVariant = SoftGrayBorder,
    error = ErrorRed,
    onError = PureWhite,
    errorContainer = ErrorRedContainer,
    onErrorContainer = ErrorRed,
  )

private val DarkColorScheme =
  darkColorScheme(
    primary = Color(0xFFF87171),
    onPrimary = Color(0xFF450A0A),
    primaryContainer = ExamRedDeep,
    onPrimaryContainer = ExamRedContainer,
    secondary = AccentBlueBright,
    onSecondary = PureWhite,
    secondaryContainer = AccentBlueDeep,
    onSecondaryContainer = AccentBlueContainer,
    background = Color(0xFF0F172A),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF111827),
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFFCBD5E1),
    outline = Color(0xFF334155),
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A),
  )

private val ExamJituShapes =
  Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
  )

@Composable
fun SnipExamQrTheme(
  darkTheme: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    shapes = ExamJituShapes,
    content = content,
  )
}
