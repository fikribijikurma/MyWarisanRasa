package com.example.mywarisanrasa.ui

import android.content.pm.PackageManager
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.mywarisanrasa.R

// --- TEMA WARNA ROYAL LUXURY ---
private val AboutDeepBlack = Color(0xFF070707)
private val AboutBaliGold = Color(0xFFD4AF37)
private val AboutBaliRed = Color(0xFF8B0000)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavHostController) {
    val context = LocalContext.current
    val versionName = try {
        val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)
        packageInfo.versionName ?: "1.0.0"
    } catch (e: PackageManager.NameNotFoundException) {
        "1.0.0"
    }

    Scaffold(
        containerColor = AboutDeepBlack,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "FILOSOFI KAMI",
                            style = androidx.compose.ui.text.TextStyle(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                letterSpacing = 4.sp,
                                color = Color.White
                            )
                        )
                        Box(modifier = Modifier.padding(top = 4.dp).height(1.dp).width(30.dp).background(AboutBaliGold))
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .padding(start = 12.dp)
                            .background(Color.White.copy(alpha = 0.05f), CircleShape)
                    ) {
                        Icon(Icons.Default.ArrowBack, "Kembali", tint = AboutBaliGold, modifier = Modifier.size(20.dp))
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {

            // 1. BACKGROUND TEXTURE (Royal Pattern)
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier.fillMaxSize().alpha(0.05f),
                contentScale = ContentScale.Crop
            )

            // 2. RADIAL LIGHTING (Vignette)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(AboutBaliRed.copy(alpha = 0.1f), AboutDeepBlack),
                            radius = 1500f
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Logo Ikonik dengan Royal Border
                Surface(
                    modifier = Modifier.size(130.dp),
                    shape = CircleShape,
                    color = Color.Transparent,
                    border = androidx.compose.foundation.BorderStroke(
                        width = 1.dp,
                        brush = Brush.linearGradient(listOf(AboutBaliGold, AboutBaliRed))
                    )
                ) {
                    Box(
                        modifier = Modifier.padding(8.dp).clip(CircleShape).background(AboutBaliGold.copy(0.05f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.RestaurantMenu,
                            contentDescription = null,
                            modifier = Modifier.size(50.dp),
                            tint = AboutBaliGold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))

                // Nama Aplikasi (Luxury Typography)
                Text(
                    text = "My Warisan Rasa",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    letterSpacing = 1.sp
                )

                Text(
                    text = "VERSI $versionName",
                    color = AboutBaliGold,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 4.sp,
                    modifier = Modifier.alpha(0.8f)
                )

                Spacer(modifier = Modifier.height(40.dp))

                // Deskripsi (Luxury Glassmorphism Card)
                Surface(
                    color = Color.White.copy(alpha = 0.03f),
                    shape = RoundedCornerShape(28.dp),
                    border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.White.copy(alpha = 0.08f))
                ) {
                    Text(
                        text = "Sebuah dedikasi tulus untuk menjaga dan melestarikan kekayaan resep masakan Nusantara, memastikan pusaka cita rasa tetap hidup di setiap dapur keluarga Indonesia melintasi generasi.",
                        color = Color.White.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center,
                        lineHeight = 28.sp,
                        fontSize = 15.sp,
                        fontFamily = FontFamily.Serif,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        modifier = Modifier.padding(32.dp)
                    )
                }

                Spacer(modifier = Modifier.height(80.dp))

                // Footer
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(modifier = Modifier.width(50.dp).height(1.dp).background(AboutBaliGold.copy(0.4f)))
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = "© 2026 MY WARISAN RASA",
                        color = Color.Gray,
                        fontSize = 10.sp,
                        letterSpacing = 3.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}