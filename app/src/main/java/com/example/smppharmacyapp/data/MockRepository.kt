package com.example.smppharmacyapp.data

import com.example.smppharmacyapp.data.models.Packing

class MockRepository {
    fun getPackings(): List<Packing> = listOf(
        Packing("1", "Укладка №1", "07.11.2025", 15),
        Packing("2", "Укладка №2", "05.11.2025", 20),
        Packing("3", "Укладка №3", "01.11.2025", 10),
        Packing("4", "Укладка №4", "25.10.2025", 8)
    )
}
