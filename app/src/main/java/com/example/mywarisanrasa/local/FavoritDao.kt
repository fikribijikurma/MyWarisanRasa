package com.example.mywarisanrasa.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoritDao {
    @Query("SELECT * FROM favorit")
    fun getAllFavorites(): Flow<List<FavoritEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(recipe: FavoritEntity)

    @Delete
    suspend fun deleteFavorite(recipe: FavoritEntity)
}