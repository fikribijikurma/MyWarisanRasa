package com.example.mywarisanrasa.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorit")

data class FavoritEntity(
    @PrimaryKey val id_resep: Int,
    val nama_resep: String,
    val asal_daerah: String,
    val url_gambar: String
)