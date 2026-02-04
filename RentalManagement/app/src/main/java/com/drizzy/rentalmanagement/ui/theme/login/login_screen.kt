package com.drizzy.rentalmanagement.ui.theme.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.drizzy.rentalmanagement.navigation.ROUTE_HOME
import com.drizzy.rentalmanagement.navigation.ROUTE_SIGNIN

@Composable
fun LoginScreen(navController:NavHostController) {
    var email by remember { mutableStateOf(TextFieldValue("")) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    Column (horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)){
        Text(text = "Welcome Back!",
            fontSize = 15.sp,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            color = Color.Black)

        OutlinedTextField(value = email,
            onValueChange = {email = it},
            label = { Text(text = "E-mail")},
            leadingIcon = { Icon(
                Icons.Default.Email,
                contentDescription = "Enter Email")},
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(value = password,
            onValueChange = {password = it},
            label = { Text(text = "Password")},
            leadingIcon = { Icon(
                Icons.Default.Lock,
                contentDescription = "Enter Password")
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        Button(onClick = {navController.navigate(ROUTE_HOME)},
            
            modifier = Modifier.width(200.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)){
            Text("Login",
                color = Color.White,
                fontSize = 30.sp,
                fontFamily = FontFamily.SansSerif)
        }

        Spacer(modifier = Modifier.height(15.dp))

        Row {
            Text(text = "Don't have an Account!",
                fontSize = 20.sp,
                color = Color.Black,
                fontFamily = FontFamily.SansSerif,)


            Text(text = "Please signin",
                fontSize = 20.sp,
                color = Color.Black,
                fontFamily = FontFamily.SansSerif,
                modifier = Modifier.clickable { navController.navigate(ROUTE_SIGNIN) })

        }
    }
}

@Preview
@Composable
private fun Loginprev() {
    LoginScreen(rememberNavController())

}