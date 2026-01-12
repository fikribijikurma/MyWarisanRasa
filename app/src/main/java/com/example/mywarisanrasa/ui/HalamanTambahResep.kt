package com.example.mywarisanrasa.ui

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mywarisanrasa.R
import com.example.mywarisanrasa.viewmodel.ResepViewModel
import com.example.mywarisanrasa.remote.RecipeResponse

// --- TEMA WARNA ROYAL LUXURY ---
private val AddBgColor = Color(0xFF070707)
private val AddCardColor = Color(0xFF121212)
private val AddGold = Color(0xFFD4AF37)
private val AddRed = Color(0xFF8B0000)
private val AddTextGray = Color(0xFF6B7280)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreen(
    viewModel: ResepViewModel,
    onNavigateBack: () -> Unit,
    existingRecipe: RecipeResponse? = null
) {
    val context = LocalContext.current
    var namaResep by remember { mutableStateOf(existingRecipe?.nama_resep ?: "") }
    var asalDaerah by remember { mutableStateOf(existingRecipe?.asal_daerah ?: "") }
    var waktuMasak by remember { mutableStateOf(existingRecipe?.waktu_masak ?: "") }
    var porsi by remember { mutableStateOf(existingRecipe?.porsi ?: "") }
    var cerita by remember { mutableStateOf(existingRecipe?.cerita ?: "") }
    var bahan by remember { mutableStateOf(existingRecipe?.bahan ?: "") }
    var urlGambar by remember { mutableStateOf(existingRecipe?.url_gambar ?: "") }
    var urlVideo by remember { mutableStateOf(existingRecipe?.url_video ?: "") }

    var showDeleteDialog by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    LaunchedEffect(existingRecipe) {
        existingRecipe?.let {
            namaResep = it.nama_resep ?: ""
            asalDaerah = it.asal_daerah ?: ""
            waktuMasak = it.waktu_masak ?: ""
            porsi = it.porsi ?: ""
            cerita = it.cerita ?: ""
            bahan = it.bahan ?: ""
            urlGambar = it.url_gambar ?: ""
            urlVideo = it.url_video ?: ""
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(AddBgColor)) {

        // 1. BACKGROUND TEXTURE (Royal Pattern)
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().alpha(0.05f),
            contentScale = ContentScale.Crop
        )

        // 2. VIGNETTE EFFECT
        Box(
            modifier = Modifier.fillMaxSize()
                .background(Brush.radialGradient(listOf(Color.Transparent, AddBgColor), radius = 1500f))
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                if (existingRecipe == null) "CATAT WARISAN" else "PERBARUI RESEP",
                                style = androidx.compose.ui.text.TextStyle(
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    letterSpacing = 4.sp,
                                    color = Color.White
                                )
                            )
                            Box(modifier = Modifier.padding(top = 4.dp).height(1.dp).width(30.dp).background(AddGold))
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = onNavigateBack,
                            modifier = Modifier.padding(start = 8.dp).clip(CircleShape).background(Color.White.copy(0.05f))
                        ) {
                            Icon(Icons.Default.ArrowBack, "Kembali", tint = AddGold, modifier = Modifier.size(20.dp))
                        }
                    },
                    actions = {
                        if (existingRecipe != null) {
                            IconButton(onClick = { showDeleteDialog = true }) {
                                Icon(Icons.Default.DeleteSweep, "Hapus", tint = AddRed.copy(0.8f))
                            }
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                // Section: Identitas Masakan
                SectionHeader(title = "IDENTITAS PUSAKA", icon = Icons.Default.MenuBook)

                Surface(
                    color = AddCardColor.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(0.5.dp, Color.White.copy(0.05f))
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        CustomStyledTextField(value = namaResep, onValueChange = { namaResep = it }, label = "Nama Masakan", placeholder = "Nama yang abadi...")
                        CustomStyledTextField(value = asalDaerah, onValueChange = { asalDaerah = it }, label = "Daerah Asal", placeholder = "Asal usul resep...")

                        Row(modifier = Modifier.fillMaxWidth()) {
                            Box(modifier = Modifier.weight(1f)) {
                                CustomStyledTextField(value = waktuMasak, onValueChange = { waktuMasak = it }, label = "Durasi", placeholder = "Contoh: 45 Menit")
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Box(modifier = Modifier.weight(1f)) {
                                CustomStyledTextField(value = porsi, onValueChange = { porsi = it }, label = "Porsi", placeholder = "Contoh: 2 Orang")
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))
                SectionHeader(title = "NARASI & MEDIA", icon = Icons.Default.AutoAwesome)

                Surface(
                    color = AddCardColor.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(0.5.dp, Color.White.copy(0.05f))
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        CustomStyledTextField(value = cerita, onValueChange = { cerita = it }, label = "Filosofi & Sejarah", isLongText = true, placeholder = "Bagikan jiwa dari masakan ini...")
                        CustomStyledTextField(value = bahan, onValueChange = { bahan = it }, label = "Bahan & Instruksi", isLongText = true, placeholder = "Tuliskan langkah demi langkah...")
                        CustomStyledTextField(value = urlGambar, onValueChange = { urlGambar = it }, label = "Tautan Gambar", placeholder = "https://link-gambar.jpg")
                        CustomStyledTextField(value = urlVideo, onValueChange = { urlVideo = it }, label = "Tautan Video", placeholder = "https://youtube.com/watch?v=...")
                    }
                }

                if (errorMessage.isNotEmpty()) {
                    Text(
                        text = errorMessage,
                        color = Color(0xFFFF5252),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 16.dp, start = 8.dp),
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(40.dp))

                // Tombol Simpan (Luxury Gold Button)
                Button(
                    onClick = {
                        if (namaResep.isNotBlank() && bahan.isNotBlank()) {
                            isLoading = true
                            if (existingRecipe == null) {
                                viewModel.tambahResep(namaResep, asalDaerah, waktuMasak, porsi, bahan, cerita, urlGambar, urlVideo) { success, message ->
                                    isLoading = false
                                    if (success) {
                                        Toast.makeText(context, "Warisan telah diarsipkan", Toast.LENGTH_SHORT).show()
                                        onNavigateBack()
                                    } else { errorMessage = message }
                                }
                            } else {
                                viewModel.updateResep(existingRecipe.id_resep, namaResep, asalDaerah, waktuMasak, porsi, bahan, cerita, urlGambar, urlVideo) { success, message ->
                                    isLoading = false
                                    if (success) {
                                        Toast.makeText(context, "Arsip telah diperbarui", Toast.LENGTH_SHORT).show()
                                        onNavigateBack()
                                    } else { errorMessage = message }
                                }
                            }
                        } else {
                            errorMessage = "Identitas dan Bahan wajib diisi!"
                        }
                    },
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth().height(64.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AddGold),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 12.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(color = Color.Black, modifier = Modifier.size(24.dp), strokeWidth = 2.dp)
                    } else {
                        Text(
                            text = if (existingRecipe == null) "ABADIKAN WARISAN" else "PERBARUI ARSIP",
                            style = androidx.compose.ui.text.TextStyle(
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp,
                                color = Color.Black,
                                fontSize = 14.sp
                            )
                        )
                    }
                }
                Spacer(modifier = Modifier.height(100.dp))
            }
        }

        // --- ROYAL DELETE DIALOG ---
        if (showDeleteDialog) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },
                containerColor = AddCardColor,
                shape = RoundedCornerShape(24.dp),
                title = { Text("Hapus dari Arsip?", color = Color.White, fontFamily = FontFamily.Serif) },
                text = { Text("Tindakan ini akan menghapus jejak kuliner ini secara permanen.", color = AddTextGray) },
                confirmButton = {
                    Button(
                        onClick = {
                            existingRecipe?.id_resep?.let { id ->
                                viewModel.hapusResep(id) { success, msg ->
                                    if (success) { onNavigateBack() } else { errorMessage = msg }
                                    showDeleteDialog = false
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = AddRed),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("HAPUS", fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDeleteDialog = false }) {
                        Text("BATAL", color = Color.Gray)
                    }
                }
            )
        }
    }
}

@Composable
fun SectionHeader(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 16.dp)) {
        Icon(icon, null, tint = AddGold, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(12.dp))
        Text(
            text = title,
            color = AddGold,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
    }
}

@Composable
fun CustomStyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String = "",
    isLongText: Boolean = false
) {
    Column(modifier = Modifier.padding(bottom = 20.dp)) {
        Text(
            text = label.uppercase(),
            color = Color.White.copy(0.4f),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
        )
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = Color.Gray.copy(0.6f), fontSize = 14.sp) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            minLines = if (isLongText) 4 else 1,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White.copy(0.03f),
                unfocusedContainerColor = Color.White.copy(0.03f),
                focusedIndicatorColor = AddGold,
                unfocusedIndicatorColor = Color.White.copy(0.05f),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = AddGold
            )
        )
    }
}