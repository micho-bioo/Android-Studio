package com.drizzy.rentify.data

data class tenant(
    val fullName: String = "",
    val phoneNumber: String = "",
    val rentAmount: String = "",
    val rentStatus: String = "",
    val houseNumber: String = "",
    val moveInDate: String = "", // For now, store as String like "2025-04-30"
    val email: String = "",
    val userId: String = "",
    val password: String,
)
