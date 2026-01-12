package com.example.mywarisanrasa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.example.mywarisanrasa.local.AppDatabase
import com.example.mywarisanrasa.repository.FavoritRepository
import com.example.mywarisanrasa.theme.MyWarisanRasaTheme
import com.example.mywarisanrasa.ui.uicontroller.HostNavigasi
import com.example.mywarisanrasa.viewmodel.AuthViewModel
import com.example.mywarisanrasa.viewmodel.ResepViewModel

class MainActivity : ComponentActivity() {

    // 1. Inisialisasi AuthViewModel
    private val authViewModel: AuthViewModel by viewModels()

    // 2. Inisialisasi ResepViewModel (MENGGUNAKAN FACTORY karena constructor membutuhkan Repository)
    private val resepViewModel: ResepViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val database = AppDatabase.getDatabase(applicationContext)
                val repository = FavoritRepository(database.favoritDao())
                return ResepViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyWarisanRasaTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // 3. Memanggil HostNavigasi dengan parameter yang benar
                    HostNavigasi(
                        navController = navController,
                        authViewModel = authViewModel,
                        resepViewModel = resepViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}