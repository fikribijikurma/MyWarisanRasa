package com.example.mywarisanrasa.ui

import android.app.Activity
import android.view.WindowManager
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Menggunakan warna yang senada dengan tema Luxury kamu
private val DetailCardGray = Color(0xFF121212)
private val DetailBaliGold = Color(0xFFD4AF37)

@Composable
fun CookingModeToggle() {
    // State untuk kontrol switch
    var isCookingModeEnabled by remember { mutableStateOf(false) }

    // Jalankan efek sistem jika aktif
    if (isCookingModeEnabled) {
        CookingModeEffect()
    }

    // --- ANIMASI PREMIUM ---
    val containerColor by animateColorAsState(
        targetValue = if (isCookingModeEnabled) DetailBaliGold.copy(alpha = 0.08f) else DetailCardGray,
        animationSpec = tween(durationMillis = 500), label = "colorAnim"
    )

    val iconColor by animateColorAsState(
        targetValue = if (isCookingModeEnabled) DetailBaliGold else Color.Gray,
        animationSpec = tween(durationMillis = 500), label = "iconAnim"
    )

    val borderStrokeWidth by animateDpAsState(
        targetValue = if (isCookingModeEnabled) 1.dp else 0.5.dp,
        animationSpec = tween(durationMillis = 500), label = "borderAnim"
    )

    // --- UI DESIGN ---
    Surface(
        color = containerColor,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            borderStrokeWidth,
            if (isCookingModeEnabled) DetailBaliGold else Color.White.copy(alpha = 0.1f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                // Ikon berubah sesuai status
                Icon(
                    imageVector = if (isCookingModeEnabled) Icons.Default.WbSunny else Icons.Default.LightMode,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(26.dp)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = "Cooking Mode",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif,
                            fontSize = 16.sp
                        )
                    )
                    Text(
                        text = if (isCookingModeEnabled) "Layar akan tetap terjaga" else "Layar mengikuti sistem",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color.White.copy(alpha = 0.5f),
                            fontSize = 12.sp
                        )
                    )
                }
            }

            // Switch dengan warna emas kustom
            Switch(
                checked = isCookingModeEnabled,
                onCheckedChange = { isCookingModeEnabled = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = DetailBaliGold,
                    checkedTrackColor = DetailBaliGold.copy(alpha = 0.3f),
                    uncheckedThumbColor = Color.Gray,
                    uncheckedTrackColor = Color.Black
                )
            )
        }
    }
}

/**
 * Otak di balik Cooking Mode.
 * Menggunakan Window Flag agar Android tidak mematikan layar.
 */
@Composable
fun CookingModeEffect() {
    val context = LocalContext.current

    // DisposableEffect memastikan flag dilepas saat user keluar dari halaman
    DisposableEffect(Unit) {
        val activity = context as? Activity

        // Perintah: "Wahai sistem, biarkan layar ini menyala!"
        activity?.window?.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        onDispose {
            // Perintah: "Kembali ke pengaturan normal."
            activity?.window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }
}