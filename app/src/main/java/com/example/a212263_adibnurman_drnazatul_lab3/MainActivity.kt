package com.example.a212263_adibnurman_drnazatul_lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a212263_adibnurman_drnazatul_lab3.ui.theme.Lab3Theme

// 1. DATA MODEL: Struktur data untuk setiap kerja
data class JobItem(
    val title: String,
    val company: String,
    val pay: String,
    val category: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Memanggil tema utama dari Theme.kt
            Lab3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    JobFinderApp()
                }
            }
        }
    }
}

// 2. ROOT UI (STATE OWNER): Menguruskan semua data yang berubah (State)
@Composable
fun JobFinderApp() {
    // State Hoisting: Simpan semua data penting di level paling atas
    var searchInput by remember { mutableStateOf("") } // Apa yang ditaip
    var submittedSearch by remember { mutableStateOf("") } // Apa yang dicari selepas tekan butang
    var selectedCategory by remember { mutableStateOf("All") } // Kategori yang dipilih

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // --- SEKSYEN HEADER ---
        HeaderSection()

        Spacer(modifier = Modifier.height(24.dp))

        // --- SEKSYEN CARIAN (Search) ---
        SearchSection(
            value = searchInput,
            onValueChange = { searchInput = it },
            onSearchClick = {
                submittedSearch = searchInput
                selectedCategory = "All" // Reset kategori jika guna search bar
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- SEKSYEN KATEGORI ---
        CategorySection(
            selectedCategory = selectedCategory,
            onCategorySelected = { category ->
                selectedCategory = category
                submittedSearch = "" // Reset search bar jika pilih kategori
                searchInput = ""
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- SEKSYEN SENARAI KERJA (Dynamic & Animated) ---
        JobListSection(
            searchQuery = submittedSearch,
            categoryFilter = selectedCategory
        )

        Spacer(modifier = Modifier.height(32.dp))

        // --- FOOTER ---
        Text(
            text = "Matric No: A212263 | Name: Adib",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}

// 3. HEADER COMPONENT
@Composable
fun HeaderSection() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondary),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text("Welcome,", fontSize = 14.sp, color = Color.Gray)
            Text("Job Seeker!", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
    }
}

// 4. SEARCH COMPONENT (Stateless)
@Composable
fun SearchSection(value: String, onValueChange: (String) -> Unit, onSearchClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text("Search jobs...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier.weight(1f),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Button(
            onClick = onSearchClick,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.height(56.dp)
        ) {
            Text("Go")
        }
    }
}

// 5. CATEGORY COMPONENT (Dengan Animasi Warna)
@Composable
fun CategorySection(selectedCategory: String, onCategorySelected: (String) -> Unit) {
    Text("Popular Categories", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
    Spacer(modifier = Modifier.height(12.dp))

    Row(modifier = Modifier.fillMaxWidth()) {
        val categories = listOf("F&B", "Retail", "Event")
        categories.forEach { category ->
            // Menentukan warna secara dinamik & animasi
            val isSelected = selectedCategory == category
            val bgColor by animateColorAsState(
                targetValue = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f),
                label = "color"
            )
            val textColor by animateColorAsState(
                targetValue = if (isSelected) Color.White else MaterialTheme.colorScheme.secondary,
                label = "text"
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(bgColor)
                    .clickable { onCategorySelected(category) }
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(category, color = textColor, fontWeight = FontWeight.SemiBold)
            }
            if (category != categories.last()) Spacer(modifier = Modifier.width(8.dp))
        }
    }
}

// 6. JOB LIST COMPONENT (Logik Penapisan & Animasi List)
@Composable
fun JobListSection(searchQuery: String, categoryFilter: String) {
    // Data dummy (boleh ditambah ikut keperluan)
    val jobList = remember {
        listOf(
            JobItem("Boutique Assistant", "FashionHub KL", "RM 80 / Day", "Retail"),
            JobItem("Event Crew", "Mega Event Sdn Bhd", "RM 100 / Day", "Event"),
            JobItem("Restaurant Server", "Sedap Cafe", "RM 10 / Hour", "F&B"),
            JobItem("Cashier", "Market Mart", "RM 70 / Day", "Retail")
        )
    }

    // Logik Filter: Cek search bar dulu, kemudian cek kategori
    val filteredJobs = when {
        searchQuery.isNotBlank() -> jobList.filter { it.title.contains(searchQuery, ignoreCase = true) }
        categoryFilter != "All" -> jobList.filter { it.category == categoryFilter }
        else -> jobList
    }

    // Tajuk berubah ikut pilihan user
    val title = when {
        categoryFilter != "All" -> "Jobs in $categoryFilter"
        searchQuery.isNotBlank() -> "Results for '$searchQuery'"
        else -> "Recommended For You"
    }

    Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
    Spacer(modifier = Modifier.height(12.dp))

    // AnimatedContent: Memberikan transisi smooth (fade & scale) bila list berubah
    AnimatedContent(
        targetState = filteredJobs,
        transitionSpec = {
            (fadeIn() + scaleIn()).togetherWith(fadeOut() + scaleOut())
        },
        label = "list"
    ) { targetList ->
        Column {
            if (targetList.isEmpty()) {
                Text("No jobs found", color = Color.Gray, modifier = Modifier.padding(8.dp))
            } else {
                targetList.forEach { job ->
                    JobCard(job)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

// 7. JOB CARD COMPONENT
@Composable
fun JobCard(job: JobItem) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth().animateContentSize(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.LocationOn,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(job.title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(job.company, color = Color.Gray)
                Text(job.pay, color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
            }
        }
    }
}