package com.drizzy.rentify.ui.theme.Apartments

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.drizzy.rentify.data.apartment


@Composable
fun ViewApartmentsScreen(viewModel: apartment) {
    val apartments = viewModel.apartments.observeAsState(emptyList())

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        Text("Apartments", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(apartments.value) { apartment ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Name: ${apartment.name}")
                        Text("Number: ${apartment.number}")
                        Text("Location: ${apartment.location}")
                        Text("Rent: Ksh ${apartment.rent}")
                    }
                }
            }
        }
    }
}
