package com.example.mywarisanrasa.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.mywarisanrasa.viewmodel.AuthViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// --- PALET WARNA ROYAL LUXURY ---
private val ProfileDeepBlack = Color(0xFF070707)
private val ProfileSurface = Color(0xFF121212)
private val ProfileBaliGold = Color(0xFFD4AF37)
private val ProfileBaliRed = Color(0xFF8B0000)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: AuthViewModel,
    navController: NavHostController,
    onLogout: () -> Unit,
) {
    val user by viewModel.userSession
    val scope = rememberCoroutineScope()
    var showLogoutDialog by remember { mutableStateOf(false) }
    var isLoggingOut by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }

    val infiniteTransition = rememberInfiniteTransition(label = "shimmer")
    val shimmerAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes { durationMillis = 1500 },
            repeatMode = RepeatMode.Reverse
        ), label = "alpha"
    )

    // --- LOGIKA STATUS RESEP ---
    val userStatus = remember(user) {
        val name = user?.username?.trim()?.lowercase() ?: ""
        when {
            name == "admin" -> "MAESTRO KULINER"
            name.length > 8 -> "AHLI WARISAN"
            else -> "PENJELAJAH RASA"
        }
    }

    val statusColor = when(userStatus) {
        "AHLI WARISAN" -> ProfileBaliGold
        "MAESTRO KULINER" -> Color(0xFFE5E4E2)
        else -> Color(0xFFCD7F32)
    }

    Scaffold(
        containerColor = ProfileDeepBlack,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "IDENTITAS PUSAKA",
                            style = androidx.compose.ui.text.TextStyle(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                letterSpacing = 3.sp,
                                color = Color.White
                            )
                        )
                        Box(modifier = Modifier.padding(top = 4.dp).height(1.dp).width(30.dp).background(ProfileBaliGold))
                    }
                },
                actions = {
                    // 1. Definisikan Animasi Berdenyut
                    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
                    val scale by infiniteTransition.animateFloat(
                        initialValue = 1f,
                        targetValue = 1.15f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(1200, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "scale"
                    )
                    val opacity by infiniteTransition.animateFloat(
                        initialValue = 0.7f,
                        targetValue = 1f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(1200, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "opacity"
                    )

                    // 2. Implementasi pada UI
                    Surface(
                        onClick = { navController.navigate("tentang_aplikasi") },
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .size(40.dp),
                        shape = CircleShape,
                        color = ProfileSurface,
                        border = BorderStroke(1.dp, ProfileBaliGold.copy(alpha = 0.4f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = "Tentang Aplikasi",
                                tint = ProfileBaliGold,
                                modifier = Modifier
                                    .size(20.dp)
                                    .alpha(opacity) // Animasi opasitas
                                    .graphicsLayer(scaleX = scale, scaleY = scale) // Animasi skala/denyut
                            )
                        }
                    }

                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        bottomBar = { BottomNavigationBar(navController = navController) }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {

            // 1. RADIAL BACKGROUND (Luxury Lighting)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(ProfileBaliRed.copy(0.1f), ProfileDeepBlack),
                            radius = 1500f
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(40.dp))

                // --- LUXURY AVATAR ---
                Box(contentAlignment = Alignment.BottomEnd) {
                    Surface(
                        modifier = Modifier.size(120.dp),
                        shape = CircleShape,
                        color = ProfileSurface,
                        border = BorderStroke(2.dp, Brush.linearGradient(listOf(ProfileBaliGold, ProfileBaliRed))),
                        shadowElevation = 20.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Default.Person,
                                null,
                                modifier = Modifier.size(60.dp).alpha(0.9f),
                                tint = Color.White
                            )
                        }
                    }
                    // Status Online Dot
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF4CAF50))
                            .border(4.dp, ProfileDeepBlack, CircleShape)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = (user?.username ?: "Tamu").uppercase(),
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    letterSpacing = 2.sp
                )

                // Animated Badge status
                Surface(
                    color = statusColor.copy(alpha = 0.15f * shimmerAlpha),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(0.5.dp, statusColor.copy(0.4f))
                ) {
                    Text(
                        text = userStatus,
                        color = statusColor,
                        fontSize = 10.sp,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp)) // Jarak sedang ke Info Section

                // --- INFO SECTION ---
                SectionTitle("DETAIL AKUN")
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = ProfileSurface.copy(alpha = 0.6f),
                    border = BorderStroke(0.5.dp, Color.White.copy(0.05f))
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        ProfileInfoItem(Icons.Default.Email, "E-Mail Address", user?.email ?: "-")
                        HorizontalDivider(modifier = Modifier.padding(vertical = 20.dp), color = Color.White.copy(0.05f))
                        // Menambahkan Detail Status sebagai pengganti Aktivitas Memasak
                        ProfileInfoItem(Icons.Default.Stars, "Status Akun", userStatus)
                    }
                }

                // --- INFO SECTION: DOKUMENTASI PRIBADI ---
                Spacer(modifier = Modifier.height(24.dp))
                SectionTitle("DOKUMENTASI PRIBADI")

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp)) // Memastikan ripple tidak keluar kotak
                        .clickable(
                            interactionSource = interactionSource,
                            indication = ripple(color = ProfileBaliGold), // Indication ditaruh di sini
                            onClick = { navController.navigate("secret_note") }
                        ),
                    shape = RoundedCornerShape(24.dp),
                    color = ProfileSurface.copy(alpha = 0.6f),
                    border = BorderStroke(1.dp, ProfileBaliGold.copy(0.2f))
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(44.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = ProfileBaliGold.copy(alpha = 0.1f)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.MenuBook,
                                    contentDescription = null,
                                    tint = ProfileBaliGold,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text("Buku Rahasia Dapur", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text("Catat modifikasi & tips memasak Anda", color = Color.Gray, fontSize = 11.sp)
                        }

                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = null,
                            tint = ProfileBaliGold.copy(alpha = 0.5f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))

                // --- LOGOUT BUTTON ---
                TextButton(
                    onClick = { showLogoutDialog = true },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFFF5252))
                ) {
                    Icon(Icons.Default.Logout, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(12.dp))
                    Text("AKHIRI SESI JELAJAH", fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }

    // --- LUXURY LOGOUT DIALOG ---
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { if (!isLoggingOut) showLogoutDialog = false },
            containerColor = ProfileSurface,
            shape = RoundedCornerShape(24.dp),
            title = {
                Text("Konfirmasi Keluar", color = Color.White, fontFamily = FontFamily.Serif)
            },
            text = {
                if (isLoggingOut) {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = ProfileBaliGold)
                    }
                } else {
                    Text("Apakah Anda ingin meninggalkan galeri warisan rasa?", color = Color.White.copy(0.6f))
                }
            },
            confirmButton = {
                if (!isLoggingOut) {
                    Button(
                        onClick = {
                            scope.launch {
                                isLoggingOut = true
                                viewModel.logout()
                                delay(1000)
                                onLogout()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = ProfileBaliRed),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("KELUAR", fontWeight = FontWeight.Bold)
                    }
                }
            },
            dismissButton = {
                if (!isLoggingOut) {
                    TextButton(onClick = { showLogoutDialog = false }) {
                        Text("BATAL", color = Color.Gray)
                    }
                }
            }
        )
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.fillMaxWidth().padding(start = 4.dp, bottom = 12.dp),
        style = androidx.compose.ui.text.TextStyle(
            color = ProfileBaliGold.copy(alpha = 0.5f),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
    )
}

@Composable
fun ProfileInfoItem(icon: ImageVector, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Surface(
            modifier = Modifier.size(44.dp),
            shape = RoundedCornerShape(12.dp),
            color = Color.White.copy(0.03f)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = ProfileBaliGold, modifier = Modifier.size(20.dp))
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(label, fontSize = 10.sp, color = Color.Gray, letterSpacing = 1.sp)
            Text(value, fontSize = 15.sp, color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}