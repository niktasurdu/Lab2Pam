package com.example.lab2pam.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.EventNote
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.lab2pam.data.Repository
import com.example.lab2pam.model.Doctor
import com.example.lab2pam.viewmodel.AppUiState
import com.example.lab2pam.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onDoctorSelected: (Doctor) -> Unit,
    onNavigateToAppointments: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    onNavigateToChats: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    var sortOption by remember { mutableStateOf("default") }
    var showSortMenu by remember { mutableStateOf(false) }

    val filteredDoctors = state.doctors.filter { doctor ->
        val matchesSearch = doctor.name.contains(searchQuery, ignoreCase = true) ||
                doctor.specialtyEn.contains(searchQuery, ignoreCase = true) ||
                doctor.specialtyRo.contains(searchQuery, ignoreCase = true) ||
                doctor.clinicRo.contains(searchQuery, ignoreCase = true)
        val matchesCategory = selectedCategory == null || when (selectedCategory) {
            "tooth" -> doctor.specialtyEn.contains("Dental", true) || doctor.specialtyRo.contains("Stomatolog", true)
            "eye" -> doctor.specialtyEn.contains("Ophthalmo", true) || doctor.specialtyRo.contains("Oftalmolog", true)
            "lungs" -> doctor.specialtyEn.contains("Child", true) || doctor.specialtyRo.contains("Pediatr", true) || doctor.specialtyRo.contains("Copii", true)
            "ear" -> doctor.specialtyEn.contains("ENT", true) || doctor.specialtyRo.contains("ORL", true)
            "heart" -> doctor.specialtyEn.contains("Cardio", true) || doctor.specialtyRo.contains("Cardiolog", true)
            "brain" -> doctor.specialtyEn.contains("Neuro", true) || doctor.specialtyRo.contains("Neurolog", true)
            "skin" -> doctor.specialtyEn.contains("Skin", true) || doctor.specialtyRo.contains("Dermatolog", true)
            "bones" -> doctor.specialtyEn.contains("Orthoped", true) || doctor.specialtyRo.contains("Ortoped", true)
            "hormone" -> doctor.specialtyEn.contains("Endocrin", true) || doctor.specialtyRo.contains("Endocrinolog", true)
            "stomach" -> doctor.specialtyEn.contains("Gastro", true) || doctor.specialtyRo.contains("Gastroenterolog", true)
            "kidney" -> doctor.specialtyEn.contains("Urolog", true) || doctor.specialtyRo.contains("Urolog", true)
            "mind" -> doctor.specialtyEn.contains("Psych", true) || doctor.specialtyRo.contains("Psihiatru", true)
            else -> true
        }
        matchesSearch && matchesCategory
    }

    val sortedDoctors = when (sortOption) {
        "name" -> filteredDoctors.sortedBy { it.name }
        "price_asc" -> filteredDoctors.sortedBy { it.priceMdl }
        "price_desc" -> filteredDoctors.sortedByDescending { it.priceMdl }
        "distance" -> filteredDoctors.sortedBy {
            val dist = it.distance
            if (dist.contains("km")) {
                (dist.replace("km", "").toDoubleOrNull() ?: 0.0) * 1000
            } else {
                dist.replace("m", "").toDoubleOrNull() ?: 0.0
            }
        }
        else -> filteredDoctors.sortedByDescending { it.isFavorite }
    }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.LightGray,
                            modifier = Modifier.size(42.dp)
                        ) {
                            Image(
                                painter = rememberAsyncImagePainter("https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=200"),
                                contentDescription = "Profile",
                                contentScale = ContentScale.Crop
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = strings("greeting"),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                            Text(
                                text = strings("subtitle"),
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        // Language Switcher buttons (RO, EN, RU)
                        Row(
                            modifier = Modifier
                                .background(Color(0xFFF1F5F9), RoundedCornerShape(20.dp))
                                .padding(2.dp)
                        ) {
                            AppLanguage.entries.forEach { lang ->
                                val isSelected = LanguageManager.currentLanguage == lang
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(if (isSelected) Color(0xFF00A8A8) else Color.Transparent)
                                        .clickable { LanguageManager.currentLanguage = lang }
                                        .padding(horizontal = 6.dp, vertical = 3.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = lang.name,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else Color.DarkGray
                                    )
                                }
                            }
                        }

                        // Chats List Icon Button
                        IconButton(
                            onClick = onNavigateToChats,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = "Chats", tint = Color(0xFF00A8A8), modifier = Modifier.size(20.dp))
                        }

                        // Favorites Icon Button
                        IconButton(
                            onClick = onNavigateToFavorites,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(Icons.Default.Favorite, contentDescription = "Favorites", tint = Color.Red, modifier = Modifier.size(20.dp))
                        }

                        // My Appointments Icon Button
                        IconButton(
                            onClick = onNavigateToAppointments,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.EventNote, contentDescription = "My Appointments", tint = Color(0xFF00A8A8), modifier = Modifier.size(20.dp))
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F9FA))
                .padding(paddingValues)
        ) {
            when (state.uiState) {
                is AppUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(color = Color(0xFF00A8A8))
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = when (LanguageManager.currentLanguage) {
                                    AppLanguage.RO -> "Se încarcă datele asincron..."
                                    AppLanguage.EN -> "Loading data asynchronously..."
                                    AppLanguage.RU -> "Асинхронная загрузка данных..."
                                },
                                color = Color.Gray,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
                is AppUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(24.dp)
                        ) {
                            Icon(
                                Icons.Default.ErrorOutline,
                                contentDescription = null,
                                tint = Color.Red,
                                modifier = Modifier.size(54.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = (state.uiState as AppUiState.Error).message,
                                color = Color.DarkGray,
                                fontSize = 15.sp,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = { viewModel.loadDataFromJsonAsync() },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00A8A8))
                            ) {
                                Text(
                                    text = when (LanguageManager.currentLanguage) {
                                        AppLanguage.RO -> "Reîncearcă"
                                        AppLanguage.EN -> "Retry"
                                        AppLanguage.RU -> "Повторить"
                                    }
                                )
                            }
                        }
                    }
                }
                is AppUiState.Empty -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Default.SearchOff,
                                contentDescription = null,
                                tint = Color.Gray,
                                modifier = Modifier.size(54.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = when (LanguageManager.currentLanguage) {
                                    AppLanguage.RO -> "Nicio dată disponibilă"
                                    AppLanguage.EN -> "No data available"
                                    AppLanguage.RU -> "Нет доступных данных"
                                },
                                color = Color.Gray,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
                is AppUiState.Success -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            Spacer(modifier = Modifier.height(4.dp))
                            Box {
                                OutlinedTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    placeholder = { Text(strings("search_hint"), color = Color.Gray) },
                                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
                                    trailingIcon = {
                                        IconButton(onClick = { showSortMenu = true }) {
                                            Icon(Icons.Default.Tune, contentDescription = "Sort", tint = Color(0xFF00A8A8))
                                        }
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFF00A8A8),
                                        unfocusedBorderColor = Color.Transparent,
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                )

                                DropdownMenu(
                                    expanded = showSortMenu,
                                    onDismissRequest = { showSortMenu = false },
                                    modifier = Modifier.background(Color.White)
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(strings("sort_default")) },
                                        onClick = { sortOption = "default"; showSortMenu = false }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(strings("sort_name")) },
                                        onClick = { sortOption = "name"; showSortMenu = false }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(strings("sort_price_asc")) },
                                        onClick = { sortOption = "price_asc"; showSortMenu = false }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(strings("sort_price_desc")) },
                                        onClick = { sortOption = "price_desc"; showSortMenu = false }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(strings("sort_distance")) },
                                        onClick = { sortOption = "distance"; showSortMenu = false }
                                    )
                                }
                            }
                        }

                        // Appointment Card Banner
                        item {
                            Card(
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF00A8A8)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { if (state.doctors.isNotEmpty()) onDoctorSelected(state.doctors[0]) }
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = strings("appointment"),
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                        )
                                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.White)
                                    }
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.CalendarToday, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(text = "22 October, 2023", color = Color.White, fontSize = 13.sp)
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.AccessTime, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(text = "08:00 AM - 10.30 AM", color = Color.White, fontSize = 13.sp)
                                    }

                                    Spacer(modifier = Modifier.height(16.dp))

                                    if (state.doctors.isNotEmpty()) {
                                        Card(
                                            shape = RoundedCornerShape(16.dp),
                                            colors = CardDefaults.cardColors(containerColor = Color.White),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(12.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Image(
                                                        painter = rememberAsyncImagePainter(state.doctors[0].imageUrl),
                                                        contentDescription = null,
                                                        modifier = Modifier
                                                            .size(44.dp)
                                                            .clip(CircleShape),
                                                        contentScale = ContentScale.Crop
                                                    )
                                                    Spacer(modifier = Modifier.width(10.dp))
                                                    Column {
                                                        Text(
                                                            text = state.doctors[0].name,
                                                            fontWeight = FontWeight.Bold,
                                                            fontSize = 14.sp,
                                                            color = Color.Black
                                                        )
                                                        val specialtyText = when (LanguageManager.currentLanguage) {
                                                            AppLanguage.RO -> state.doctors[0].specialtyRo
                                                            AppLanguage.EN -> state.doctors[0].specialtyEn
                                                            AppLanguage.RU -> state.doctors[0].specialtyRu
                                                        }
                                                        Text(
                                                            text = specialtyText,
                                                            fontSize = 12.sp,
                                                            color = Color.Gray
                                                        )
                                                    }
                                                }
                                                Surface(
                                                    shape = CircleShape,
                                                    color = Color(0xFFE0F2F1),
                                                    modifier = Modifier.size(36.dp)
                                                ) {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Icon(Icons.Default.ChatBubbleOutline, contentDescription = null, tint = Color(0xFF00A8A8), modifier = Modifier.size(18.dp))
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Health Services
                        item {
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = strings("health_services"),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = Color.Black
                                    )
                                    TextButton(onClick = { selectedCategory = null }) {
                                        Text(strings("see_all"), color = Color(0xFF00A8A8), fontSize = 13.sp)
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    Repository.healthServices.forEach { service ->
                                        val isSelected = selectedCategory == service.id
                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(16.dp))
                                                .background(if (isSelected) Color(0xFF00A8A8) else Color.White)
                                                .clickable { selectedCategory = if (isSelected) null else service.id }
                                                .padding(vertical = 12.dp, horizontal = 16.dp)
                                        ) {
                                            Surface(
                                                shape = CircleShape,
                                                color = if (isSelected) Color.White.copy(alpha = 0.2f) else Color(0xFFE0F2F1),
                                                modifier = Modifier.size(48.dp)
                                            ) {
                                                Box(contentAlignment = Alignment.Center) {
                                                    val icon = when (service.id) {
                                                        "tooth" -> Icons.Default.MedicalServices
                                                        "eye" -> Icons.Default.Visibility
                                                        "lungs" -> Icons.Default.ChildCare
                                                        "ear" -> Icons.Default.Hearing
                                                        "heart" -> Icons.Default.Favorite
                                                        "brain" -> Icons.Default.Psychology
                                                        "skin" -> Icons.Default.Face
                                                        "bones" -> Icons.Default.Accessibility
                                                        "hormone" -> Icons.Default.Science
                                                        "stomach" -> Icons.Default.LocalDining
                                                        "kidney" -> Icons.Default.WaterDrop
                                                        "mind" -> Icons.Default.SelfImprovement
                                                        else -> Icons.Default.MedicalServices
                                                    }
                                                    Icon(icon, contentDescription = null, tint = if (isSelected) Color.White else Color(0xFF00A8A8))
                                                }
                                            }
                                            Spacer(modifier = Modifier.height(8.dp))
                                            val title = when (LanguageManager.currentLanguage) {
                                                AppLanguage.RO -> service.titleRo
                                                AppLanguage.EN -> service.titleEn
                                                AppLanguage.RU -> service.titleRu
                                            }
                                            Text(
                                                text = title,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Medium,
                                                color = if (isSelected) Color.White else Color.DarkGray
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Nearby Doctor List Header
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = strings("nearby_doctor"),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color.Black
                                )
                                Text(
                                    text = strings("see_all"),
                                    color = Color(0xFF00A8A8),
                                    fontSize = 13.sp,
                                    modifier = Modifier.clickable {}
                                )
                            }
                        }

                        if (sortedDoctors.isEmpty()) {
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 40.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(
                                            Icons.Default.SearchOff,
                                            contentDescription = null,
                                            tint = Color.Gray,
                                            modifier = Modifier.size(48.dp)
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = when (LanguageManager.currentLanguage) {
                                                AppLanguage.RO -> "Niciun medic găsit pentru criteriile căutate"
                                                AppLanguage.EN -> "No doctors found for search criteria"
                                                AppLanguage.RU -> "Врачи по вашему запросу не найдены"
                                            },
                                            color = Color.Gray,
                                            fontSize = 14.sp,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        } else {
                            items(sortedDoctors) { doctor ->
                                Card(
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onDoctorSelected(doctor) }
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Image(
                                            painter = rememberAsyncImagePainter(doctor.imageUrl),
                                            contentDescription = null,
                                            modifier = Modifier
                                                .size(60.dp)
                                                .clip(RoundedCornerShape(12.dp)),
                                            contentScale = ContentScale.Crop
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(
                                                    text = doctor.name,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 15.sp,
                                                    color = Color.Black
                                                )
                                                IconButton(
                                                    onClick = { viewModel.toggleFavorite(doctor.id) },
                                                    modifier = Modifier.size(24.dp)
                                                ) {
                                                    Icon(
                                                        imageVector = if (doctor.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                                        contentDescription = "Favorite",
                                                        tint = if (doctor.isFavorite) Color.Red else Color.Gray
                                                    )
                                                }
                                            }
                                            val specialty = when (LanguageManager.currentLanguage) {
                                                AppLanguage.RO -> doctor.specialtyRo
                                                AppLanguage.EN -> doctor.specialtyEn
                                                AppLanguage.RU -> doctor.specialtyRu
                                            }
                                            Text(
                                                text = specialty,
                                                fontSize = 13.sp,
                                                color = Color.Gray
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFF00A8A8), modifier = Modifier.size(14.dp))
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text(
                                                    text = "${doctor.distance} • ${doctor.priceMdl.toInt()} MDL",
                                                    fontSize = 12.sp,
                                                    color = Color.DarkGray,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(24.dp))
                        }
                    }
                }
            }
        }
    }
}
