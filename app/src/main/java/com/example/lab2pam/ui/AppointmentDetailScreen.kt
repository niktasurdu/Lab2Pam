package com.example.lab2pam.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.lab2pam.model.Doctor
import com.example.lab2pam.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppointmentDetailScreen(
    doctor: Doctor,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onBooked: () -> Unit,
    onChatClicked: () -> Unit
) {
    val workingHoursList = doctor.workingHours
    val workingDaysList = when (LanguageManager.currentLanguage) {
        AppLanguage.RO -> doctor.workingDaysRo
        AppLanguage.EN -> doctor.workingDaysEn
        AppLanguage.RU -> doctor.workingDaysRu
    }

    var selectedTime by remember { mutableStateOf(workingHoursList.firstOrNull() ?: "10:00") }
    var selectedDate by remember { mutableStateOf(workingDaysList.firstOrNull() ?: "Luni") }
    var showSnackbar by remember { mutableStateOf(false) }
    var showPhoneDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = strings("appointment"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color(0xFF00A8A8)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Box(modifier = Modifier.padding(20.dp)) {
                    Button(
                        onClick = {
                            viewModel.bookAppointment(doctor, selectedDate, selectedTime)
                            showSnackbar = true
                            onBooked()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00A8A8)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                    ) {
                        Text(
                            text = strings("book_appointment"),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF8F9FA))
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Doctor Card Top
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = rememberAsyncImagePainter(doctor.imageUrl),
                            contentDescription = null,
                            modifier = Modifier
                                .size(80.dp)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = doctor.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color.Black
                            )
                            val specialty = when (LanguageManager.currentLanguage) {
                                AppLanguage.RO -> doctor.specialtyRo
                                AppLanguage.EN -> doctor.specialtyEn
                                AppLanguage.RU -> doctor.specialtyRu
                            }
                            Text(
                                text = specialty,
                                fontSize = 13.sp,
                                color = Color(0xFF00A8A8),
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            val clinic = when (LanguageManager.currentLanguage) {
                                AppLanguage.RO -> doctor.clinicRo
                                AppLanguage.EN -> doctor.clinicEn
                                AppLanguage.RU -> doctor.clinicRu
                            }
                            Text(
                                text = clinic,
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFE0F2F1),
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clickable(onClick = onChatClicked)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.Default.ChatBubbleOutline, contentDescription = "Chat", tint = Color(0xFF00A8A8), modifier = Modifier.size(16.dp))
                                    }
                                }
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFE0F2F1),
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clickable { showPhoneDialog = true }
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.Default.Phone, contentDescription = "Call", tint = Color(0xFF00A8A8), modifier = Modifier.size(16.dp))
                                    }
                                }
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFFE0F2F1),
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.Default.Videocam, contentDescription = "Video", tint = Color(0xFF00A8A8), modifier = Modifier.size(16.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                // Payment / Price Card
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings("payment"),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color.Black
                        )
                        Text(
                            text = "${doctor.priceMdl.toInt()} MDL",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = Color(0xFF00A8A8)
                        )
                    }
                }

                // Details Section
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = strings("details"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                    val description = when (LanguageManager.currentLanguage) {
                        AppLanguage.RO -> doctor.descriptionRo
                        AppLanguage.EN -> doctor.descriptionEn
                        AppLanguage.RU -> doctor.descriptionRu
                    }
                    Text(
                        text = description,
                        fontSize = 13.sp,
                        color = Color.DarkGray,
                        lineHeight = 20.sp
                    )
                }

                // Working Hours
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = strings("working_hours"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        workingHoursList.forEach { time ->
                            val isSelected = selectedTime == time
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (isSelected) Color(0xFF00A8A8) else Color.White,
                                shadowElevation = if (isSelected) 4.dp else 0.dp,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .clickable { selectedTime = time }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = time,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = if (isSelected) Color.White else Color.DarkGray
                                    )
                                }
                            }
                        }
                    }
                }

                // Working Days
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = strings("date"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        workingDaysList.forEach { day ->
                            val isSelected = selectedDate == day
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (isSelected) Color(0xFF00A8A8) else Color.White,
                                shadowElevation = if (isSelected) 4.dp else 0.dp,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .clickable { selectedDate = day }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = day,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = if (isSelected) Color.White else Color.DarkGray
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))
            }

            if (showSnackbar) {
                Snackbar(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp),
                    containerColor = Color(0xFF00A8A8),
                    contentColor = Color.White
                ) {
                    Text(strings("success_booking"))
                }
            }

            // Phone Dialog
            if (showPhoneDialog) {
                AlertDialog(
                    onDismissRequest = { showPhoneDialog = false },
                    title = { Text(strings("call_doctor"), fontWeight = FontWeight.Bold) },
                    text = {
                        Column {
                            Text(doctor.name)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "${strings("phone_number")}: ${doctor.phoneNumber}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color(0xFF00A8A8)
                            )
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showPhoneDialog = false }) {
                            Text(strings("close"), color = Color(0xFF00A8A8))
                        }
                    }
                )
            }
        }
    }
}
