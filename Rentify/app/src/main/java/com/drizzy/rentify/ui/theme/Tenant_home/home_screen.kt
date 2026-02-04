package com.drizzy.rentify.ui.theme.Tenant_home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.drizzy.rentify.model.TenantViewModel
import com.google.firebase.auth.FirebaseAuth
import android.util.Log

@Composable
fun TenantHomeScreen(viewModel: TenantViewModel, userId: String) {
    val tenantData by viewModel.tenantData.observeAsState()

    // Trigger the data load when the screen is first shown or userId changes
    LaunchedEffect(userId) {
        if (userId.isNotBlank()) {
            Log.d("TenantHomeScreen", "Fetching data for userId: $userId")
            viewModel.loadTenantData(userId)
        }
    }
    FirebaseAuth.getInstance().currentUser?.uid
    // UI
    if (tenantData == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        tenantData?.let { tenant ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text("Welcome, ${tenant.fullName}")
                Text("Phone: ${tenant.phoneNumber}")
                Text("House Number: ${tenant.houseNumber}")
                Text("Move-in Date: ${tenant.moveInDate}")
                Text("Email: ${tenant.email}")
                Text("Rent Amount: ${tenant.rentAmount}")
                Text("Rent Status: ${tenant.rentStatus}")
            }
        } ?: run {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Failed to load tenant data.")
            }
        }
    }
}
