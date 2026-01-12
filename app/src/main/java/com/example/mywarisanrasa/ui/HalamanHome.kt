package com.example.mywarisanrasa.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.mywarisanrasa.R
import com.example.mywarisanrasa.viewmodel.ResepViewModel
import com.example.mywarisanrasa.remote.RecipeResponse
import kotlinx.coroutines.launch

// --- TEMA WARNA ROYAL LUXURY ---
private val HomeDeepBlack = Color(0xFF070707)
private val HomeCardBackground = Color(0xFF121212)
private val HomeBaliGold = Color(0xFFD4AF37)
private val HomeBaliRed = Color(0xFF8B0000)
private val HomeSoftGray = Color(0xFF6B7280)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: ResepViewModel,
    navController: NavHostController,
    onRecipeClick: (Int) -> Unit,
    onAddRecipeClick: () -> Unit,
) {
    var searchQuery by remember { mutableStateOf("") }

    // --- STATE AI EYANG RASA ---
    val aiService = remember { ChatAIService() }
    val scope = rememberCoroutineScope()
    var showAIDialog by remember { mutableStateOf(false) }
    var aiResponse by remember { mutableStateOf("") }
    var isAILoading by remember { mutableStateOf(false) }

    // --- LOGIKA FILTER KATEGORI ---
    val categories = listOf(
        "SEMUA", "SUMATERA", "JAWA", "BALI & NUSA",
        "KALIMANTAN", "SULAWESI", "MALUKU", "PAPUA"
    )
    var selectedCategory by remember { mutableStateOf("SEMUA") }

    val recipes by viewModel.recipes.collectAsState()
    val favorites by viewModel.allFavorites.collectAsState()

    val filteredRecipes = remember(selectedCategory, recipes) {
        if (selectedCategory == "SEMUA") {
            recipes
        } else {
            recipes.filter { recipe ->
                val daerah = recipe.asal_daerah.uppercase()
                when (selectedCategory) {
                    "SUMATERA" -> {
                        daerah.contains("ACEH") || daerah.contains("SUMATERA") ||
                                daerah.contains("MEDAN") || daerah.contains("PADANG") ||
                                daerah.contains("RIAU") || daerah.contains("JAMBI") ||
                                daerah.contains("PALEMBANG") || daerah.contains("BENGKULU") ||
                                daerah.contains("LAMPUNG") || daerah.contains("BABEL") ||
                                daerah.contains("BANGKA") || daerah.contains("BELITUNG") ||
                                daerah.contains("MINANG") || daerah.contains("KEPRI")
                    }
                    "JAWA" -> {
                        daerah.contains("JAKARTA") || daerah.contains("BANTEN") ||
                                daerah.contains("JAWA") || daerah.contains("YOGYAKARTA") ||
                                daerah.contains("JOGJA") || daerah.contains("SUNDA") ||
                                daerah.contains("BETAWI") || daerah.contains("MADURA") ||
                                daerah.contains("CEREBON") || daerah.contains("SOLO") ||
                                daerah.contains("SEMARANG") || daerah.contains("SURABAYA")
                    }
                    "BALI & NUSA" -> {
                        daerah.contains("BALI") || daerah.contains("NTB") ||
                                daerah.contains("LOMBOK") || daerah.contains("SUMBAWA") ||
                                daerah.contains("NTT") || daerah.contains("KUPANG") ||
                                daerah.contains("FLORES") || daerah.contains("SUMBA")
                    }
                    "KALIMANTAN" -> {
                        daerah.contains("KALIMANTAN") || daerah.contains("PONTIANAK") ||
                                daerah.contains("BANJARMASIN") || daerah.contains("SAMARINDA") ||
                                daerah.contains("PALANGKARAYA") || daerah.contains("TARAKAN") ||
                                daerah.contains("DAYAK") || daerah.contains("BANJAR")
                    }
                    "SULAWESI" -> {
                        daerah.contains("SULAWESI") || daerah.contains("MAKASSAR") ||
                                daerah.contains("MANADO") || daerah.contains("PALU") ||
                                daerah.contains("KENDARI") || daerah.contains("GORONTALO") ||
                                daerah.contains("MAMUJU") || daerah.contains("BUGIS") ||
                                daerah.contains("TORAJA") || daerah.contains("MINAHASA")
                    }
                    "MALUKU" -> {
                        daerah.contains("MALUKU") || daerah.contains("AMBON") ||
                                daerah.contains("TERNATE") || daerah.contains("TIDORE") ||
                                daerah.contains("SOFIFI") || daerah.contains("BANDA")
                    }
                    "PAPUA" -> {
                        daerah.contains("PAPUA") || daerah.contains("JAYAPURA") ||
                                daerah.contains("MANOKWARI") || daerah.contains("SORONG") ||
                                daerah.contains("MERAUKE") || daerah.contains("NABIRE") ||
                                daerah.contains("WAMENA") || daerah.contains("BIAK")
                    }
                    else -> daerah.contains(selectedCategory)
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        viewModel.fetchRecipes()
    }

    Scaffold(
        containerColor = HomeDeepBlack,
        bottomBar = {
            BottomNavigationBar(navController = navController)
        },
        // Tombol AI Mengambang (Floating Action Button)
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAIDialog = true },
                containerColor = HomeBaliGold,
                shape = CircleShape,
                modifier = Modifier.padding(bottom = 16.dp) // Agar tidak tertutup bar bawah
            ) {
                Icon(Icons.Default.AutoAwesome, contentDescription = "Tanya AI", tint = Color.Black)
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {

            // 1. BACKGROUND TEXTURE
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier.fillMaxSize().alpha(0.05f),
                contentScale = ContentScale.Crop
            )

            // 2. RADIAL LIGHTING
            Box(
                modifier = Modifier.fillMaxSize()
                    .background(Brush.radialGradient(colors = listOf(Color.Transparent, HomeDeepBlack), radius = 1200f))
            )

            // --- CONTENT LAYER ---
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(30.dp))

                // Luxury Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(HomeBaliGold))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "WARISAN KULINER",
                                color = HomeBaliGold,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 4.sp
                            )
                        }
                        Text(
                            text = "Arsip Nusantara",
                            color = Color.White,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif,
                            letterSpacing = 1.sp
                        )
                    }

                    // Sisi Kanan: Row untuk tombol Kamus dan Profil agar sejajar
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // 1. Tombol Kamus Substitusi
                        Surface(
                            onClick = { navController.navigate("substitution_route") },
                            shape = CircleShape,
                            color = HomeCardBackground.copy(alpha = 0.7f),
                            border = BorderStroke(0.5.dp, HomeBaliGold.copy(alpha = 0.4f)),
                            modifier = Modifier.size(42.dp),
                            shadowElevation = 4.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.MenuBook,
                                    contentDescription = "Kamus",
                                    tint = HomeBaliGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))
                    }

                    // --- TOMBOL PROFIL (Sudah Ada) ---
                    Surface(
                        onClick = { navController.navigate("profile") },
                        shape = CircleShape,
                        color = HomeCardBackground,
                        border = BorderStroke(0.5.dp, HomeBaliGold.copy(alpha = 0.4f)),
                        modifier = Modifier.size(52.dp),
                        shadowElevation = 8.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = HomeBaliGold, modifier = Modifier.size(24.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { newValue ->
                        searchQuery = newValue
                        viewModel.searchRecipes(newValue)
                    },
                    placeholder = { Text("Cari cita rasa pusaka...", color = HomeSoftGray, fontSize = 14.sp) },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Search, null, tint = HomeBaliGold, modifier = Modifier.size(20.dp)) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = HomeCardBackground.copy(alpha = 0.5f),
                        unfocusedContainerColor = HomeCardBackground.copy(alpha = 0.3f),
                        focusedBorderColor = HomeBaliGold,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.1f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = HomeBaliGold
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                // --- LUXURY CATEGORY FILTER ---
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 8.dp)
                ) {
                    items(categories) { category ->
                        val isSelected = selectedCategory == category
                        val chipBgColor by animateColorAsState(if (isSelected) HomeBaliGold else HomeCardBackground.copy(0.5f))
                        val textColor by animateColorAsState(if (isSelected) Color.Black else Color.White.copy(0.6f))

                        Surface(
                            onClick = { selectedCategory = category },
                            shape = RoundedCornerShape(12.dp),
                            color = chipBgColor,
                            border = BorderStroke(0.5.dp, if (isSelected) HomeBaliGold else Color.White.copy(0.1f)),
                        ) {
                            Text(
                                text = category,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp,
                                color = textColor
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Content Area
                if (recipes.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(color = HomeBaliGold, strokeWidth = 2.dp)
                            Spacer(modifier = Modifier.height(20.dp))
                            Text("Membuka kitab resep...", color = HomeSoftGray, fontFamily = FontFamily.Serif)
                        }
                    }
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(24.dp),
                        contentPadding = PaddingValues(bottom = 100.dp)
                    ) {
                        items(filteredRecipes) { recipe ->
                            val isFavorite = favorites.any { it.id_resep == recipe.id_resep }
                            RecipeGridCard(
                                recipe = recipe,
                                isFavorite = isFavorite,
                                onItemClick = { onRecipeClick(recipe.id_resep) },
                                onFavClick = { viewModel.toggleFavorit(recipe) }
                            )
                        }
                    }
                }
            }

            // --- JENDELA DIALOG AI (EYANG RASA) ---
            if (showAIDialog) {
                AIDialog(
                    onDismiss = { showAIDialog = false },
                    aiResponse = aiResponse,
                    isLoading = isAILoading,
                    onSendQuery = { query ->
                        isAILoading = true
                        scope.launch {
                            aiResponse = aiService.tanyaEyang(query)
                            isAILoading = false
                        }
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIDialog(
    onDismiss: () -> Unit,
    aiResponse: String,
    isLoading: Boolean,
    onSendQuery: (String) -> Unit
) {
    var userQuery by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(28.dp),
            color = HomeCardBackground.copy(alpha = 0.98f),
            border = BorderStroke(1.dp, Brush.verticalGradient(listOf(HomeBaliGold, Color.Transparent)))
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Default.AutoAwesome, null, tint = HomeBaliGold, modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    "Tanya Eyang Rasa",
                    color = HomeBaliGold,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                )

                Spacer(modifier = Modifier.height(20.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 80.dp, max = 250.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White.copy(alpha = 0.05f))
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = HomeBaliGold,
                            modifier = Modifier.size(24.dp).align(Alignment.Center)
                        )
                    } else {
                        Text(
                            text = if (aiResponse.isEmpty()) "Ada yang bisa Eyang bantu tentang hidangan hari ini?" else aiResponse,
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 14.sp,
                            lineHeight = 22.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = userQuery,
                    onValueChange = { userQuery = it },
                    placeholder = { Text("Contoh: Resep ayam pedas dari Bali...", fontSize = 12.sp, color = HomeSoftGray) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = HomeBaliGold,
                        unfocusedBorderColor = Color.White.copy(0.1f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        onSendQuery(userQuery)
                        userQuery = ""
                    },
                    enabled = userQuery.isNotEmpty() && !isLoading,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = HomeBaliGold)
                ) {
                    Text("Kirim", color = Color.Black, fontWeight = FontWeight.Bold)
                }

                TextButton(onClick = onDismiss) {
                    Text("Tutup", color = HomeSoftGray)
                }
            }
        }
    }
}

@Composable
fun RecipeGridCard(
    recipe: RecipeResponse,
    isFavorite: Boolean,
    onItemClick: () -> Unit,
    onFavClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .clickable { onItemClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = HomeCardBackground),
        border = BorderStroke(0.5.dp, Color.White.copy(alpha = 0.05f))
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(180.dp)) {
                AsyncImage(
                    model = recipe.url_gambar,
                    contentDescription = recipe.nama_resep,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Surface(
                    modifier = Modifier.align(Alignment.TopEnd).padding(12.dp).size(34.dp),
                    shape = CircleShape,
                    color = Color.Black.copy(alpha = 0.4f),
                    border = BorderStroke(0.5.dp, Color.White.copy(alpha = 0.2f))
                ) {
                    IconButton(onClick = onFavClick) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = null,
                            tint = if (isFavorite) Color(0xFFE91E63) else Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize()
                        .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(0.8f)), startY = 350f))
                )
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = recipe.nama_resep,
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Place, null, tint = HomeBaliGold, modifier = Modifier.size(10.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = recipe.asal_daerah.uppercase(),
                        color = HomeBaliGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 2.sp
                    )
                }
            }
        }
    }
}