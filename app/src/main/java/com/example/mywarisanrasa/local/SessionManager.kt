package com.example.mywarisanrasa.local

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    // Definisi shared preferences yang benar
    private val prefs: SharedPreferences = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    /**
     * Menyimpan sesi user saat login berhasil
     */
    // Lokasi: SessionManager.kt
    fun saveSession(username: String, email: String) {
        // Gunakan 'prefs' (sesuai nama variabel di atasnya), bukan sharedPreferences
        val editor = prefs.edit()
        editor.putBoolean("is_login", true) // Samakan key dengan fungsi isLoggedIn
        editor.putString("username", username)
        editor.putString("email", email)
        editor.apply()
    }


    /**
     * Mengambil username yang tersimpan
     */
    fun getUsername(): String? = prefs.getString("username", null)

    /**
     * Mengambil email yang tersimpan
     */
    fun getEmail(): String? = prefs.getString("email", null)

    /**
     * Mengecek apakah user sudah login atau belum
     */
    fun isLoggedIn(): Boolean = prefs.getBoolean("is_login", false)

    /**
     * Menghapus semua data sesi (Logout)
     */
    fun logout() {
        prefs.edit().clear().apply()
    }
}