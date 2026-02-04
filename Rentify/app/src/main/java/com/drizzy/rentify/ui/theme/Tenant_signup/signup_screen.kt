package com.drizzy.rentify.ui.theme.Tenant_signup

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.drizzy.rentify.navigation.ROUTE_TENANT_HOME
import com.drizzy.rentify.navigation.ROUTE_TENANT_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun SignupScreen(navController: NavHostController) {
    var fullname by remember { mutableStateOf(TextFieldValue("")) }
    var phonenum by remember { mutableStateOf(TextFieldValue("")) }
    var housenum by remember { mutableStateOf(TextFieldValue("")) }
    var move_in_date by remember { mutableStateOf("") }
    var email by remember { mutableStateOf(TextFieldValue("")) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    var isError by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ) {
        Text(
            text = "Welcome!",
            fontSize = 15.sp,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        OutlinedTextField(
            value = fullname,
            onValueChange = { fullname = it },
            label = { Text(text = "Full Name") },
            leadingIcon = {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Enter Full Name"
                )
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(
            value = phonenum,
            onValueChange = { phonenum = it },
            label = { Text(text = "Phone Number") },
            leadingIcon = {
                Icon(
                    Icons.Default.Phone,
                    contentDescription = "Enter Phone Number"
                )
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(
            value = housenum,
            onValueChange = { housenum = it },
            label = { Text(text = "House Number") },
            leadingIcon = {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Enter House Number"
                )
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(
            value = move_in_date,
            onValueChange = { input ->
                move_in_date = input
                isError = !Regex("^\\d{2}/\\d{2}/\\d{4}\$").matches(input) // Matches dd/MM/yyyy format
            },
            label = { Text(text = "Move In Date (dd/MM/yyyy)") },
            leadingIcon = {
                Icon(Icons.Default.Home, contentDescription = "Enter Date")
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp),
            isError = isError // Highlights the field red if the format is incorrect
        )

        if (isError) {
            Text(text = "Invalid date format! Use dd/MM/yyyy.", color = MaterialTheme.colorScheme.error)
        }

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(text = "E-mail") },
            leadingIcon = {
                Icon(
                    Icons.Default.Email,
                    contentDescription = "Enter Email"
                )
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(text = "Password") },
            leadingIcon = {
                Icon(
                    Icons.Default.Lock,
                    contentDescription = "Enter Password"
                )
            },
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.padding(15.dp)
        )

        // Sign-In Button with Firebase Authentication Logic
        Button(
            onClick = {
                if (fullname.text.isBlank() || phonenum.text.isBlank() || housenum.text.isBlank() ||
                    move_in_date.isBlank() || email.text.isBlank() || password.text.isBlank()
                ) {
                    // Show error toast if any field is empty
                    Toast.makeText(context, "Please fill all fields!", Toast.LENGTH_SHORT).show()
                } else {
                    // Create user with Firebase Authentication
                    val auth = FirebaseAuth.getInstance()
                    auth.createUserWithEmailAndPassword(email.text, password.text)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                val userId = auth.currentUser?.uid ?: ""

                                // Save extra tenant info to Realtime Database
                                val tenantData = mapOf(
                                    "fullName" to fullname.text,
                                    "phoneNumber" to phonenum.text,
                                    "houseNumber" to housenum.text,
                                    "moveInDate" to move_in_date,
                                    "email" to email.text,
                                    "userId" to userId
                                )
                                FirebaseDatabase.getInstance().getReference("Tenants")
                                    .child(userId).setValue(tenantData)
                                    .addOnCompleteListener { dbTask ->
                                        if (dbTask.isSuccessful) {
                                            // Navigate to tenant home if successful
                                            navController.navigate(ROUTE_TENANT_HOME)
                                        } else {
                                            Toast.makeText(context, "Error saving data", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                            } else {
                                Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                }
            },
            modifier = Modifier.width(200.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Text(
                "Signup",
                color = Color.White,
                fontSize = 30.sp,
                fontFamily = FontFamily.SansSerif
            )
        }

        Text(
            text = "Already have an Account! Click to login",
            fontSize = 20.sp,
            color = Color.Black,
            fontFamily = FontFamily.SansSerif,
            modifier = Modifier.clickable { navController.navigate(ROUTE_TENANT_LOGIN) }
        )
    }
}


