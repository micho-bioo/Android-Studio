package com.drizzy.calcintentweb.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.drizzy.calcintentweb.ui.theme.screens.home.homescreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier,
               navController:NavHostController= rememberNavController(),
               startDestination: String= ROUTE_HOME) {
    NavHost(navController = navController,modifier=modifier,
        startDestination = startDestination){
        composable(ROUTE_HOME){
            homescreen()
        }
    }

}