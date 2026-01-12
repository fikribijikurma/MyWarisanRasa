package com.example.mywarisanrasa.remote

import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // --- AUTHENTICATION ---
    @POST("auth/login")
    // Pastikan response-nya UserResponse
    suspend fun login(@Body request: Map<String, String>): Response<UserResponse>

    @POST("auth/register")
    suspend fun register(@Body request: Map<String, String>): Response<Unit>

    // --- RECIPE CRUD ---
    @GET("recipes")
    suspend fun getAllRecipes(): List<RecipeResponse>

    @GET("recipes/search")
    suspend fun searchRecipes(@Query("q") query: String): List<RecipeResponse>


    @FormUrlEncoded
    @POST("recipes/add")
    suspend fun createRecipe(
        @Field("nama_resep") nama: String,   // Sesuaikan dengan req.body.nama_resep di Node.js
        @Field("asal_daerah") daerah: String,
        @Field("waktu_masak") waktu: String,
        @Field("porsi") porsi: String,
        @Field("bahan") bahan: String,
        @Field("cerita") cerita: String,
        @Field("url_gambar") img: String,
        @Field("url_video") vid: String
    ): Response<Map<String, Any>>

    @FormUrlEncoded
    @PUT("recipes/update/{id}")
    suspend fun updateRecipe(
        @Path("id") id: Int,
        @Field("nama_resep") nama: String,
        @Field("asal_daerah") daerah: String,
        @Field("waktu_masak") waktu: String,
        @Field("porsi") porsi: String,
        @Field("bahan") bahan: String,
        @Field("cerita") cerita: String,
        @Field("url_gambar") img: String,
        @Field("url_video") vid: String
    ): Response<Map<String, Any>>


    @DELETE("recipes/delete/{id}")
    suspend fun deleteRecipe(@Path("id") id: Int): Response<Unit>
}

// PERBAIKAN DI SINI:
data class UserResponse(
    @SerializedName("id_pengguna")
    val id_pengguna: Int,

    @SerializedName("username") // <--- PASTIIN INI 'username'
    val username: String,

    @SerializedName("email")
    val email: String
)

data class LoginResponse(
    @SerializedName("message") val message: String,
    @SerializedName("user") val user: UserResponse // Data user ada di dalam sini
)


data class RecipeResponse(
    @SerializedName("id_resep") val id_resep: Int,
    @SerializedName("nama_resep") val nama_resep: String,
    @SerializedName("asal_daerah") val asal_daerah: String,
    @SerializedName("waktu_masak") val waktu_masak: String,
    @SerializedName("porsi") val porsi: String,
    @SerializedName("bahan") val bahan: String,
    @SerializedName("cerita") val cerita: String,
    @SerializedName("url_gambar") val url_gambar: String,
    @SerializedName("url_video") val url_video: String
)