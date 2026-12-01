package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.AccentBlueContainer
import com.example.ui.theme.ExamRed
import com.example.ui.theme.ExamRedContainer
import com.example.ui.theme.ExamRedDeep
import com.example.ui.theme.OnAccentBlueContainer
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SlateInk
import com.example.ui.theme.SlateSecondary
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onSplashFinished: () -> Unit) {
  val alpha = remember { Animatable(0f) }
  val scale = remember { Animatable(0.92f) }

  LaunchedEffect(Unit) {
    alpha.animateTo(1f, animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing))
    scale.animateTo(1f, animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing))
    delay(700L)
    onSplashFinished()
  }

  Box(
    modifier =
      Modifier.fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(PureWhite, PureWhite, ExamRedContainer.copy(alpha = 0.25f))
          )
        )
        .windowInsetsPadding(WindowInsets.safeDrawing)
        .testTag("splash_screen"),
  ) {
    // Top Merah-Putih-Biru Accent Bar
    Row(modifier = Modifier.fillMaxWidth().height(6.dp).align(Alignment.TopCenter)) {
      Box(modifier = Modifier.weight(1.4f).height(6.dp).background(ExamRed))
      Box(modifier = Modifier.weight(0.6f).height(6.dp).background(AccentBlue))
    }

    Column(
      modifier =
        Modifier.align(Alignment.Center)
          .padding(horizontal = 28.dp)
          .alpha(alpha.value)
          .scale(scale.value),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Surface(
        shape = RoundedCornerShape(26.dp),
        color = ExamRed,
        shadowElevation = 10.dp,
        border = BorderStroke(3.dp, PureWhite),
        modifier = Modifier.size(116.dp),
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_app_icon_foreground),
          contentDescription = "Logo Exam Jitu QR Generator",
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
      }

      Spacer(modifier = Modifier.height(22.dp))

      Text(
        text = stringResource(R.string.app_brand_main),
        style = MaterialTheme.typography.headlineMedium,
        fontSize = 30.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = 2.sp,
        color = SlateInk,
        textAlign = TextAlign.Center,
      )

      Text(
        text = stringResource(R.string.app_brand_sub),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        letterSpacing = 3.sp,
        color = ExamRed,
        textAlign = TextAlign.Center,
      )

      Spacer(modifier = Modifier.height(14.dp))

      Surface(
        shape = RoundedCornerShape(10.dp),
        color = AccentBlueContainer,
      ) {
        Text(
          text = stringResource(R.string.app_slogan),
          style = MaterialTheme.typography.labelLarge,
          color = OnAccentBlueContainer,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
        )
      }

      Spacer(modifier = Modifier.height(20.dp))

      LinearProgressIndicator(
        color = ExamRed,
        trackColor = ExamRedContainer,
        modifier = Modifier.size(width = 140.dp, height = 4.dp),
      )
    }

    Column(
      modifier = Modifier.align(Alignment.BottomCenter).padding(horizontal = 24.dp, vertical = 24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Text(
        text = stringResource(R.string.app_institution),
        style = MaterialTheme.typography.labelLarge,
        color = ExamRedDeep,
        fontWeight = FontWeight.Bold,
        letterSpacing = 0.8.sp,
        textAlign = TextAlign.Center,
      )
      Text(
        text = stringResource(R.string.app_philosophy),
        style = MaterialTheme.typography.labelSmall,
        color = SlateSecondary,
        textAlign = TextAlign.Center,
      )
    }
  }
}
