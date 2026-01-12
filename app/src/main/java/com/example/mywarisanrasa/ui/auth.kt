package com.example.mywarisanrasa.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mywarisanrasa.R
import com.example.mywarisanrasa.viewmodel.AuthViewModel

// --- PALET WARNA ROYAL LUXURY ---
private val RoyalBlack = Color(0xFF070707)
private val RoyalGold = Color(0xFFD4AF37)
private val RoyalRed = Color(0xFF630D0D)
private val GlassSurface = Color(0xFF1E1E1E).copy(alpha = 0.7f)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize().background(RoyalBlack)) {

        // --- BACKGROUND: Texture Motif Batik yang Sangat Halus ---
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().alpha(0.08f),
            contentScale = ContentScale.Crop
        )

        // --- GRADIENT: Pencahayaan Radial (Vignette) ---
        Box(
            modifier = Modifier.fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color.Transparent, RoyalBlack),
                        radius = 1200f
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // --- HEADER: Royal Branding ---
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.RestaurantMenu,
                    contentDescription = null,
                    tint = RoyalGold,
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "MY WARISAN RASA",
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 6.sp,
                        color = Color.White,
                        fontFamily = FontFamily.Serif
                    )
                )
                Text(
                    text = "EST. 2026",
                    color = RoyalGold.copy(alpha = 0.5f),
                    fontSize = 10.sp,
                    letterSpacing = 4.sp
                )
            }

            Spacer(modifier = Modifier.height(50.dp))

            // --- FORM: Luxury Glassmorphism Card ---
            Surface(
                color = GlassSurface,
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(0.5.dp, Brush.linearGradient(listOf(RoyalGold.copy(0.3f), Color.Transparent))),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        "Selamat Datang",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Light,
                        fontFamily = FontFamily.Serif
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    LuxuryTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = "E-Mail Address",
                        icon = Icons.Default.Email
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    LuxuryTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = "Password",
                        icon = Icons.Default.Lock,
                        isPassword = true,
                        passwordVisible = passwordVisible,
                        onPasswordToggle = { passwordVisible = !passwordVisible }
                    )
                }
            }

            if (message.isNotEmpty()) {
                Text(message, color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(top = 16.dp))
            }

            Spacer(modifier = Modifier.height(48.dp))

            // --- BUTTON: Royal Action ---
            Button(
                onClick = {
                    viewModel.login(email, password) { success, msg ->
                        if (success) onLoginSuccess() else message = msg
                    }
                },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = RoyalRed),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 10.dp)
            ) {
                Text("MULAI MENJELAJAH", fontWeight = FontWeight.Bold, letterSpacing = 2.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.height(32.dp))

            TextButton(onClick = onNavigateToRegister) {
                Text("Belum punya akun? ", color = Color.White.copy(0.5f))
                Text("BUAT AKUN", color = RoyalGold, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    viewModel: AuthViewModel,
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmVisible by remember { mutableStateOf(false) }
    var errorMsg by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize().background(RoyalBlack)) {

        // --- BACKGROUND: Texture Motif Batik ---
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().alpha(0.08f),
            contentScale = ContentScale.Crop
        )

        // --- GRADIENT: Pencahayaan Radial ---
        Box(
            modifier = Modifier.fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color.Transparent, RoyalBlack),
                        radius = 1200f
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // --- HEADER: Royal Branding ---
            Text(
                text = "DAFTAR ANGGOTA",
                style = TextStyle(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 4.sp,
                    color = Color.White,
                    fontFamily = FontFamily.Serif
                )
            )
            Box(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .height(1.dp)
                    .width(40.dp)
                    .background(RoyalGold)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // --- FORM: Luxury Glassmorphism Card ---
            Surface(
                color = GlassSurface,
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(0.5.dp, RoyalGold.copy(0.2f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    LuxuryTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = "Nama Lengkap",
                        icon = Icons.Default.Person
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LuxuryTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = "E-Mail Address",
                        icon = Icons.Default.Email
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LuxuryTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = "Password",
                        icon = Icons.Default.Lock,
                        isPassword = true,
                        passwordVisible = passwordVisible,
                        onPasswordToggle = { passwordVisible = !passwordVisible }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LuxuryTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        label = "Confirm Password",
                        icon = Icons.Default.Lock,
                        isPassword = true,
                        passwordVisible = confirmVisible,
                        onPasswordToggle = { confirmVisible = !confirmVisible }
                    )
                }
            }

            if (errorMsg.isNotEmpty()) {
                Text(
                    errorMsg,
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 16.dp),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // --- BUTTON: Royal Action ---
            Button(
                onClick = {
                    if (password != confirmPassword) {
                        errorMsg = "Konfirmasi kata sandi tidak cocok"
                    } else {
                        viewModel.register(username, email, password) { success, msg ->
                            if (success) onRegisterSuccess() else errorMsg = msg
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = RoyalRed),
                elevation = ButtonDefaults.buttonElevation(8.dp)
            ) {
                Text("MULAI PERJALANAN", fontWeight = FontWeight.Bold, letterSpacing = 2.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.height(24.dp))

            TextButton(onClick = onNavigateToLogin) {
                Text("Sudah punya akun? ", color = Color.White.copy(0.5f))
                Text("MASUK", color = RoyalGold, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun LuxuryTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onPasswordToggle: () -> Unit = {}
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = Color.Gray.copy(alpha = 0.8f), fontSize = 12.sp) },
        leadingIcon = { Icon(icon, null, tint = RoyalGold, modifier = Modifier.size(20.dp)) },
        trailingIcon = {
            if (isPassword) {
                IconButton(onClick = onPasswordToggle) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = null,
                        tint = RoyalGold.copy(alpha = 0.7f)
                    )
                }
            }
        },
        visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        // --- BAGIAN KRUSIAL: MENGATUR WARNA TEKS ---
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.White,            // Warna saat mengetik (fokus)
            unfocusedTextColor = Color.White,          // Warna setelah mengetik (tidak fokus)
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = RoyalGold,         // Garis bawah emas saat fokus
            unfocusedIndicatorColor = Color.Gray.copy(alpha = 0.5f),
            cursorColor = RoyalGold,                   // Warna kursor emas
            focusedLabelColor = RoyalGold              // Warna label saat naik ke atas
        )
    )
}