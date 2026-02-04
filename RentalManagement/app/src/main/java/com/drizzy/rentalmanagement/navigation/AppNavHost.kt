package com.drizzy.rentalmanagement.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.drizzy.rentalmanagement.ui.theme.home.Homescreen
import com.drizzy.rentalmanagement.ui.theme.login.LoginScreen
import com.drizzy.rentalmanagement.ui.theme.signin.SigninScreen
import com.drizzy.rentalmanagement.ui.theme.splash.SplashSreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier,
               navController:NavHostController = rememberNavController(),
               startDestination: String= ROUTE_SPLASH) {
    NavHost(navController = navController,
        modifier = Modifier,
        startDestination = startDestination){
        composable(ROUTE_HOME){
            Homescreen(navController)
        }
        composable(ROUTE_SIGNIN){
            SigninScreen(navController)
            }
        composable(ROUTE_LOGIN){
            LoginScreen(navController)
        }
        composable(ROUTE_SPLASH){
            SplashSreen(navController)
        }
    }
}