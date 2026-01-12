package com.example.mywarisanrasa.ui

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content

class ChatAIService {

    // Mengambil key dari BuildConfig project kamu
    private val apiKey = "AIzaSyCBeZ7BBjQfXQD8pc-zkteuxUo0Dogi9ig"

    private val model = GenerativeModel(
        modelName = "gemini-3-flash-preview",
        apiKey = apiKey,
        systemInstruction = content {
            text("Kamu adalah 'Eyang Rasa', asisten AI bijaksana untuk aplikasi My Warisan Rasa. " +
                    "Tugasmu membantu pengguna menemukan ide masakan nusantara. " +
                    "Gunakan bahasa yang santun, puitis, dan sangat ahli tentang sejarah kuliner Indonesia.")
        }
    )

    suspend fun tanyaEyang(prompt: String): String {
        return try {
            val response = model.generateContent(prompt)
            response.text ?: "Aduh cu, Eyang sedang merenung sejenak."
        } catch (e: Exception) {
            "Sepertinya kitab resep Eyang sedang sulit dibuka: ${e.localizedMessage}"
        }
    }
}