package com.example.lab2pam.model

data class Doctor(
    val id: String,
    val name: String,
    val specialtyRo: String,
    val specialtyEn: String,
    val specialtyRu: String,
    val clinicRo: String,
    val clinicEn: String,
    val clinicRu: String,
    val priceMdl: Double,
    val rating: Double,
    val distance: String,
    val imageUrl: String,
    val descriptionRo: String,
    val descriptionEn: String,
    val descriptionRu: String,
    val workingDaysRo: List<String>,
    val workingDaysEn: List<String>,
    val workingDaysRu: List<String>,
    val workingHours: List<String>,
    val phoneNumber: String,
    val chatResponsesRo: List<String>,
    val chatResponsesEn: List<String>,
    val chatResponsesRu: List<String>,
    var isFavorite: Boolean = false
)

data class HealthService(
    val id: String,
    val titleRo: String,
    val titleEn: String,
    val titleRu: String,
    val iconRes: String
)

data class Appointment(
    val dateStr: String,
    val timeStr: String,
    val doctor: Doctor,
    val isConfirmed: Boolean = true
)
