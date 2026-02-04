package com.drizzy.rentify.data

import androidx.compose.ui.input.pointer.PointerId

data class TenantView(
    val userId: String,            // Used as the unique key in LazyColumn
    val fullName: String,
    val phoneNumber: String,
    val houseNumber: String
) {
}
