package com.example.mywarisanrasa.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.mywarisanrasa.R
import com.example.mywarisanrasa.local.FavoritEntity
import com.example.mywarisanrasa.viewmodel.ResepViewModel

// --- TEMA WARNA ROYAL LUXURY ---
private val FavDeepBlack = Color(0xFF070707)
private val FavCardBackground = Color(0xFF121212)
private val FavBaliGold = Color(0xFFD4AF37)
private val FavBaliRed = Color(0xFF8B0000)

// Sesuaikan dengan variabel warna global Anda
private val NavGold = Color(0xFFD4AF37)
private val NavBlack = Color(0xFF161616)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteScreen(
    resepViewModel: ResepViewModel,
    onRecipeClick: (Int) -> Unit,
    navController: NavHostController
) {
    val favoriteRecipes by resepViewModel.allFavorites.collectAsState(initial = emptyList())

    Box(modifier = Modifier.fillMaxSize().background(FavDeepBlack)) {

        // 1. BACKGROUND TEXTURE (Royal Pattern)
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.06f),
            contentScale = ContentScale.Crop
        )

        // 2. RADIAL GRADIENT (Vignette Effect)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color.Transparent, FavDeepBlack),
                        radius = 1200f
                    )
                )
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "KOLEKSI PUSAKA",
                                style = androidx.compose.ui.text.TextStyle(
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    letterSpacing = 4.sp,
                                    color = Color.White
                                )
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Box(
                                modifier = Modifier
                                    .height(1.dp)
                                    .width(40.dp)
                                    .background(FavBaliGold)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = Color.Transparent
                    )
                )
            },
            bottomBar = {
                BottomNavigationBar(navController = navController)
            }
        ) { padding ->
            if (favoriteRecipes.isEmpty()) {
                Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.Favorite,
                            contentDescription = null,
                            tint = Color.White.copy(0.1f),
                            modifier = Modifier.size(60.dp)
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            "Belum ada pusaka kuliner ditandai.",
                            color = Color.Gray,
                            fontFamily = FontFamily.Serif,
                            style = androidx.compose.ui.text.TextStyle(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.padding(padding),
                    contentPadding = PaddingValues(top = 16.dp, bottom = 120.dp, start = 24.dp, end = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(favoriteRecipes) { fav: FavoritEntity ->
                        AnimatedVisibility(
                            visible = true,
                            enter = fadeIn(animationSpec = tween(600)) +
                                    scaleIn(initialScale = 0.95f, animationSpec = tween(600))
                        ) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onRecipeClick(fav.id_resep) },
                                shape = RoundedCornerShape(20.dp),
                                color = FavCardBackground.copy(alpha = 0.6f),
                                border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.White.copy(0.08f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Initial Avatar dengan Style Mewah
                                    Box(
                                        modifier = Modifier
                                            .size(56.dp)
                                            .clip(CircleShape)
                                            .background(
                                                Brush.linearGradient(
                                                    listOf(FavBaliGold.copy(0.2f), FavDeepBlack)
                                                )
                                            )
                                            .border(0.5.dp, FavBaliGold.copy(0.4f), CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            fav.nama_resep.take(1),
                                            color = FavBaliGold,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 22.sp,
                                            fontFamily = FontFamily.Serif
                                        )
                                    }

                                    Column(
                                        modifier = Modifier.weight(1f).padding(horizontal = 20.dp)
                                    ) {
                                        Text(
                                            text = fav.nama_resep,
                                            style = MaterialTheme.typography.titleMedium.copy(
                                                fontFamily = FontFamily.Serif
                                            ),
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            letterSpacing = 0.5.sp
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.Home, // Jika ingin merujuk ke asal daerah
                                                contentDescription = null,
                                                tint = FavBaliGold,
                                                modifier = Modifier.size(10.dp)
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = fav.asal_daerah.uppercase(),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = FavBaliGold.copy(0.7f),
                                                fontWeight = FontWeight.SemiBold,
                                                letterSpacing = 2.sp
                                            )
                                        }
                                    }

                                    // Tombol Delete Minimalis
                                    IconButton(
                                        onClick = { resepViewModel.hapusDariFavorit(fav) },
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(FavBaliRed.copy(0.1f))
                                    ) {
                                        Icon(
                                            Icons.Default.Delete,
                                            contentDescription = "Hapus",
                                            tint = FavBaliRed.copy(0.8f),
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    navController: NavHostController
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp, start = 24.dp, end = 24.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp),
            shape = RoundedCornerShape(36.dp),
            color = NavBlack.copy(alpha = 0.85f),
            border = androidx.compose.foundation.BorderStroke(
                0.5.dp,
                Brush.linearGradient(listOf(Color.White.copy(0.1f), Color.Transparent))
            ),
            shadowElevation = 20.dp
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Tombol HOME - Diperbaiki logikanya
                NavItem(
                    icon = Icons.Default.Home,
                    label = "Beranda",
                    isSelected = currentRoute == "home",
                    activeColor = NavGold,
                    onClick = {
                        if (currentRoute != "home") {
                            navController.navigate("home") {
                                // Menghapus tumpukan sampai ke start destination aplikasi
                                // agar memori tetap bersih dan navigasi lancar
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )

                // Tombol TAMBAH
                Surface(
                    onClick = {
                        if (currentRoute != "tambah_resep") {
                            navController.navigate("tambah_resep") {
                                launchSingleTop = true
                            }
                        }
                    },
                    modifier = Modifier
                        .size(54.dp)
                        .offset(y = (-4).dp),
                    shape = CircleShape,
                    color = NavGold,
                    shadowElevation = 12.dp
                ) {
                    Box(
                        modifier = Modifier.background(
                            Brush.verticalGradient(listOf(NavGold, Color(0xFFB8860B)))
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Tambah",
                            tint = Color.Black,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }

                // Tombol FAVORIT
                NavItem(
                    icon = Icons.Default.Favorite,
                    label = "Favorit",
                    isSelected = currentRoute == "favorit",
                    activeColor = Color(0xFFE91E63),
                    onClick = {
                        if (currentRoute != "favorit") {
                            navController.navigate("favorit") {
                                // Selalu gunakan launchSingleTop agar tidak double screen
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    }
}
@Composable
fun NavItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    isSelected: Boolean,
    activeColor: Color,
    onClick: () -> Unit
) {
    val tint by animateColorAsState(if (isSelected) activeColor else Color.Gray.copy(0.5f))
    val iconSize by animateDpAsState(if (isSelected) 28.dp else 24.dp)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .clip(CircleShape)
            .clickable { onClick() }
            .padding(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = tint,
            modifier = Modifier.size(iconSize)
        )
        if (isSelected) {
            Box(
                modifier = Modifier
                    .padding(top = 4.dp)
                    .size(4.dp)
                    .clip(CircleShape)
                    .background(tint)
            )
        }
    }
}