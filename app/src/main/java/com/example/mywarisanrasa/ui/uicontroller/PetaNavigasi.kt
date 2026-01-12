package com.example.mywarisanrasa.ui.uicontroller

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mywarisanrasa.ui.*
import com.example.mywarisanrasa.viewmodel.AuthViewModel
import com.example.mywarisanrasa.viewmodel.ResepViewModel

@Composable
fun HostNavigasi(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    resepViewModel: ResepViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "splash",
        modifier = modifier
    ) {

        // --- 0. RUTE SPLASH SCREEN ---
        composable("splash") {
            SplashScreen(onNextScreen = {
                // UBAH BAGIAN INI: Langsung arahkan ke login tanpa cek session
                navController.navigate("login") {
                    // Tetap hapus splash dari history agar tidak bisa di-back
                    popUpTo("splash") { inclusive = true }
                }
            })
        }
        composable("login") {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate("register") }
            )
        }

        composable("register") {
            RegisterScreen(
                viewModel = authViewModel,
                onRegisterSuccess = {
                    navController.navigate("login") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable("home") {
            HomeScreen(
                viewModel = resepViewModel,
                navController = navController, // Kirim navController ke sini
                onRecipeClick = { id ->
                    navController.navigate("detail/$id")
                },
                onAddRecipeClick = { navController.navigate("tambah_resep") },
            )
        }

        // Di dalam NavHost kamu
        composable("substitution_route") {
            SubstitutionScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable("tambah_resep") {
            AddRecipeScreen(
                viewModel = resepViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("favorit") {
            FavoriteScreen(
                resepViewModel = resepViewModel,
                onRecipeClick = { id -> navController.navigate("detail/$id") },
                navController = navController // Kirim navController ke sini
            )
        }

        composable("profile") {
            ProfileScreen(
                viewModel = authViewModel,
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0)
                    }
                },
                navController = navController
            )
        }

        // PASTIKAN BARIS INI ADA:
        composable("secret_note") {
            SecretNoteScreen(onBack = { navController.popBackStack() })
        }

        // --- RUTE DETAIL DENGAN PERBAIKAN PARAMETER ---
// Di dalam NavHost pada file PetaNavigasi.kt

// 1. Perbaiki rute Detail agar memicu navigasi ke halaman edit
        composable("detail/{recipeId}") { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId")?.toIntOrNull()
            val recipes by resepViewModel.recipes.collectAsState()
            val recipe = recipes.find { it.id_resep == recipeId }

            if (recipe != null) {
                RecipeDetailScreen(
                    recipe = recipe,
                    onBack = { navController.popBackStack() },
                    onEdit = { recipeToEdit ->
                        // Navigasi ke rute edit dengan membawa ID resep
                        navController.navigate("edit_resep/${recipeToEdit.id_resep}")
                    },
                    onDelete = { id, onResult ->
                        // Panggil fungsi viewModel
                        resepViewModel.hapusResep(id) { success, message ->
                            onResult(success, message)
                        }
                    }
                )
            }
        }

        composable("tentang_aplikasi") {
            AboutScreen(navController)
        }

// 2. Tambahkan rute baru untuk EDIT yang menggunakan AddRecipeScreen
        composable("edit_resep/{recipeId}") { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId")?.toIntOrNull()
            val recipes by resepViewModel.recipes.collectAsState()

            // Cari data resep yang ingin diedit berdasarkan ID
            val existingRecipe = recipes.find { it.id_resep == recipeId }


            if (existingRecipe != null) {
                AddRecipeScreen(
                    viewModel = resepViewModel,
                    onNavigateBack = { navController.popBackStack() },
                    existingRecipe = existingRecipe
                )
            } else {
                // Opsional: Tampilkan loading atau kembali jika data tidak ditemukan
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}
