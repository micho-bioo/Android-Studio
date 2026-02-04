package com.drizzy.rentify.ui.theme.Admin_home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.drizzy.rentify.model.AdminViewModel
import com.drizzy.rentify.navigation.ROUTE_ADD_APARTMENT

@Composable
fun AdminHomeScreen(viewModel: AdminViewModel, navController: NavHostController) {
    val adminData by viewModel.adminSummary.observeAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        adminData?.let { summary ->
            Text(
                text = "Admin Dashboard",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Total Apartments: ${summary.totalApartments}")
            Text(text = "Total Tenants: ${summary.totalTenants}")
            Text(text = "Vacant Units: ${summary.vacantUnits}")
            Text(text = "Rent Collected This Month: KES ${summary.totalRentCollected}")
            Text(text = "Rent Due: KES ${summary.rentDue}")

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {navController.navigate(ROUTE_ADD_APARTMENT)}) {
                Text("Add Apartment")
            }
        }
    }
}