package com.example.smppharmacyapp.ui


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smppharmacyapp.data.MockRepository
import com.example.smppharmacyapp.data.models.Packing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PackingListScreen() {
    val repository = MockRepository()
    val packings = repository.getPackings()

    Scaffold(
        topBar = {
            SmallTopAppBar(
                title = { Text("Укладки СМП") }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            items(packings) { packing ->
                PackingItem(packing)
                Divider(modifier = Modifier.padding(vertical = 8.dp))
            }
        }
    }
}

@Composable
fun PackingItem(packing: Packing) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = packing.name,
            style = MaterialTheme.typography.titleMedium
        )
        Text(text = "Дата обновления: ${packing.lastUpdated}")
        Text(text = "Количество препаратов: ${packing.medicinesCount}")
    }
}