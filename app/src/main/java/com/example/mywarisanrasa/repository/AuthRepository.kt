package com.example.mywarisanrasa.repository

import com.example.mywarisanrasa.remote.ApiService
import com.example.mywarisanrasa.remote.UserResponse
import android.util.Patterns

class AuthRepository(private val apiService: ApiService) {

    suspend fun login(email: String, sandi: String): Result<UserResponse> {
        return try {
            val response = apiService.login(mapOf("email" to email, "password" to sandi))

            if (response.isSuccessful && response.body() != null) {
                // PERBAIKAN UTAMA DI SINI:
                // Jangan panggil response.body()!!.user
                // Karena response.body() ITU SENDIRI SUDAH data user-nya.
                val userData = response.body()!!
                Result.success(userData)
            } else {
                // Parse error message dari backend jika ada
                Result.failure(Exception("Login Gagal: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(username: String, email: String, sandi: String): Result<String> {
        return try {
            val response = apiService.register(mapOf(
                "username" to username, // Kirim sebagai 'username' sesuai backend
                "email" to email,
                "password" to sandi
            ))

            if (response.isSuccessful) {
                Result.success("Registrasi Berhasil")
            } else {
                Result.failure(Exception("Gagal Registrasi"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Helper validasi
    fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }
}