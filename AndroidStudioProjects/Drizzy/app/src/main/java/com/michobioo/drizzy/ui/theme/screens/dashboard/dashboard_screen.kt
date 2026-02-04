package com.michobioo.drizzy.ui.theme.screens.dashboard

import android.app.Notification.Action
import android.content.SyncStats
import android.view.Surface
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.FlowRowScopeInstance.weight
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.michobioo.drizzy.beta.DashboardViewModel
import com.michobioo.drizzy.model.DashboardStat
import com.michobioo.drizzy.model.QuickAction

@Composable
fun DashboardScereen(ViewModel: DashboardViewModel=
androidx.lifecycle.viewmodel.compose.viewModel()) {
    val stats by ViewModel.stat.collectAsState()
    val action by ViewModel.quickAction.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background

    ) {
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

        }
        Text(
            text = "Welcome Back Drizzy",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(modifier = Modifier.height(20.dp))

        StatsSection(stats)

        Spacer(modifier = Modifier.height(20.dp))

        QuickActions(action = action)
    }


}

@Composable
fun StatsSection(stats: List<DashboardStat>) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxWidth()
    ){
        stats.forEach{
            StatCard(it)
        }
    }

}

@Composable
fun StatCard(stats: DashboardStat) {
    Card(shape = RoundedCornerShape(16.dp),
        modifier = Modifier
//            .weight(1f)
            .height(120.dp),
        colors = CardDefaults.cardColors(containerColor = stats.background)
    ) {
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween

        ){
            Icon(stats.icon, contentDescription = stats.title, tint = Color.Black)
            Column {
                Text(text = stats.title, fontSize = 14.sp, color = Color.DarkGray)
                Text(text = stats.value , fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }

}

@Composable
fun QuickActions(action: List<QuickAction>) {
    Text(
        text = "Quick Actions",
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(8.dp)
    )
    Column (verticalArrangement = Arrangement.spacedBy(12.dp)){
        action.forEach{
            ActionItem(it)
        }
    }

}

@Composable
fun ActionItem(action: QuickAction) {
    Card (shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ){
        Row (verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ){
            Icon(action.icon, contentDescription = action.title, tint = Color.Black)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = action.title, fontSize = 16.sp)
        }
    }

}

@Preview
@Composable
private fun dashboardprev() {
    DashboardScereen()

}