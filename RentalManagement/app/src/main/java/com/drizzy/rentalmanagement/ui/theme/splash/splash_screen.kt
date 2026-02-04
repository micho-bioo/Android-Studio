package com.drizzy.rentalmanagement.ui.theme.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.drizzy.rentalmanagement.R
import com.drizzy.rentalmanagement.navigation.ROUTE_HOME
import com.drizzy.rentalmanagement.navigation.ROUTE_SIGNIN
import kotlinx.coroutines.delay

@Composable
fun SplashSreen(navController:NavHostController) {
    LaunchedEffect (Unit){
        delay(2000)
        navController.navigate(ROUTE_SIGNIN)
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Image(painter = painterResource(id = R.drawable.rmsplash),
            contentDescription = "Splash Screen Logo",
            modifier = Modifier.fillMaxSize())

    }
}
//
//@Preview
//@Composable
//private fun Splashprev() {
//    SplashSreen(rememberNavController())
//}