package com.michobioo.drizzy.ui.theme.screens.register

import android.graphics.fonts.FontFamily
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.michobioo.drizzy.navigation.ROUTE_LOGIN
import java.lang.reflect.Modifier


@Composable
fun registerscreen(navController:NavHostController) {
    var fname by remember { mutableStateOf(TextFieldValue("")) }
    var sname by remember { mutableStateOf(TextFieldValue("")) }
    var email by remember { mutableStateOf(TextFieldValue("")) }
    var passwordProtection by remember { mutableStateOf(TextFieldValue("")) }

    Column (verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Red)) {
        Text(text = "Register Page",
            fontSize = 40.sp,
            fontFamily = FontFamily.Monospace,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(50.dp))
        OutlinedTextField(value = fname,
            onValueChange = {fname=it},
            label = { Text(text = "Enter First Name") },
            leadingIcon = { Icon(
                Icons.Default.Person,
                contentDescription = "First Name")
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(16.dp)
        )
        OutlinedTextField(value = sname,
            onValueChange = {sname=it},
            label = { Text(text = "Enter Second Name") },
            leadingIcon = { Icon(
                Icons.Default.Person,
                contentDescription = "Second Name")
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(16.dp)
        )
        OutlinedTextField(value = email,
            onValueChange = {email=it},
            label = { Text(text = "Enter Email") },
            leadingIcon = { Icon(
                Icons.Default.Email,
                contentDescription = "Email")
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(16.dp)
        )

        OutlinedTextField(value = passwordProtection,
            onValueChange = {passwordProtection=it},
            label = { Text(text = "Enter Password") },
            leadingIcon = { Icon(
                Icons.Default.Lock,
                contentDescription = "Password")
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(16.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {/*TODO*/},
            modifier = Modifier.width(300.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
        ) {
            Text(text = "Register",
                fontSize = 30.sp,
                fontFamily = FontFamily.Monospace,
                color = Color.White)
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Already have an account?" +
                "Click to Login",
            fontSize = 20.sp,
            color = Color.Black,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.clickable { navController.navigate(ROUTE_LOGIN) })




    }
}

@Preview
@Composable
private fun regprev() {
    registerscreen(rememberNavController())

}