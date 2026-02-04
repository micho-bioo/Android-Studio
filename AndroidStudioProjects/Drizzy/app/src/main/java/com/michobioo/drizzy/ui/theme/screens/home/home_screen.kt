package com.michobioo.drizzy.ui.theme.screens.home

import android.widget.Button
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.michobioo.drizzy.R
import com.michobioo.drizzy.navigation.ROUTE_DASHBOARD
import com.michobioo.drizzy.navigation.ROUTE_LOGIN
import com.michobioo.drizzy.navigation.ROUTE_REGISTER
import com.michobioo.drizzy.navigation.ROUTE_REGISTER

@Composable
fun Homescreen(navController:NavHostController) {

    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.Red),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top){
        Spacer(modifier = Modifier.height(50.dp))
        Text("Welcome To S2G",
            color = Color.Black,
            fontSize = 30.sp,
            fontFamily = FontFamily.Serif
        )
        Spacer(modifier = Modifier.height(40.dp))
        Image(painter = painterResource(id = R.drawable.stwog),
        contentDescription = "The city at night",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp))
        Spacer(modifier = Modifier.height(40.dp))
        Text("The Tough Cookies ",
            color= Color.Black,
            fontSize = 25.sp,
            fontFamily = FontFamily.Serif)
        Spacer(modifier = Modifier.height(40.dp))


        Button(onClick = {navController.navigate(ROUTE_LOGIN)},
            modifier = Modifier
                .width(200.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) {
            Text("Login",
                color = Color.White,
                fontSize = 40.sp,)
        }
        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = {navController.navigate(ROUTE_REGISTER)},
            modifier = Modifier.width(200.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) {
            Text("Register",
                color = Color.White,
                fontSize = 40.sp)
        }
        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = {navController.navigate(ROUTE_DASHBOARD)},
            modifier = Modifier.width(300.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) {
            Text("Dashboard",
                color = Color.White,
                fontSize = 40.sp)
        }

    }

}

@Preview
@Composable
private fun Homepre() {
    Homescreen(rememberNavController())
}
