//package com.drizzy.firebase.ui.theme.examplescrn
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontFamily
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.ImeAction
//import androidx.compose.ui.text.input.TextFieldValue
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//
//@Composable
//fun TestUI(modifier: Modifier = Modifier) {
//
////    var email by remember {mutableStateOf(TextFieldValue("")) }
//
//
//    Column (
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color(0xff1b2ab3))
//            .padding(16.dp),
//        horizontalAlignment = Alignment.Start
//    ){
//
//        Text(
//            text = "Log in",
//            color = Color.White,
//            fontSize = 45.sp,
//            fontWeight = FontWeight.Bold,
//            fontFamily = FontFamily.Monospace
//        )
//
//        Spacer(modifier = Modifier .height(20.dp))
//
//
//        Text(
//            text = "Email",
//            color = Color.White,
//            fontSize = 25.sp,
////            fontWeight = FontWeight.Bold,
//            fontFamily = FontFamily.Monospace
//        )
//
//        Spacer(modifier = Modifier .height(20.dp))
//
////        TextField(
////            value = emailtest,
////            onValueChange = {emailtest = it},
////            label = {
////                Text(
////                    text = "Enter Email"
////                )
////            }
////        )
//
//        OutlinedTextField(value =email , onValueChange = {email=it},
//            label = { Text(text = "Enter Email") },
//            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next),
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(8.dp),
//
//            )
//        Spacer(modifier = Modifier.height(20.dp))
//
//
//    }
//
//}
//
//@Preview
//@Composable
//private fun TestPrev (){
//    TestUI()
//}