package com.example.lab2pam.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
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
import com.example.lab2pam.data.ChatThread
import com.example.lab2pam.data.Repository
import com.example.lab2pam.model.Doctor
import com.example.lab2pam.viewmodel.MainViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

fun generateSmartResponse(query: String, doctor: Doctor): String {
    val q = query.lowercase()
    val lang = LanguageManager.currentLanguage
    return when {
        q.contains("preț") || q.contains("pret") || q.contains("cost") || q.contains("lei") || q.contains("mdl") || q.contains("price") || q.contains("цена") -> {
            when (lang) {
                AppLanguage.RO -> "Consultația mea costă ${doctor.priceMdl.toInt()} MDL. Puteți face o programare direct din aplicație."
                AppLanguage.EN -> "My consultation fee is ${doctor.priceMdl.toInt()} MDL. You can book an appointment directly through the app."
                AppLanguage.RU -> "Стоимость моей консультации составляет ${doctor.priceMdl.toInt()} MDL. Вы можете записаться прямо через приложение."
            }
        }
        q.contains("programare") || q.contains("data") || q.contains("ora") || q.contains("appointment") || q.contains("schedule") || q.contains("запись") || q.contains("время") -> {
            val days = when (lang) {
                AppLanguage.RO -> doctor.workingDaysRo.joinToString(", ")
                AppLanguage.EN -> doctor.workingDaysEn.joinToString(", ")
                AppLanguage.RU -> doctor.workingDaysRu.joinToString(", ")
            }
            when (lang) {
                AppLanguage.RO -> "Sunt disponibil(ă) în zilele de $days la orele ${doctor.workingHours.joinToString(", ")}. Vă aștept!"
                AppLanguage.EN -> "I am available on $days at ${doctor.workingHours.joinToString(", ")}. Looking forward to seeing you!"
                AppLanguage.RU -> "Я доступен(на) в дни: $days в часы: ${doctor.workingHours.joinToString(", ")}. Жду вас!"
            }
        }
        q.contains("durere") || q.contains("simptom") || q.contains("boală") || q.contains("pain") || q.contains("symptom") || q.contains("боль") || q.contains("симво") -> {
            when (lang) {
                AppLanguage.RO -> "Înțeleg starea dumneavoastră. Este important să nu neglijați aceste simptome și să veniți la un consult fizic la ${doctor.clinicRo}."
                AppLanguage.EN -> "I understand your condition. It's important not to ignore these symptoms and schedule an in-person consultation at ${doctor.clinicEn}."
                AppLanguage.RU -> "Я понимаю ваше состояние. Важно не игнорировать эти симптомы и записаться на очный прием в ${doctor.clinicRu}."
            }
        }
        else -> {
            val responses = when (lang) {
                AppLanguage.RO -> doctor.chatResponsesRo
                AppLanguage.EN -> doctor.chatResponsesEn
                AppLanguage.RU -> doctor.chatResponsesRu
            }
            responses.random()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    doctor: Doctor,
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    var messageText by remember { mutableStateOf("") }
    val initialGreeting = when (LanguageManager.currentLanguage) {
        AppLanguage.RO -> doctor.chatResponsesRo[0]
        AppLanguage.EN -> doctor.chatResponsesEn[0]
        AppLanguage.RU -> doctor.chatResponsesRu[0]
    }

    val messages = remember {
        mutableStateListOf(
            ChatMessage(text = initialGreeting, isUser = false)
        )
    }
    val coroutineScope = rememberCoroutineScope()

    // Update active chat thread in repository
    LaunchedEffect(messages.last()) {
        val lastMsg = messages.last().text
        val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val existingThread = Repository.activeChats.find { it.doctor.id == doctor.id }
        if (existingThread != null) {
            existingThread.lastMessage = lastMsg
            existingThread.timestamp = timeFormat
        } else {
            Repository.activeChats.add(ChatThread(doctor = doctor, lastMessage = lastMsg, timestamp = timeFormat))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = rememberAsyncImagePainter(doctor.imageUrl),
                            contentDescription = null,
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = doctor.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color.Black
                            )
                            val specialty = when (LanguageManager.currentLanguage) {
                                AppLanguage.RO -> doctor.specialtyRo
                                AppLanguage.EN -> doctor.specialtyEn
                                AppLanguage.RU -> doctor.specialtyRu
                            }
                            Text(
                                text = specialty,
                                fontSize = 11.sp,
                                color = Color(0xFF00A8A8)
                            )
                        }
                    }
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
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        placeholder = { Text(strings("type_message"), color = Color.Gray) },
                        shape = RoundedCornerShape(24.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00A8A8),
                            unfocusedBorderColor = Color.LightGray,
                            focusedContainerColor = Color(0xFFF8F9FA),
                            unfocusedContainerColor = Color(0xFFF8F9FA)
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = {
                            if (messageText.isNotBlank()) {
                                val userMsg = messageText
                                messages.add(ChatMessage(text = userMsg, isUser = true))
                                messageText = ""

                                coroutineScope.launch {
                                    delay(1000)
                                    val smartReply = generateSmartResponse(userMsg, doctor)
                                    messages.add(ChatMessage(text = smartReply, isUser = false))
                                    viewModel.sendChatMessage(doctor, userMsg, smartReply)
                                }
                            }
                        },
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color(0xFF00A8A8), CircleShape)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = strings("send"), tint = Color.White)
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
                .padding(16.dp)
        ) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(messages) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Surface(
                            shape = RoundedCornerShape(
                                topStart = 16.dp,
                                topEnd = 16.dp,
                                bottomStart = if (msg.isUser) 16.dp else 4.dp,
                                bottomEnd = if (msg.isUser) 4.dp else 16.dp
                            ),
                            color = if (msg.isUser) Color(0xFF00A8A8) else Color.White,
                            shadowElevation = 1.dp,
                            modifier = Modifier.widthIn(max = 280.dp)
                        ) {
                            Text(
                                text = msg.text,
                                color = if (msg.isUser) Color.White else Color.Black,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
