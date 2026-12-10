package com.example.lab2pam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab2pam.model.Doctor
import com.example.lab2pam.ui.AppointmentDetailScreen
import com.example.lab2pam.ui.ChatScreen
import com.example.lab2pam.ui.ChatsListScreen
import com.example.lab2pam.ui.FavoritesScreen
import com.example.lab2pam.ui.HomeScreen
import com.example.lab2pam.ui.MyAppointmentsScreen
import com.example.lab2pam.ui.theme.Lab2PamTheme
import com.example.lab2pam.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab2PamTheme {
                val navController = rememberNavController()
                val viewModel: MainViewModel = viewModel()
                var selectedDoctor by remember { mutableStateOf<Doctor?>(null) }

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreen(
                            viewModel = viewModel,
                            onDoctorSelected = { doctor ->
                                selectedDoctor = doctor
                                navController.navigate("detail")
                            },
                            onNavigateToAppointments = {
                                navController.navigate("my_appointments")
                            },
                            onNavigateToFavorites = {
                                navController.navigate("favorites")
                            },
                            onNavigateToChats = {
                                navController.navigate("chats_list")
                            }
                        )
                    }
                    composable("detail") {
                        selectedDoctor?.let { doc ->
                            AppointmentDetailScreen(
                                doctor = doc,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() },
                                onBooked = {
                                    navController.popBackStack()
                                    navController.navigate("my_appointments")
                                },
                                onChatClicked = {
                                    navController.navigate("chat")
                                }
                            )
                        }
                    }
                    composable("chat") {
                        selectedDoctor?.let { doc ->
                            ChatScreen(
                                doctor = doc,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                    composable("chats_list") {
                        ChatsListScreen(
                            onChatSelected = { doctor ->
                                selectedDoctor = doctor
                                navController.navigate("chat")
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("my_appointments") {
                        MyAppointmentsScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("favorites") {
                        FavoritesScreen(
                            viewModel = viewModel,
                            onDoctorSelected = { doctor ->
                                selectedDoctor = doctor
                                navController.navigate("detail")
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
