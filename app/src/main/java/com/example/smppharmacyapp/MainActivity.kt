package com.example.smppharmacyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.smppharmacyapp.ui.PackingListScreen
import com.example.smppharmacyapp.ui.QrScannerScreen
import com.example.smppharmacyapp.ui.theme.SMPPharmacyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SMPPharmacyAppTheme {
                var currentScreen by remember { mutableStateOf("packings") }

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                icon = {
                                    Icon(
                                        Icons.Filled.List,
                                        contentDescription = "Укладки"
                                    )
                                },
                                label = { Text("Укладки") },
                                selected = currentScreen == "packings",
                                onClick = { currentScreen = "packings" }
                            )
                            NavigationBarItem(
                                icon = {
                                    Icon(
                                        Icons.Filled.QrCode,
                                        contentDescription = "Сканер"
                                    )
                                },
                                label = { Text("Сканер") },
                                selected = currentScreen == "scanner",
                                onClick = { currentScreen = "scanner" }
                            )
                        }
                    }
                ) { paddingValues ->
                    when (currentScreen) {
                        "packings" -> PackingListScreen()
                        "scanner" -> QrScannerScreen()
                    }
                }
            }
        }
    }
}