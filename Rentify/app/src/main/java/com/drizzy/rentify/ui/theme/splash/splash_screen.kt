package com.drizzy.rentify.ui.theme.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import com.drizzy.rentify.R


import com.drizzy.rentify.navigation.ROUTE_TENANT_SIGNUP
import kotlinx.coroutines.delay


@Composable
fun SplashSreen(navController: NavHostController) {
    LaunchedEffect (Unit){
        delay(2000)
        navController.navigate(ROUTE_TENANT_SIGNUP)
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
