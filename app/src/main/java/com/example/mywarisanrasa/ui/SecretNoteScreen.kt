package com.example.mywarisanrasa.ui

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Fungsi simpan (taruh di luar class agar aman)
fun saveKokiNote(context: Context, note: String) {
    try {
        val sharedPref = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        sharedPref.edit().putString("koki_note", note).apply()
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

fun getKokiNote(context: Context): String {
    return try {
        val sharedPref = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        sharedPref.getString("koki_note", "") ?: ""
    } catch (e: Exception) {
        ""
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecretNoteScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    // Gunakan derivedState atau remember agar tidak berat saat mengetik
    var noteText by remember { mutableStateOf(getKokiNote(context)) }

    Scaffold(
        containerColor = Color(0xFF070707),
        topBar = {
            TopAppBar(
                title = {
                    Text("BUKU RAHASIA DAPUR",
                        style = androidx.compose.ui.text.TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp,
                            color = Color.White
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, null, tint = Color(0xFFD4AF37))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(20.dp)) {
            OutlinedTextField(
                value = noteText,
                onValueChange = {
                    noteText = it
                    saveKokiNote(context, it)
                },
                modifier = Modifier.fillMaxSize(),
                placeholder = { Text("Tulis rahasia dapurmu...", color = Color.DarkGray) },
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = ImeAction.Default
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFFD4AF37).copy(0.5f),
                    unfocusedBorderColor = Color(0xFFD4AF37).copy(0.2f),
                    cursorColor = Color(0xFFD4AF37)
                )
            )
        }
    }
}