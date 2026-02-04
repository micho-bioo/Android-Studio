package com.michobioo.drizzy.beta

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.michobioo.drizzy.model.DashboardStat
//import com.michobioo.drizzy.model.QuickAction
import com.michobioo.drizzy.model.QuickAction
import com.michobioo.drizzy.ui.theme.screens.dashboard.QuickActions
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class DashboardViewModel :ViewModel(){
    val _stats= MutableStateFlow(
        listOf(
            DashboardStat(title = "Revenue", value = "12000", Icons.Default.Phone, Color.Blue),
            DashboardStat(title = "User","1456",Icons.Default.Person, Color.Cyan),
        )
    )
    val stat:StateFlow<List<DashboardStat>>get() = _stats
    private val _quickAction=MutableStateFlow(
        listOf(
            QuickAction("Add new user",Icons.Default.Person),
            QuickAction("Generate report",Icons.Default.AccountCircle),
            QuickAction("Settings",Icons.Default.Settings),

        )
    )
    val quickAction:StateFlow<List<QuickAction>>get() = _quickAction
}