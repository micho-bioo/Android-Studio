package com.michobioo.drizzy.ui.theme.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.michobioo.drizzy.R
import com.michobioo.drizzy.navigation.ROUTE_HOME
import kotlinx.coroutines.delay

@Composable
fun Splashscreen(navController:NavHostController) {
    LaunchedEffect(Unit) {
        delay(3000)
        navController.navigate(ROUTE_HOME)

    }
   Box(
       contentAlignment = Alignment.Center,
       modifier = Modifier.fillMaxSize()
   ) {
       Image(painter = painterResource(id = R.drawable.newstwog),
           contentDescription = "Splash Screen Logo",
           modifier = Modifier.size(150.dp))

   }









}