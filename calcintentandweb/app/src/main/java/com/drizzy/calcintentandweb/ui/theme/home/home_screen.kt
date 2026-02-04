package com.drizzy.calcintentandweb.ui.theme.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.drizzy.calcintentandweb.navigation.ROUTE_CALC
import com.drizzy.calcintentandweb.navigation.ROUTE_INTENT
import com.drizzy.calcintentandweb.navigation.ROUTE_WEB


@Composable
fun homescreen(navController:NavHostController) {
    Column (verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)){
        Text(text = "Home Screen",
            fontSize = 30.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Button(onClick = {navController.navigate(ROUTE_CALC)},
            modifier = Modifier.width(300.dp)) {
            Text(text = "Calculator",
                fontSize = 30.sp,
                fontFamily = FontFamily.SansSerif)
        }

        Button(onClick = {navController.navigate(ROUTE_WEB)},
            modifier = Modifier.width(300.dp)) {
            Text(text = "Web",
                fontSize = 30.sp,
                fontFamily = FontFamily.SansSerif)
        }
        Button(onClick = {navController.navigate(ROUTE_INTENT)},
            modifier = Modifier.width(300.dp)) {
            Text(text = "Intent",
                fontSize = 30.sp,
                fontFamily = FontFamily.SansSerif
            )
        }
    }

}

@Preview
@Composable
private fun homeprev() {
    homescreen(rememberNavController())
}

