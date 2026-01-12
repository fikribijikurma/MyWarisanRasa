package com.example.mywarisanrasa.ui

import android.content.Context
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.os.CountDownTimer
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Toast
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Warna tema aplikasi
private val DetailBaliGold = Color(0xFFD4AF37)
private val DetailCardGray = Color(0xFF121212)

@Composable
fun RecipeTimer(minutes: Int) {
    val context = LocalContext.current

    // Menggunakan mutableLongStateOf untuk efisiensi performa angka
    var timeLeft by remember { mutableLongStateOf(minutes * 60L) }
    var isRunning by remember { mutableStateOf(false) }
    var timer: CountDownTimer? by remember { mutableStateOf(null) }

    // Animasi progress bar (menyusut dari 1.0 ke 0.0)
    val progress by animateFloatAsState(
        targetValue = if (minutes > 0) timeLeft.toFloat() / (minutes * 60) else 0f,
        label = "TimerProgress"
    )

    // Fungsi internal untuk memicu Alarm (Suara & Getar)
    fun triggerCompletionAlarm(context: Context) {
        try {
            // 1. Bunyikan Suara Notifikasi Default
            val notificationUri: Uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
            val ringtone = RingtoneManager.getRingtone(context, notificationUri)
            ringtone.play()

            // 2. Getarkan HP selama 1 detik
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(1000, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(1000)
            }

            Toast.makeText(context, "Waktu memasak selesai!", Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // Logika pengatur waktu (CountDownTimer)
    DisposableEffect(isRunning) {
        if (isRunning) {
            timer = object : CountDownTimer(timeLeft * 1000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    timeLeft = millisUntilFinished / 1000
                }

                override fun onFinish() {
                    isRunning = false
                    timeLeft = minutes * 60L // Reset waktu saat durasi habis
                    triggerCompletionAlarm(context) // Panggil alarm saat selesai
                }
            }.start()
        } else {
            timer?.cancel()
        }
        onDispose { timer?.cancel() }
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Timer",
                        color = Color.Gray,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                    val displayMinutes = timeLeft / 60
                    val displaySeconds = timeLeft % 60
                    Text(
                        text = String.format("%02d:%02d", displayMinutes, displaySeconds),
                        color = DetailBaliGold,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                // Tombol Kontrol Start/Stop
                FilledIconButton(
                    onClick = { isRunning = !isRunning },
                    modifier = Modifier.size(40.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = if (isRunning) Color.Red.copy(0.2f) else DetailBaliGold.copy(0.2f)
                    )
                ) {
                    Icon(
                        imageVector = if (isRunning) Icons.Default.Stop else Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = if (isRunning) Color.Red else DetailBaliGold,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            // Garis kuning yang menyusut di bagian bawah kartu
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp),
                color = DetailBaliGold,
                trackColor = Color.Transparent,
            )
        }
    }
}