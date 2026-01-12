package com.example.mywarisanrasa.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mywarisanrasa.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNextScreen: () -> Unit) {
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(key1 = true) {
        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1000)
        )
        delay(2000)
        onNextScreen()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F0F)),
        contentAlignment = Alignment.Center
    ) {
        // 1. BACKGROUND TEXTURE (Motif Batik/Pattern Dark)
        Image(
            painter = painterResource(id = R.drawable.splash), // Gunakan gambar motif batik Anda
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.15f), // Dibuat samar agar elegan
            contentScale = ContentScale.Crop
        )

        // 2. GRADIENT OVERLAY (Agar bagian pinggir lebih gelap)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color.Transparent, Color(0xFF0F0F0F).copy(alpha = 0.9f)),
                        radius = 1500f
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.alpha(alpha.value)
        ) {
            // 3. LINGKARAN PUTIH TENGAH (Seperti Gambar Kedua)
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(280.dp) // Ukuran lingkaran besar
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(4.dp, Color(0xFFD4AF37).copy(alpha = 0.5f), CircleShape) // Border emas tipis
            ) {
                // LOGO DI DALAM LINGKARAN
                Image(
                    painter = painterResource(id = R.drawable.splash), // Logo utama Anda
                    contentDescription = "Logo My Warisan Rasa",
                    modifier = Modifier.size(200.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // 4. TEKS BRANDING DI BAWAH LINGKARAN
            Text(
                text = "MY WARISAN RASA",
                color = Color(0xFFD4AF37),
                fontSize = 26.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 4.sp,
                fontFamily = androidx.compose.ui.text.font.FontFamily.Serif
            )

            Text(
                text = "Melestarikan Rasa Nusantara",
                color = Color.White.copy(alpha = 0.6f),
                fontSize = 14.sp,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                letterSpacing = 1.sp
            )
        }
    }
}