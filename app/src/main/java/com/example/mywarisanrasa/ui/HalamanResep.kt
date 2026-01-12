package com.example.mywarisanrasa.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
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
import coil.compose.AsyncImage
import com.example.mywarisanrasa.R
import com.example.mywarisanrasa.remote.RecipeResponse

// --- TEMA WARNA ROYAL LUXURY ---
private val DetailDeepBlack = Color(0xFF070707)
private val DetailCardGray = Color(0xFF121212)
private val DetailBaliGold = Color(0xFFD4AF37)
private val DetailRoyalRed = Color(0xFF8B0000)

// FUNGSI HELPER: Untuk mengalikan angka di dalam teks bahan secara otomatis
fun scaleIngredients(text: String, multiplier: Float): String {
    val regex = "(\\d+([.,]\\d+)?)".toRegex()
    return regex.replace(text) { result ->
        val value = result.value.replace(",", ".").toFloatOrNull()
        if (value != null) {
            val scaledValue = value * multiplier
            if (scaledValue % 1 == 0f) scaledValue.toInt().toString()
            else String.format("%.1f", scaledValue).replace(".", ",")
        } else result.value
    }
}

@Composable
fun RecipeDetailScreen(
    recipe: RecipeResponse,
    onBack: () -> Unit,
    onEdit: (RecipeResponse) -> Unit,
    onDelete: (Int, (Boolean, String) -> Unit) -> Unit
) {
    val scrollState = rememberScrollState()
    val context = LocalContext.current

    var showDeleteDialog by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    // --- LOGIKA KONVERSI PORSI ---
    val initialServings = remember(recipe.porsi) {
        recipe.porsi?.filter { it.isDigit() }?.toIntOrNull() ?: 1
    }
    var currentServings by remember { mutableIntStateOf(initialServings) }
    val multiplier = currentServings.toFloat() / initialServings

    Box(modifier = Modifier.fillMaxSize().background(DetailDeepBlack)) {

        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().alpha(0.05f),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(scrollState)
        ) {
            // 2. HERO SECTION
            Box(modifier = Modifier.fillMaxWidth().height(450.dp)) {
                AsyncImage(
                    model = recipe.url_gambar,
                    contentDescription = recipe.nama_resep,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier.fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, DetailDeepBlack.copy(alpha = 0.2f), DetailDeepBlack),
                                startY = 300f
                            )
                        )
                )

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 50.dp, start = 20.dp, end = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ActionIconButton(Icons.Default.ArrowBack, Color.White) { onBack() }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        ActionIconButton(Icons.Default.Edit, DetailBaliGold) { onEdit(recipe) }
                        ActionIconButton(Icons.Default.Delete, Color(0xFFFF5252)) { showDeleteDialog = true }
                    }
                }
            }

            // 3. CONTENT AREA
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).offset(y = (-40).dp)
            ) {
                if (errorMessage.isNotEmpty()) {
                    Surface(
                        color = Color.Red.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Color.Red.copy(0.2f)),
                        modifier = Modifier.padding(bottom = 16.dp).fillMaxWidth()
                    ) {
                        Text(text = errorMessage, color = Color.Red, modifier = Modifier.padding(12.dp), fontSize = 12.sp, textAlign = TextAlign.Center)
                    }
                }

                Text(
                    text = recipe.nama_resep,
                    style = MaterialTheme.typography.displaySmall.copy(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold),
                    color = Color.White,
                    letterSpacing = 1.sp
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.width(30.dp).height(1.dp).background(DetailBaliGold))
                    Spacer(Modifier.width(8.dp))
                    Text(text = recipe.asal_daerah.uppercase(), color = DetailBaliGold, fontWeight = FontWeight.Light, letterSpacing = 4.sp, fontSize = 12.sp)
                }

                Spacer(modifier = Modifier.height(24.dp))
                CookingModeToggle()
                Spacer(modifier = Modifier.height(24.dp))

                // 4. METRIC CARDS (Dengan Fitur Adjuster pada Kapasitas)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    DetailMetricCard(Icons.Default.Timer, "DURASI", recipe.waktu_masak ?: "-", Modifier.weight(1f))

                    // Kartu Kapasitas Interaktif
                    DetailMetricCard(
                        icon = Icons.Default.Restaurant,
                        label = "KAPASITAS",
                        value = "$currentServings Porsi",
                        modifier = Modifier.weight(1f),
                        onIncrease = { currentServings++ },
                        onDecrease = { if (currentServings > 1) currentServings-- }
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                InfoSectionCard(title = "Cerita & Filosofi") {
                    Text(text = recipe.cerita, color = Color.White.copy(alpha = 0.7f), style = MaterialTheme.typography.bodyLarge, lineHeight = 28.sp, fontFamily = FontFamily.Serif)
                }

                Spacer(modifier = Modifier.height(24.dp))

                InfoSectionCard(title = "Timer Memasak") {
                    Column {
                        val timeInt = recipe.waktu_masak?.filter { it.isDigit() }?.toIntOrNull() ?: 0
                        if (timeInt > 0) {
                            key(timeInt) {
                                RecipeTimer(minutes = timeInt)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 6. BAHAN-BAHAN (Angka otomatis dikalikan multiplier)
                InfoSectionCard(title = "Bahan Dasar") {
                    Text(
                        text = scaleIngredients(recipe.bahan, multiplier),
                        color = DetailBaliGold.copy(0.9f),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        lineHeight = 30.sp,
                        letterSpacing = 0.5.sp
                    )
                }

                Spacer(modifier = Modifier.height(40.dp))

                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(recipe.url_video))
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth().height(68.dp).border(1.dp, DetailBaliGold.copy(0.3f), RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = DetailBaliGold),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 20.dp)
                ) {
                    Icon(Icons.Default.PlayCircleFilled, null, tint = DetailDeepBlack, modifier = Modifier.size(32.dp))
                    Spacer(Modifier.width(16.dp))
                    Text("AKSES VIDEO TUTORIAL", fontWeight = FontWeight.ExtraBold, color = DetailDeepBlack, letterSpacing = 2.sp, fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.7f)), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = DetailBaliGold, strokeWidth = 2.dp)
            }
        }

        if (showDeleteDialog) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },
                containerColor = DetailCardGray,
                shape = RoundedCornerShape(24.dp),
                title = { Text("Konfirmasi Penghapusan", color = Color.White, fontFamily = FontFamily.Serif) },
                text = { Text("Tindakan ini akan menghapus resep warisan '${recipe.nama_resep}' secara permanen.", color = Color.White.copy(alpha = 0.6f)) },
                confirmButton = {
                    Button(
                        onClick = {
                            showDeleteDialog = false
                            isLoading = true
                            onDelete(recipe.id_resep) { success, message ->
                                isLoading = false
                                if (success) { onBack() } else { errorMessage = message }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = DetailRoyalRed),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("HAPUS", color = Color.White, fontWeight = FontWeight.Bold) }
                },
                dismissButton = { TextButton(onClick = { showDeleteDialog = false }) { Text("BATAL", color = Color.White.copy(0.7f)) } }
            )
        }
    }
}

