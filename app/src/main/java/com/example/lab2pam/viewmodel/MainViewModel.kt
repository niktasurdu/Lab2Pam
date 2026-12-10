package com.example.lab2pam.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2pam.data.BookedAppointment
import com.example.lab2pam.data.ChatThread
import com.example.lab2pam.data.Repository
import com.example.lab2pam.model.Doctor
import com.example.lab2pam.model.HealthService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

sealed interface AppUiState {
    object Loading : AppUiState
    object Success : AppUiState
    object Empty : AppUiState
    data class Error(val message: String) : AppUiState
}

data class MainUiState(
    val uiState: AppUiState = AppUiState.Loading,
    val doctors: List<Doctor> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: String? = null,
    val sortOption: String = "default",
    val bookedAppointments: List<BookedAppointment> = emptyList(),
    val activeChats: List<ChatThread> = emptyList()
)

class MainViewModel : ViewModel() {
    private val _state = MutableStateFlow(MainUiState())
    val state: StateFlow<MainUiState> = _state.asStateFlow()

    init {
        loadDataFromJsonAsync()
    }

    // Asynchronous data loading (simulating reading from a JSON asset file)
    fun loadDataFromJsonAsync() {
        viewModelScope.launch(Dispatchers.IO) {
            _state.update { it.copy(uiState = AppUiState.Loading) }
            try {
                // Simulate asynchronous network or JSON parsing delay
                delay(1000)
                val loadedDoctors = Repository.doctors.toList()
                val loadedServices = Repository.healthServices
                
                _state.update {
                    it.copy(
                        uiState = if (loadedDoctors.isEmpty()) AppUiState.Empty else AppUiState.Success,
                        doctors = loadedDoctors
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(uiState = AppUiState.Error(e.localizedMessage ?: "Erore la încărcarea datelor"))
                }
            }
        }
    }

    fun setSearchQuery(query: String) {
        _state.update { it.copy(searchQuery = query) }
    }

    fun setCategory(categoryId: String?) {
        _state.update { 
            val newCategory = if (it.selectedCategory == categoryId) null else categoryId
            it.copy(selectedCategory = newCategory) 
        }
    }

    fun setSortOption(option: String) {
        _state.update { it.copy(sortOption = option) }
    }

    fun toggleFavorite(doctorId: String) {
        _state.update { currentState ->
            val updatedDoctors = currentState.doctors.map { doctor ->
                if (doctor.id == doctorId) doctor.copy(isFavorite = !doctor.isFavorite) else doctor
            }
            // Also update Repository
            for (i in Repository.doctors.indices) {
                if (Repository.doctors[i].id == doctorId) {
                    Repository.doctors[i] = Repository.doctors[i].copy(isFavorite = !Repository.doctors[i].isFavorite)
                }
            }
            currentState.copy(doctors = updatedDoctors)
        }
    }

    fun bookAppointment(doctor: Doctor, date: String, time: String) {
        val newAppointment = BookedAppointment(
            id = UUID.randomUUID().toString(),
            doctor = doctor,
            date = date,
            time = time
        )
        Repository.bookedAppointments.add(newAppointment)
        _state.update { it.copy(bookedAppointments = Repository.bookedAppointments.toList()) }
    }

    fun cancelAppointment(appointmentId: String) {
        Repository.bookedAppointments.removeIf { it.id == appointmentId }
        _state.update { it.copy(bookedAppointments = Repository.bookedAppointments.toList()) }
    }

    fun sendChatMessage(doctor: Doctor, messageText: String, replyText: String) {
        val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val existingThread = Repository.activeChats.find { it.doctor.id == doctor.id }
        if (existingThread != null) {
            existingThread.lastMessage = replyText
            existingThread.timestamp = timeFormat
        } else {
            Repository.activeChats.add(ChatThread(doctor = doctor, lastMessage = replyText, timestamp = timeFormat))
        }
        _state.update { it.copy(activeChats = Repository.activeChats.toList()) }
    }
}
