package com.drizzy.rentify.ui.theme.Apartments

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.drizzy.rentify.model.ApartmentAddViewModel
import com.drizzy.rentify.navigation.ROUTE_ADMIN_HOME

@Composable
fun AddApartmentScreen(viewModel: ApartmentAddViewModel, navController: NavHostController) {
    var apartmentName by remember { mutableStateOf(TextFieldValue("")) }
    var apartmentNumber by remember { mutableStateOf(TextFieldValue("")) }
    var location by remember { mutableStateOf(TextFieldValue("")) }
    var monthlyRent by remember { mutableStateOf(TextFieldValue("")) }
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Add New Apartment", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(value = apartmentName, onValueChange = { apartmentName = it }, label = { Text("Apartment Name") })
        OutlinedTextField(value = apartmentNumber, onValueChange = { apartmentNumber = it }, label = { Text("Apartment Number") })
        OutlinedTextField(value = location, onValueChange = { location =  it}, label = { Text("Location") })
        OutlinedTextField(value = monthlyRent, onValueChange = { monthlyRent = it }, label = { Text("Monthly Rent") }, keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number))
//rent should be numerical
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            viewModel.addApartment(apartmentName.toString(),
                apartmentNumber.toString(),
                location.toString(), monthlyRent.toString(), context)
            navController.navigate(ROUTE_ADMIN_HOME)
        }) {
            Text("Add Apartment")
        }
    }
}