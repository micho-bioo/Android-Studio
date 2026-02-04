package com.drizzy.rentalmanagement.ui.theme.signin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import com.drizzy.rentalmanagement.navigation.ROUTE_LOGIN

@Composable
fun SigninScreen(navController:NavHostController) {
    var fname by remember { mutableStateOf(TextFieldValue("")) }
    var sname by remember { mutableStateOf(TextFieldValue("")) }
    var phonenum by remember { mutableStateOf(TextFieldValue("")) }
    var housenum by remember { mutableStateOf(TextFieldValue("")) }
    var email by remember { mutableStateOf(TextFieldValue("")) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    Column (
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ){
        Text(text = "Welcome!",
            fontSize = 15.sp,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            color = Color.Black)

        OutlinedTextField(value = fname,
            onValueChange = {fname = it},
            label = { Text(text = "First Name")},
            leadingIcon = { Icon(Icons.Default.Person,
                contentDescription = "Enter First Name")},
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(value = sname,
            onValueChange = {sname = it},
            label = { Text(text = "Second Name ")},
            leadingIcon = { Icon(Icons.Default.Person,
                contentDescription = "Enter Second Name ")},
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(value = phonenum,
            onValueChange = {phonenum = it},
            label = { Text(text = "Phone Number")},
            leadingIcon = { Icon(Icons.Default.Phone,
                contentDescription = "Enter Phone Number")},
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(value = housenum,
            onValueChange = {housenum = it},
            label = { Text(text = "House Number")},
            leadingIcon = { Icon(Icons.Default.Home,
                contentDescription = "Enter House Number")},
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(value = email,
            onValueChange = {email = it},
            label = { Text(text = "E-mail")},
            leadingIcon = { Icon(Icons.Default.Email,
                contentDescription = "Enter Email")},
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(value = password,
            onValueChange = {password = it},
            label = { Text(text = "Password")},
            leadingIcon = { Icon(Icons.Default.Lock,
                contentDescription = "Enter Password")},
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        Button(onClick = {navController.navigate(ROUTE_HOME)},
//            button color
            modifier = Modifier.width(200.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)){
            Text("Signin",
                color = Color.White,
                fontSize = 30.sp,
                fontFamily = FontFamily.SansSerif)
        }

        Text(text = "Already have an Account!" +
                "CLick to login",
            fontSize = 20.sp,
            color = Color.Black,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.clickable { navController.navigate(ROUTE_LOGIN) })

    }

}

@Preview
@Composable
private fun signinprev() {
    SigninScreen(rememberNavController())

}