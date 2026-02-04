package com.drizzy.rentify.data

data class AdminSummary(
    val totalApartments: Int = 0,
    val totalTenants: Int = 0,
    val vacantUnits: Int = 0,
    val totalRentCollected: Double = 0.0,
    val rentDue: Double = 0.0
)
