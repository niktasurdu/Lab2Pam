package com.example.lab2pam.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

enum class AppLanguage(val code: String, val label: String) {
    RO("ro", "Română"),
    EN("en", "English"),
    RU("ru", "Русский")
}

object LanguageManager {
    var currentLanguage by mutableStateOf(AppLanguage.RO)
}

fun strings(key: String): String {
    val lang = LanguageManager.currentLanguage
    return when (key) {
        "greeting" -> when (lang) {
            AppLanguage.RO -> "Salut, Nichita"
            AppLanguage.EN -> "Hi, Nichita"
            AppLanguage.RU -> "Привет, Никита"
        }
        "subtitle" -> when (lang) {
            AppLanguage.RO -> "Să fii mereu sănătos"
            AppLanguage.EN -> "May you always be healthy"
            AppLanguage.RU -> "Будьте всегда здоровы"
        }
        "search_hint" -> when (lang) {
            AppLanguage.RO -> "Caută medic sau serviciu..."
            AppLanguage.EN -> "Search something"
            AppLanguage.RU -> "Поиск..."
        }
        "appointment" -> when (lang) {
            AppLanguage.RO -> "Programare"
            AppLanguage.EN -> "Appointment"
            AppLanguage.RU -> "Запись"
        }
        "health_services" -> when (lang) {
            AppLanguage.RO -> "Servicii Medicale"
            AppLanguage.EN -> "Health Services"
            AppLanguage.RU -> "Медицинские услуги"
        }
        "see_all" -> when (lang) {
            AppLanguage.RO -> "Vezi tot"
            AppLanguage.EN -> "See All"
            AppLanguage.RU -> "Все"
        }
        "nearby_doctor" -> when (lang) {
            AppLanguage.RO -> "Medici în Moldova"
            AppLanguage.EN -> "Doctors in Moldova"
            AppLanguage.RU -> "Врачи в Молдове"
        }
        "details" -> when (lang) {
            AppLanguage.RO -> "Detalii"
            AppLanguage.EN -> "Details"
            AppLanguage.RU -> "Детали"
        }
        "working_hours" -> when (lang) {
            AppLanguage.RO -> "Ore de Lucru"
            AppLanguage.EN -> "Working Hours"
            AppLanguage.RU -> "Рабочие часы"
        }
        "date" -> when (lang) {
            AppLanguage.RO -> "Data"
            AppLanguage.EN -> "Date"
            AppLanguage.RU -> "Дата"
        }
        "book_appointment" -> when (lang) {
            AppLanguage.RO -> "Rezervă o programare"
            AppLanguage.EN -> "Book an Appointment"
            AppLanguage.RU -> "Записаться на прием"
        }
        "payment" -> when (lang) {
            AppLanguage.RO -> "Plată / Preț"
            AppLanguage.EN -> "Payment / Price"
            AppLanguage.RU -> "Оплата / Цена"
        }
        "success_booking" -> when (lang) {
            AppLanguage.RO -> "Programare reușită!"
            AppLanguage.EN -> "Appointment booked successfully!"
            AppLanguage.RU -> "Запись успешно оформлена!"
        }
        "my_appointments" -> when (lang) {
            AppLanguage.RO -> "Programările mele"
            AppLanguage.EN -> "My Appointments"
            AppLanguage.RU -> "Мои записи"
        }
        "no_appointments" -> when (lang) {
            AppLanguage.RO -> "Nicio programare efectuată momentan."
            AppLanguage.EN -> "No appointments booked yet."
            AppLanguage.RU -> "Нет записей на прием."
        }
        "cancel_appointment" -> when (lang) {
            AppLanguage.RO -> "Anulează"
            AppLanguage.EN -> "Cancel"
            AppLanguage.RU -> "Отменить"
        }
        "appointment_cancelled" -> when (lang) {
            AppLanguage.RO -> "Programarea a fost anulată."
            AppLanguage.EN -> "Appointment cancelled."
            AppLanguage.RU -> "Запись отменена."
        }
        "favorites" -> when (lang) {
            AppLanguage.RO -> "Medici Favorite"
            AppLanguage.EN -> "Favorite Doctors"
            AppLanguage.RU -> "Избранные врачи"
        }
        "no_favorites" -> when (lang) {
            AppLanguage.RO -> "Niciun medic favorit adăugat."
            AppLanguage.EN -> "No favorite doctors added yet."
            AppLanguage.RU -> "Нет добавленных избранных врачей."
        }
        "chat_with" -> when (lang) {
            AppLanguage.RO -> "Chat cu"
            AppLanguage.EN -> "Chat with"
            AppLanguage.RU -> "Чат с"
        }
        "type_message" -> when (lang) {
            AppLanguage.RO -> "Scrie un mesaj..."
            AppLanguage.EN -> "Type a message..."
            AppLanguage.RU -> "Введите сообщение..."
        }
        "send" -> when (lang) {
            AppLanguage.RO -> "Trimite"
            AppLanguage.EN -> "Send"
            AppLanguage.RU -> "Отправить"
        }
        "call_doctor" -> when (lang) {
            AppLanguage.RO -> "Apel telefonic"
            AppLanguage.EN -> "Phone Call"
            AppLanguage.RU -> "Телефонный звонок"
        }
        "phone_number" -> when (lang) {
            AppLanguage.RO -> "Număr de telefon"
            AppLanguage.EN -> "Phone Number"
            AppLanguage.RU -> "Номер телефона"
        }
        "close" -> when (lang) {
            AppLanguage.RO -> "Închide"
            AppLanguage.EN -> "Close"
            AppLanguage.RU -> "Закрыть"
        }
        "chats_title" -> when (lang) {
            AppLanguage.RO -> "Conversații"
            AppLanguage.EN -> "Chats"
            AppLanguage.RU -> "Чаты"
        }
        "no_chats" -> when (lang) {
            AppLanguage.RO -> "Nicio conversație activă."
            AppLanguage.EN -> "No active chats yet."
            AppLanguage.RU -> "Нет активных чатов."
        }
        "sort_by" -> when (lang) {
            AppLanguage.RO -> "Sortează după"
            AppLanguage.EN -> "Sort by"
            AppLanguage.RU -> "Сортировать"
        }
        "sort_default" -> when (lang) {
            AppLanguage.RO -> "Implicit (Favorite)"
            AppLanguage.EN -> "Default (Favorites)"
            AppLanguage.RU -> "По умолчанию"
        }
        "sort_name" -> when (lang) {
            AppLanguage.RO -> "Nume (A - Z)"
            AppLanguage.EN -> "Name (A - Z)"
            AppLanguage.RU -> "Имя (А - Я)"
        }
        "sort_price_asc" -> when (lang) {
            AppLanguage.RO -> "Preț (Crescător)"
            AppLanguage.EN -> "Price (Low to High)"
            AppLanguage.RU -> "Цена (по возрастанию)"
        }
        "sort_price_desc" -> when (lang) {
            AppLanguage.RO -> "Preț (Descrescător)"
            AppLanguage.EN -> "Price (High to Low)"
            AppLanguage.RU -> "Цена (по убыванию)"
        }
        "sort_distance" -> when (lang) {
            AppLanguage.RO -> "Distanță"
            AppLanguage.EN -> "Distance"
            AppLanguage.RU -> "Расстояние"
        }
        else -> key
    }
}
