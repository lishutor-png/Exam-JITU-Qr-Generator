package com.example.ui.screens

import android.graphics.BitmapFactory
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.repository.SavedLogoInfo
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.AccentBlueContainer
import com.example.ui.theme.ExamRed
import com.example.ui.theme.ExamRedContainer
import com.example.ui.theme.ExamRedDark
import com.example.ui.theme.ExamRedDeep
import com.example.ui.theme.OnAccentBlueContainer
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftGrayBorder
import com.example.ui.theme.SoftGraySurface

@Composable
fun HomeScreen(
  savedLogoInfo: SavedLogoInfo?,
  historyCount: Int,
  onNavigateToCreateQr: () -> Unit,
  onNavigateToScanQr: () -> Unit,
  onNavigateToManageLogo: () -> Unit,
  onNavigateToHistory: () -> Unit,
) {
  val logoThumbnail =
    remember(savedLogoInfo?.filePath, savedLogoInfo?.updatedAtMillis) {
      savedLogoInfo?.let { BitmapFactory.decodeFile(it.filePath)?.asImageBitmap() }
    }

  Scaffold(
    containerColor = MaterialTheme.colorScheme.background,
    contentWindowInsets = WindowInsets.safeDrawing,
  ) { innerPadding ->
    Box(
      modifier =
        Modifier.fillMaxSize()
          .padding(innerPadding)
          .verticalScroll(rememberScrollState()),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .widthIn(max = 640.dp)
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        // Brand Header: EXAM JITU / QR GENERATOR • SMK 17 AGUSTUS 1945 SEMARANG
        Surface(
          shape = RoundedCornerShape(22.dp),
          color = PureWhite,
          border = BorderStroke(1.dp, SoftGrayBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              Surface(
                shape = RoundedCornerShape(16.dp),
                color = ExamRedDark,
                modifier = Modifier.size(60.dp),
              ) {
                Image(
                  painter = painterResource(id = R.drawable.img_app_icon_foreground),
                  contentDescription = "Logo Exam Jitu QR Generator",
                  contentScale = ContentScale.Crop,
                  modifier = Modifier.fillMaxSize(),
                )
              }

              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = stringResource(R.string.app_brand_main),
                  style = MaterialTheme.typography.titleLarge,
                  color = MaterialTheme.colorScheme.onSurface,
                  fontWeight = FontWeight.ExtraBold,
                  letterSpacing = 1.sp,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Text(
                  text = stringResource(R.string.app_brand_sub),
                  style = MaterialTheme.typography.labelLarge,
                  color = ExamRed,
                  fontWeight = FontWeight.Bold,
                  letterSpacing = 1.4.sp,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                  shape = RoundedCornerShape(8.dp),
                  color = AccentBlueContainer,
                ) {
                  Text(
                    text = stringResource(R.string.app_slogan),
                    style = MaterialTheme.typography.labelSmall,
                    color = OnAccentBlueContainer,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  )
                }
              }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = SoftGrayBorder)
            Spacer(modifier = Modifier.height(10.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(
                text = stringResource(R.string.app_institution),
                style = MaterialTheme.typography.labelMedium,
                color = ExamRedDeep,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
              )
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = ExamRedContainer,
              ) {
                Text(
                  text = "JI•1  TU•7",
                  style = MaterialTheme.typography.labelSmall,
                  color = ExamRedDeep,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                )
              }
            }
          }
        }

        // 1. Primary Featured Action: Buat QR Ujian
        Card(
          onClick = onNavigateToCreateQr,
          shape = RoundedCornerShape(22.dp),
          colors = CardDefaults.cardColors(containerColor = Color.Transparent),
          elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
          modifier = Modifier.fillMaxWidth().testTag("menu_create_qr"),
        ) {
          Box(
            modifier =
              Modifier.fillMaxWidth()
                .background(
                  brush = Brush.linearGradient(colors = listOf(ExamRed, ExamRedDeep))
                )
                .padding(20.dp)
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
              Surface(
                shape = RoundedCornerShape(16.dp),
                color = PureWhite.copy(alpha = 0.18f),
                modifier = Modifier.size(56.dp),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.Filled.QrCode2,
                    contentDescription = null,
                    tint = PureWhite,
                    modifier = Modifier.size(32.dp),
                  )
                }
              }

              Column(modifier = Modifier.weight(1f)) {
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = AccentBlue,
                ) {
                  Text(
                    text = "MENU UTAMA",
                    style = MaterialTheme.typography.labelSmall,
                    color = PureWhite,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                  )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = stringResource(R.string.menu_create_qr),
                  style = MaterialTheme.typography.titleLarge,
                  color = PureWhite,
                  fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                  text = "Input mapel, kelas, link & kode keluar",
                  style = MaterialTheme.typography.bodyMedium,
                  color = PureWhite.copy(alpha = 0.92f),
                )
              }

              Surface(
                shape = CircleShape,
                color = PureWhite.copy(alpha = 0.22f),
                modifier = Modifier.size(42.dp),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Buka Buat QR Ujian",
                    tint = PureWhite,
                  )
                }
              }
            }
          }
        }

        // 2. Quick Classroom Action: Scan QR & Lihat Kode Keluar
        Card(
          onClick = onNavigateToScanQr,
          shape = RoundedCornerShape(18.dp),
          colors = CardDefaults.cardColors(containerColor = PureWhite),
          border = BorderStroke(1.5.dp, ExamRed.copy(alpha = 0.35f)),
          elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
          modifier = Modifier.fillMaxWidth().testTag("menu_scan_qr"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = AccentBlueContainer.copy(alpha = 0.85f),
              modifier = Modifier.size(52.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Filled.QrCodeScanner,
                  contentDescription = null,
                  tint = AccentBlue,
                  modifier = Modifier.size(28.dp),
                )
              }
            }

            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = stringResource(R.string.menu_scan_qr),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
              )
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = "Pindai QR untuk melihat info & kode keluar",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }

            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowForward,
              contentDescription = null,
              tint = ExamRed,
              modifier = Modifier.size(20.dp),
            )
          }
        }

        // 3 & 4. Compact 2-Column Utility Row: Kelola Logo & Riwayat QR
        Row(
          modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          CompactUtilityCard(
            title = stringResource(R.string.menu_manage_logo),
            subtitle = "Logo di tengah QR",
            icon = Icons.Filled.AddPhotoAlternate,
            badgeText = if (savedLogoInfo != null) "Tersimpan" else "Belum ada",
            badgeHighlighted = savedLogoInfo != null,
            thumbnail = logoThumbnail,
            testTag = "menu_manage_logo",
            onClick = onNavigateToManageLogo,
            modifier = Modifier.weight(1f).fillMaxHeight(),
          )

          CompactUtilityCard(
            title = "Riwayat QR",
            subtitle = "Daftar QR dibuat",
            icon = Icons.Filled.History,
            badgeText = "$historyCount tercatat",
            badgeHighlighted = historyCount > 0,
            thumbnail = null,
            testTag = "menu_history",
            onClick = onNavigateToHistory,
            modifier = Modifier.weight(1f).fillMaxHeight(),
          )
        }

        // Privacy Footer
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = SoftGraySurface,
          border = BorderStroke(1.dp, SoftGrayBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Lock,
              contentDescription = null,
              tint = AccentBlue,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = "100% lokal di perangkat • Tanpa akun • Tanpa server",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun CompactUtilityCard(
  title: String,
  subtitle: String,
  icon: ImageVector,
  badgeText: String,
  badgeHighlighted: Boolean,
  thumbnail: ImageBitmap?,
  testTag: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    onClick = onClick,
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = PureWhite),
    border = BorderStroke(1.dp, SoftGrayBorder),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    modifier = modifier.testTag(testTag),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(16.dp),
      verticalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = ExamRedContainer.copy(alpha = 0.75f),
          modifier = Modifier.size(44.dp),
        ) {
          Box(contentAlignment = Alignment.Center) {
            if (thumbnail != null) {
              Image(
                bitmap = thumbnail,
                contentDescription = "Logo tersimpan",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().padding(4.dp).clip(RoundedCornerShape(6.dp)),
              )
            } else {
              Icon(
                imageVector = icon,
                contentDescription = null,
                tint = ExamRed,
                modifier = Modifier.size(24.dp),
              )
            }
          }
        }

        Surface(
          shape = RoundedCornerShape(8.dp),
          color = if (badgeHighlighted) AccentBlueContainer else SoftGraySurface,
        ) {
          Text(
            text = badgeText,
            style = MaterialTheme.typography.labelSmall,
            color =
              if (badgeHighlighted) OnAccentBlueContainer
              else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Column {
        Text(
          text = title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }
  }
}
