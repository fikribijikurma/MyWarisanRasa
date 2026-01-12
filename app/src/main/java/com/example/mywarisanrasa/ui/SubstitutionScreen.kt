package com.example.mywarisanrasa.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Model Data
data class Substitution(
    val ingredient: String,
    val substitute: String,
    val ratio: String,
    val category: String // Kategori: DAERAH, DASAR, DAUN, atau PENGASAM
)

val substitutionList = listOf(
    // --- KATEGORI: DAERAH (KHAS WILAYAH NUSANTARA) ---
    Substitution("Asam Sunti (Aceh)", "Belimbing Wuluh Kering + Garam", "3 buah : 1 sdm", "DAERAH"),
    Substitution("Andaliman (Batak)", "Merica Szechuan + Kulit Jeruk Nipis", "1:1", "DAERAH"),
    Substitution("Asam Kandis (Minang)", "Asam Jawa / Kulit Lemon Kering", "1:1", "DAERAH"),
    Substitution("Kluwek (Rawon/Jawa)", "Zaitun Hitam + Terasi + Cokelat Bubuk", "2 biji : 3 sdm", "DAERAH"),
    Substitution("Tempe Semangit (Jawa)", "Tempe Segar (Diamkan 2 hari)", "1:1", "DAERAH"),
    Substitution("Asam Maram (Kalimantan)", "Asam Jawa + Sedikit Cuka", "3 buah : 1 sdm", "DAERAH"),
    Substitution("Bawang Dayak (Kalimantan)", "Bawang Merah + Sedikit Jahe", "1:1", "DAERAH"),
    Substitution("Buah Kelubi (Kalimantan)", "Asam Patikala / Jeruk Nipis", "1:1", "DAERAH"),
    Substitution("Terasi Udang Satang (Kaltim)", "Terasi Bakar + Ebi Halus", "1:1", "DAERAH"),
    Substitution("Kenari (Maluku/Manado)", "Kacang Almond / Mete Sangrai", "1:1", "DAERAH"),
    Substitution("Asam Patikala (Sulawesi)", "Asam Jawa + Kecombrang", "1:1", "DAERAH"),
    Substitution("Tepung Sagu (Papua)", "Tepung Tapioka / Garut", "1:1", "DAERAH"),
    Substitution("Bunga Lawang (Pekak)", "Biji Adas Manis (Fennel)", "1 bunga : 1/2 sdt", "DAERAH"),
    Substitution("Minyak Kelapa Mandar", "Minyak Kelapa Virgin (VCO)", "1:1", "DAERAH"),
    Substitution("Lada Katokkon (Toraja)", "Cabai Rawit Merah + Habanero", "1:1", "DAERAH"),
    Substitution("Garam Breyeng (Bali)", "Sea Salt / Garam Kasar", "1:1", "DAERAH"),
    Substitution("Tabia Bun (Bali)", "Cabai Jawa / Lada Hitam", "1:1", "DAERAH"),
    Substitution("Bace/Tempoyak (Sumatera)", "Durian Halus + Garam (Fermentasi)", "1:1", "DAERAH"),
    Substitution("Kincung (Medan)", "Bunga Kecombrang", "1:1", "DAERAH"),
    Substitution("Asam Cikala (Karo)", "Buah Kecombrang / Asam Jawa", "1:1", "DAERAH"),
    Substitution("Wadi (Dayak)", "Ikan/Daging Asin + Serundeng", "1:1", "DAERAH"),
    Substitution("Minyak Babi (Ciri Khas)", "Minyak Ayam / Minyak Kulit Ayam", "1:1", "DAERAH"),
    Substitution("Lada Putih Muntok", "Lada Putih Biasa (Kualitas Super)", "1:1", "DAERAH"),

    // --- KATEGORI: DASAR (BUMBU INTI & MINYAK) ---
    Substitution("Santan", "Susu Evaporasi / Fiber Creme + Air", "1:1", "DASAR"),
    Substitution("Kemiri", "Kacang Mete / Almond Sangrai", "1:1", "DASAR"),
    Substitution("Kecap Manis", "Kecap Asin + Gula Merah (Rebus kental)", "1:1", "DASAR"),
    Substitution("Terasi / Belacan", "Ebi Sangrai Halus + Kecap Asin", "1 sdt : 1 sdt", "DASAR"),
    Substitution("Gula Aren / Merah", "Gula Palem / Brown Sugar", "1:1", "DASAR"),
    Substitution("Bawang Merah", "Bawang Bombai Merah (Cincang)", "1:1", "DASAR"),
    Substitution("Minyak Wijen", "Minyak Zaitun + Wijen Sangrai", "1:1", "DASAR"),
    Substitution("Minyak Samin", "Mentega (Butter) / Margarin", "1:1", "DASAR"),
    Substitution("Kunyit Bubuk", "Bubuk Saffron / Mustard", "1/4 sdt : 1 sdt", "DASAR"),
    Substitution("Biji Pala", "Mace (Kembang Pala) / Kayu Manis", "1/4 sdt : 1/4 sdt", "DASAR"),
    Substitution("Cengkeh", "Kayu Manis / Allspice", "3 butir : 1/4 sdt", "DASAR"),
    Substitution("Bawang Putih", "Shallot (Bawang Merah Kecil)", "1 siung : 1 siung", "DASAR"),
    Substitution("Angkak (Pewarna Merah)", "Bit Merah Halus / Pewarna Makanan", "1 sdt : 1/2 sdt", "DASAR"),
    Substitution("Tauco", "Miso Paste (Jepang)", "1:1", "DASAR"),
    Substitution("Petis Udang", "Oyster Sauce (Saus Tiram) kental", "1:1", "DASAR"),
    Substitution("Kecap Inggris", "Kecap Asin + Saus Tomat + Jeruk Nipis", "1:1", "DASAR"),
    Substitution("Minyak Cabe", "Minyak Goreng + Cabai Bubuk (Panaskan)", "1:1", "DASAR"),
    Substitution("Saus Tiram", "Kecap Manis + Kaldu Jamur", "1:1", "DASAR"),
    Substitution("Kaldu Jamur", "Kaldu Ayam Bubuk / Garam + Micin", "1:1", "DASAR"),
    Substitution("Garam Industri", "Garam Laut (Sea Salt)", "1:1", "DASAR"),

    // --- KATEGORI: DAUN & REMPAH (AROMATIK) ---
    Substitution("Daun Kunyit", "Kulit Jeruk Purut + Kunyit Bubuk", "1 lembar : 1 sdt", "DAUN"),
    Substitution("Daun Salam", "Bay Leaf (Daun Salam Barat)", "1:1", "DAUN"),
    Substitution("Serai", "Parutan Kulit Lemon (Bagian Kuning)", "1 batang : 1 sdt", "DAUN"),
    Substitution("Daun Pandan", "Ekstrak Vanila (Hanya aroma)", "1 lembar : 1/4 sdt", "DAUN"),
    Substitution("Bunga Kecombrang", "Kulit Jahe + Parutan Kulit Lemon", "1:1", "DAUN"),
    Substitution("Lengkuas", "Jahe (Efek hangat mirip)", "1:1", "DAUN"),
    Substitution("Kencur", "Jahe Muda + Sedikit Jintan", "1:2", "DAUN"),
    Substitution("Temu Kunci", "Jahe Muda (Aroma lebih kuat)", "1:1", "DAUN"),
    Substitution("Daun Mangkokan", "Daun Bayam Besar + Seledri", "1:1", "DAUN"),
    Substitution("Kucai", "Daun Bawang (Bagian Hijau)", "1:1", "DAUN"),
    Substitution("Daun Jeruk Purut", "Daun Jeruk Nipis / Bay Leaf + Kulit Lemon", "1:1", "DAUN"),
    Substitution("Daun Kemangi", "Thai Basil / Italian Basil", "1:1", "DAUN"),
    Substitution("Daun Ketumbar (Cilantro)", "Daun Seledri + Perasan Jeruk Nipis", "1:1", "DAUN"),
    Substitution("Jintan", "Biji Karaway / Adas Manis", "1:1", "DAUN"),
    Substitution("Ketumbar Biji", "Biji Jintan (Cumin) - Aroma berbeda", "1:1", "DAUN"),
    Substitution("Daun Gowa", "Daun Salam Muda", "1:1", "DAUN"),
    Substitution("Daun Jati (Pembungkus)", "Daun Pisang / Kertas Cokelat", "1:1", "DAUN"),
    Substitution("Daun Kari (Salam Koja)", "Daun Bay Leaf + Sedikit Kulit Jeruk", "1:1", "DAUN"),
    Substitution("Adas Bintang", "Bunga Lawang", "1:1", "DAUN"),
    Substitution("Kayu Manis Nusantara", "Cassia Bark / Kayu Manis Batang", "1:1", "DAUN"),
    Substitution("Biji Mahoni (Obat/Rempah)", "Sambiloto", "1:1", "DAUN"),

    // --- KATEGORI: PENGASAM & BAHAN LAIN (TEPUNG) ---
    Substitution("Asam Jawa", "Cuka Apel / Air Lemon", "1 sdm : 1 sdm", "PENGASAM"),
    Substitution("Belimbing Wuluh", "Tomat Hijau / Air Jeruk Nipis", "2 buah : 1 sdm", "PENGASAM"),
    Substitution("Jeruk Limau", "Jeruk Nipis + Kulit Jeruk Purut", "1:1", "PENGASAM"),
    Substitution("Jeruk Nipis", "Lemon / Cuka Putih", "1:1", "PENGASAM"),
    Substitution("Kapur Sirih", "Baking Powder (Untuk perenyah)", "1/2 sdt : 1 sdt", "PENGASAM"),
    Substitution("Air Abu", "Baking Soda + Air", "1/2 sdt : 100ml", "PENGASAM"),
    Substitution("Tepung Maizena", "Tepung Tapioka / Garut", "1:1", "PENGASAM"),
    Substitution("Tepung Beras", "Tepung Terigu + Maizena", "3:1", "PENGASAM"),
    Substitution("Asam Gelugur", "Asam Jawa / Potongan Lemon", "1 keping : 1/2 sdt", "PENGASAM"),
    Substitution("Cuka Makan", "Air Jeruk Nipis / Lemon", "1:2", "PENGASAM"),
    Substitution("Tepung Ketan", "Tepung Beras + Sedikit Tapioka", "3:1", "PENGASAM"),
    Substitution("Ragi Instant", "Baking Powder + Asam (Cuka/Lemon)", "1 sdt : 2 sdt", "PENGASAM"),
    Substitution("Telur Bebek (Asin)", "Telur Ayam + Garam Ekstra", "1:1", "PENGASAM"),
    Substitution("Air Kelapa (Untuk Ungkep)", "Air Biasa + Sedikit Gula", "1:1", "PENGASAM"),
    Substitution("Tepung Panir", "Breadcrumbs / Kerupuk Remuk", "1:1", "PENGASAM"),
    Substitution("Tepung Hun Kwee", "Tepung Kacang Hijau / Maizena", "1:1", "PENGASAM"),
    Substitution("Baking Soda", "Baking Powder (Dosis 2x lipat)", "1/2 sdt : 1 sdt", "PENGASAM"),
    Substitution("Mayones", "Yoghurt Kental + Sedikit Lemon", "1:1", "PENGASAM")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubstitutionScreen(onBack: () -> Unit) {
    val goldColor = Color(0xFFD4AF37)
    val darkBg = Color(0xFF070707)
    val cardBg = Color(0xFF121212)

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("SEMUA") }
    val categories = listOf("SEMUA", "DAERAH", "DASAR", "DAUN", "PENGASAM")

    val filteredList = remember(searchQuery, selectedCategory) {
        substitutionList.filter {
            (selectedCategory == "SEMUA" || it.category == selectedCategory) &&
                    (it.ingredient.contains(searchQuery, ignoreCase = true) ||
                            it.substitute.contains(searchQuery, ignoreCase = true))
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(darkBg).padding(top = 50.dp, start = 24.dp, end = 24.dp)) {
        // Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
            Text("KITAB SUBSTITUSI", color = Color.White, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Cari bumbu nusantara...", color = Color.Gray, fontSize = 14.sp) },
            leadingIcon = { Icon(Icons.Default.Search, null, tint = goldColor) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = goldColor,
                unfocusedBorderColor = goldColor.copy(0.3f),
                cursorColor = goldColor
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Category Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(categories) { cat ->
                val isSelected = selectedCategory == cat
                Surface(
                    onClick = { selectedCategory = cat },
                    shape = RoundedCornerShape(20.dp),
                    color = if (isSelected) goldColor else cardBg,
                    border = BorderStroke(1.dp, goldColor.copy(0.5f))
                ) {
                    Text(
                        cat,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                        color = if (isSelected) Color.Black else goldColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // List Hasil Filter
        if (filteredList.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Bumbu tidak ditemukan dalam kitab.", color = Color.Gray)
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 32.dp)
            ) {
                items(filteredList) { item ->
                    // Memanggil fungsi Card yang didefinisikan di bawah
                    SubstitutionCard(item, cardBg, goldColor)
                }
            }
        }
    }
}

// 3. FUNGSI CARD (PASTIKAN ADA DI DALAM FILE YANG SAMA ATAU PUBLIC)
@Composable
fun SubstitutionCard(item: Substitution, bgColor: Color, goldColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        border = BorderStroke(0.5.dp, goldColor.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.ingredient.uppercase(),
                    color = goldColor,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp,
                    letterSpacing = 1.sp
                )
                Text(
                    text = item.category,
                    color = Color.Gray,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Icon(
                imageVector = Icons.Default.SwapHoriz,
                contentDescription = null,
                tint = goldColor.copy(alpha = 0.5f),
                modifier = Modifier.size(24.dp).padding(horizontal = 8.dp)
            )

            Column(
                modifier = Modifier.weight(1.2f),
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = item.substitute,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    textAlign = TextAlign.End
                )
                Text(
                    text = "Rasio ${item.ratio}",
                    color = goldColor.copy(alpha = 0.8f),
                    fontSize = 11.sp,
                    fontStyle = FontStyle.Italic
                )
            }
        }
    }
}