package com.example.mywarisanrasa.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mywarisanrasa.local.FavoritEntity
import com.example.mywarisanrasa.remote.ApiClient
import com.example.mywarisanrasa.remote.RecipeResponse
import com.example.mywarisanrasa.repository.FavoritRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ResepViewModel(private val favoritRepository: FavoritRepository) : ViewModel() {

    private val _recipes = MutableStateFlow<List<RecipeResponse>>(emptyList())
    private var allRecipesList = listOf<RecipeResponse>()

    val recipes: StateFlow<List<RecipeResponse>> = _recipes

    val allFavorites: StateFlow<List<FavoritEntity>> = favoritRepository.allFavorites
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        fetchRecipes()
    }

    fun fetchRecipes() {
        viewModelScope.launch {
            try {
                val response = ApiClient.instance.getAllRecipes()
                if (response.isNotEmpty()) {
                    _recipes.value = response
                    android.util.Log.d("DEBUG_RESEP", "Berhasil menarik ${response.size} resep")
                } else {
                    android.util.Log.d("DEBUG_RESEP", "Data kosong di database")
                }
            } catch (e: Exception) {
                android.util.Log.e("DEBUG_RESEP", "Error ambil data: ${e.message}")
            }
        }
    }

    // --- FITUR PENCARIAN (Search) ---
    fun searchRecipes(query: String) {
        if (query.isEmpty()) {
            _recipes.value = allRecipesList
            return
        }

        // Lakukan filter pada data yang sudah ada (Fast Search)
        val filteredList = allRecipesList.filter {
            it.nama_resep.contains(query, ignoreCase = true) ||
                    it.asal_daerah.contains(query, ignoreCase = true)
        }
        _recipes.value = filteredList

        // Opsional: Tetap panggil API jika ingin pencarian server-side

        viewModelScope.launch {
            try {
                val response = ApiClient.instance.searchRecipes(query)
                _recipes.value = response
            } catch (e: Exception) { e.printStackTrace() }
        }

    }

    // Di dalam ResepViewModel.kt
    fun tambahResep(
        nama: String, daerah: String, waktu: String, porsi: String,
        bahan: String, cerita: String, img: String, vid: String,
        onResult: (Boolean, String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val response = ApiClient.instance.createRecipe(nama, daerah, waktu, porsi, bahan, cerita, img, vid)
                if (response.isSuccessful) {
                    fetchRecipes() // Ambil ulang semua data dari database MySQL
                    onResult(true, "Berhasil")
                } else {
                    onResult(false, "Gagal menyimpan ke database")
                }
            } catch (e: Exception) {
                onResult(false, e.message ?: "Kesalahan Jaringan")
            }
        }
    }

    // --- FITUR EDIT (Update) ---
    fun updateResep(
        id: Int,
        nama: String,
        asalDaerah: String, // Ubah dari 'daerah' menjadi 'asalDaerah' agar konsisten
        waktu: String,
        porsi: String,
        bahan: String,
        cerita: String,
        gambar: String,
        video: String,
        onResult: (Boolean, String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                // Pastikan ApiClient juga menerima parameter dengan urutan yang BENAR
                val response = ApiClient.instance.updateRecipe(
                    id, nama, asalDaerah, waktu, porsi, bahan, cerita, gambar, video
                )

                if (response.isSuccessful) {
                    fetchRecipes()
                    onResult(true, "Resep berhasil diperbarui")
                } else {
                    onResult(false, "Gagal update: ${response.code()}")
                }
            } catch (e: Exception) {
                onResult(false, e.message ?: "Gagal memperbarui resep")
            }
        }
    }

    // --- FITUR DELETE (Hapus) ---
    fun hapusResep(id: Int, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            try {
                val response = ApiClient.instance.deleteRecipe(id)
                if (response.isSuccessful) {
                    fetchRecipes() // Otomatis hilang di Home
                    onResult(true, "Resep berhasil dihapus dari database")
                } else {
                    onResult(false, "Gagal hapus: ${response.message()}")
                }
            } catch (e: Exception) {
                onResult(false, e.message ?: "Gagal menghapus resep")
            }
        }
    }

    // --- FITUR FAVORIT ---
    // Tambahkan fungsi ini di dalam class ResepViewModel di file ResepViewModel.kt

    // Masukkan ke dalam class ResepViewModel di ResepViewModel.kt

    fun toggleFavorit(recipe: RecipeResponse) {
        viewModelScope.launch {
            // Cari apakah resep ini sudah ada di daftar favorit
            val existingFav = allFavorites.value.find { it.id_resep == recipe.id_resep }

            if (existingFav != null) {
                // Jika sudah ada, hapus dari favorit
                favoritRepository.deleteFavorite(existingFav)
            } else {
                // Jika belum ada, tambah ke favorit
                val entity = FavoritEntity(
                    id_resep = recipe.id_resep,
                    nama_resep = recipe.nama_resep,
                    asal_daerah = recipe.asal_daerah,
                    url_gambar = recipe.url_gambar
                )
                favoritRepository.addFavorite(entity)
            }
        }
    }


    fun hapusDariFavorit(fav: FavoritEntity) {
        viewModelScope.launch {
            favoritRepository.deleteFavorite(fav)
        }
    }
}