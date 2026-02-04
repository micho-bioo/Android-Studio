package com.drizzy.calcintentandweb.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.drizzy.calcintentandweb.ui.theme.calc.CalcScreen
import com.drizzy.calcintentandweb.ui.theme.home.homescreen
import com.drizzy.calcintentandweb.ui.theme.intent.IntentScreen
import com.drizzy.calcintentandweb.ui.theme.web.WebScreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier,
               navController:NavHostController= rememberNavController(),
               startDestination: String= ROUTE_HOME) {
    NavHost(navController=navController,modifier=modifier,
        startDestination = startDestination){
        composable(ROUTE_HOME){
            homescreen(navController)
        }
        composable(ROUTE_WEB){
            WebScreen(navController)
        }
        composable(ROUTE_CALC){
            CalcScreen(navController)
        }
        composable(ROUTE_INTENT){
            IntentScreen(navController)
        }
    }

}