package com.example.mywarisanrasa.repository

import com.example.mywarisanrasa.remote.ApiService
import com.example.mywarisanrasa.remote.RecipeResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repository untuk mengelola data Resep dari API Backend
 */
class ResepRepository(private val apiService: ApiService) {

    /**
     * Mengambil semua resep dari server
     */
    suspend fun getAllRecipes(): Result<List<RecipeResponse>> = withContext(Dispatchers.IO) {
        try {
            val recipes = apiService.getAllRecipes()
            Result.success(recipes)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(Exception("Gagal memuat resep: ${e.message}"))
        }
    }

    /**
     * Mencari resep berdasarkan query (langsung ke server)
     */
    suspend fun searchRecipes(query: String): Result<List<RecipeResponse>> = withContext(Dispatchers.IO) {
        try {
            val recipes = apiService.searchRecipes(query)
            Result.success(recipes)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(Exception("Gagal mencari resep: ${e.message}"))
        }
    }

    /**
     * Sinkronisasi dengan ApiService: Menggunakan createRecipe
     */
    suspend fun addRecipe(
        namaResep: String,
        asalDaerah: String,
        waktuMasak: String,
        porsi: String,
        bahan: String,
        cerita: String,
        urlGambar: String,
        urlVideo: String
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            if (namaResep.isBlank() || asalDaerah.isBlank() || bahan.isBlank()) {
                return@withContext Result.failure(Exception("Nama, daerah, dan bahan wajib diisi"))
            }

            // Memanggil apiService.createRecipe sesuai definisi di ApiService.kt
            val response = apiService.createRecipe(
                nama = namaResep,
                daerah = asalDaerah,
                waktu = waktuMasak,
                porsi = porsi,
                bahan = bahan,
                cerita = cerita,
                img = urlGambar,
                vid = urlVideo
            )

            if (response.isSuccessful) {
                Result.success("Resep berhasil ditambahkan")
            } else {
                Result.failure(Exception("Gagal menambahkan: HTTP ${response.code()}"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(Exception("Error: ${e.message}"))
        }
    }

    /**
     * TAMBAHAN: Fungsi Update Resep
     */
    suspend fun updateRecipe(
        id: Int,
        namaResep: String,
        asalDaerah: String,
        waktuMasak: String,
        porsi: String,
        bahan: String,
        cerita: String,
        urlGambar: String,
        urlVideo: String
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.updateRecipe(
                id = id,
                nama = namaResep,
                daerah = asalDaerah,
                waktu = waktuMasak,
                porsi = porsi,
                bahan = bahan,
                cerita = cerita,
                img = urlGambar,
                vid = urlVideo
            )
            if (response.isSuccessful) Result.success("Berhasil diperbarui")
            else Result.failure(Exception("Gagal update"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * TAMBAHAN: Fungsi Delete Resep
     */
    suspend fun deleteRecipe(id: Int): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.deleteRecipe(id)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Gagal menghapus"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getRecipeById(id: Int): Result<RecipeResponse?> = withContext(Dispatchers.IO) {
        try {
            val allRecipes = apiService.getAllRecipes()
            val recipe = allRecipes.find { it.id_resep == id }
            if (recipe != null) Result.success(recipe)
            else Result.failure(Exception("Resep tidak ditemukan"))
        } catch (e: Exception) {
            Result.failure(Exception("Gagal memuat detail: ${e.message}"))
        }
    }

    // Fungsi-fungsi pembantu lainnya tetap sama
    suspend fun getRecipesByRegion(region: String): Result<List<RecipeResponse>> = withContext(Dispatchers.IO) {
        try {
            val allRecipes = apiService.getAllRecipes()
            val filteredRecipes = allRecipes.filter { it.asal_daerah.equals(region, ignoreCase = true) }
            Result.success(filteredRecipes)
        } catch (e: Exception) {
            Result.failure(Exception("Gagal memuat resep dari $region"))
        }
    }

    suspend fun getTotalRecipes(): Result<Int> = withContext(Dispatchers.IO) {
        try {
            val recipes = apiService.getAllRecipes()
            Result.success(recipes.size)
        } catch (e: Exception) {
            Result.failure(Exception("Gagal menghitung total"))
        }
    }
}