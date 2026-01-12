package com.example.mywarisanrasa.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import com.example.mywarisanrasa.local.SessionManager
import com.example.mywarisanrasa.remote.ApiClient
import com.example.mywarisanrasa.remote.UserResponse
import com.example.mywarisanrasa.repository.AuthRepository
import kotlinx.coroutines.launch

/**
 * ViewModel untuk mengelola autentikasi
 * Menggunakan Repository Pattern untuk clean architecture
 */
class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AuthRepository(ApiClient.instance)
    private val sessionManager = SessionManager(application)

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _loginError = mutableStateOf<String?>(null)
    val loginError: State<String?> = _loginError

    // --- PERBAIKAN DI SINI ---
    // Inisialisasi state userSession dengan data dari SessionManager (jika ada)
    private val _userSession = mutableStateOf<UserResponse?>(
        if (sessionManager.isLoggedIn()) {
            UserResponse(
                id_pengguna = 0, // ID dummy karena session manager biasa cuma simpan username/email
                username = sessionManager.getUsername() ?: "User", // GANTI 'username' JADI 'username'
                email = sessionManager.getEmail() ?: ""
            )
        } else null
    )
    val userSession: State<UserResponse?> = _userSession

    /**
     * Fungsi Login
     */
    fun login(email: String, sandi: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true

            // Panggil fungsi login dari repository
            val result = repository.login(email, sandi)

            result.fold(
                onSuccess = { user ->
                    // Simpan ke session pakai 'username'
                    sessionManager.saveSession(user.username, user.email)

                    _userSession.value = user
                    onResult(true, "Selamat Datang, ${user.username}") // Panggil .username
                },
                onFailure = { exception ->
                    onResult(false, exception.message ?: "Login gagal")
                }
            )
            _isLoading.value = false
        }
    }

    /**
     * Fungsi Registrasi
     */
    fun register(username: String, email: String, sandi: String, onResult: (Boolean, String) -> Unit) {
        // Validasi input sederhana
        if (username.isBlank() || email.isBlank() || sandi.isBlank()) {
            onResult(false, "Semua field wajib diisi")
            return
        }

        // Cek validitas email dan password (helper ada di repository)
        if (!repository.isValidEmail(email)) {
            onResult(false, "Format email tidak valid")
            return
        }

        if (!repository.isValidPassword(sandi)) {
            onResult(false, "Password minimal 6 karakter")
            return
        }

        viewModelScope.launch {
            _isLoading.value = true

            // Kirim data registrasi ke repository
            // Note: Parameter 'username' di sini adalah inputan user yang akan dikirim
            // sebagai field 'username' ke Backend (sesuai perbaikan authController.js sebelumnya)
            val result = repository.register(username, email, sandi)

            result.fold(
                onSuccess = { message ->
                    onResult(true, message)
                },
                onFailure = { exception ->
                    onResult(false, exception.message ?: "Registrasi gagal")
                }
            )

            _isLoading.value = false
        }
    }

    /**
     * Clear error message
     */
    fun clearError() {
        _loginError.value = null
    }

    /**
     * Logout
     */
    fun logout() {
        sessionManager.logout()
        _userSession.value = null
    }
}