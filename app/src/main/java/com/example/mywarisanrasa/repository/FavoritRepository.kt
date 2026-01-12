package com.example.mywarisanrasa.repository

import com.example.mywarisanrasa.local.FavoritDao
import com.example.mywarisanrasa.local.FavoritEntity
import kotlinx.coroutines.flow.Flow

/**
 * Repository untuk mengelola data Favorit
 * Mengikuti prinsip Single Source of Truth
 */
class FavoritRepository(private val favoritDao: FavoritDao) {

    /**
     * Mengambil semua data favorit sebagai Flow
     * Flow akan otomatis update UI ketika data berubah
     */
    val allFavorites: Flow<List<FavoritEntity>> = favoritDao.getAllFavorites()

    /**
     * Menambahkan resep ke favorit
     * @param favorit Entity yang akan ditambahkan
     */
    suspend fun addFavorite(favorit: FavoritEntity) {
        favoritDao.addFavorite(favorit)
    }

    /**
     * Menghapus resep dari favorit
     * @param favorit Entity yang akan dihapus
     */
    suspend fun deleteFavorite(favorit: FavoritEntity) {
        favoritDao.deleteFavorite(favorit)
    }

    /**
     * Mengecek apakah resep sudah ada di favorit
     * @param idResep ID resep yang akan dicek
     * @return true jika sudah favorit, false jika belum
     */
    suspend fun isFavorite(idResep: Int): Boolean {
        // Implementasi bisa ditambahkan di DAO jika diperlukan
        return false
    }

    /**
     * Menghapus semua favorit (untuk fitur clear all)
     */
    suspend fun deleteAllFavorites() {
        // Bisa ditambahkan query di DAO jika diperlukan
        // favoritDao.deleteAll()
    }
}