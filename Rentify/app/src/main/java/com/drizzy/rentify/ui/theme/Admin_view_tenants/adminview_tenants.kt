package com.drizzy.rentify.ui.theme.Admin_view_tenants

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.drizzy.rentify.model.TenantListViewModel


@Composable
fun TenantListScreen(viewModel: TenantListViewModel,navController:NavHostController) {
    val tenantList by viewModel.tenants.observeAsState(emptyList())


    Text(text = "Tenants List",
        textAlign = TextAlign.Center)

    Scaffold(
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            items(tenantList, key = { it.userId }) { tenant ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Name: ${tenant.fullName}", style = MaterialTheme.typography.bodyLarge)
                        Text("Phone: ${tenant.phoneNumber}", style = MaterialTheme.typography.bodyMedium)
                        Text("House Number: ${tenant.houseNumber}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

    }
}