@Composable
fun ActionIconButton(icon: androidx.compose.ui.graphics.vector.ImageVector, tint: Color, onClick: () -> Unit) {
    Surface(
        onClick = onClick, shape = CircleShape, color = DetailDeepBlack.copy(alpha = 0.5f),
        border = BorderStroke(0.5.dp, Color.White.copy(0.2f)), modifier = Modifier.size(52.dp)
    ) {
        Box(contentAlignment = Alignment.Center) { Icon(icon, null, tint = tint, modifier = Modifier.size(24.dp)) }
    }
}

@Composable
fun DetailMetricCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    modifier: Modifier,
    onIncrease: (() -> Unit)? = null,
    onDecrease: (() -> Unit)? = null
) {
    Surface(
        modifier = modifier,
        color = DetailCardGray,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(0.5.dp, DetailBaliGold.copy(alpha = 0.2f))
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.Start) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(icon, null, tint = DetailBaliGold, modifier = Modifier.size(20.dp))

                if (onIncrease != null && onDecrease != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp) // Jarak antar tombol diperlebar
                    ) {
                        // Tombol Minus (Area Klik Besar)
                        Surface(
                            onClick = onDecrease,
                            color = DetailBaliGold.copy(alpha = 0.15f),
                            shape = CircleShape,
                            modifier = Modifier.size(38.dp) // Ukuran area klik nyaman
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Remove, null, tint = DetailBaliGold, modifier = Modifier.size(22.dp))
                            }
                        }

                        // Tombol Plus (Area Klik Besar)
                        Surface(
                            onClick = onIncrease,
                            color = DetailBaliGold.copy(alpha = 0.15f),
                            shape = CircleShape,
                            modifier = Modifier.size(38.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Add, null, tint = DetailBaliGold, modifier = Modifier.size(22.dp))
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(label, color = Color.Gray, fontSize = 10.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
            Text(value, color = Color.White, fontWeight = FontWeight.Black, fontSize = 18.sp)
        }
    }
}

@Composable
fun InfoSectionCard(title: String, content: @Composable () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(DetailBaliGold))
            Spacer(Modifier.width(12.dp))
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Surface(modifier = Modifier.fillMaxWidth(), color = DetailCardGray.copy(alpha = 0.6f), shape = RoundedCornerShape(20.dp), border = BorderStroke(0.5.dp, Color.White.copy(alpha = 0.1f))) {
            Box(modifier = Modifier.padding(24.dp)) { content() }
        }
    }
}