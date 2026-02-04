package com.michobioo.drizzy.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.michobioo.drizzy.model.DashboardStat
import com.michobioo.drizzy.ui.theme.screens.dashboard.DashboardScereen
import com.michobioo.drizzy.ui.theme.screens.home.Homescreen
import com.michobioo.drizzy.ui.theme.screens.logins.loginscreen
import com.michobioo.drizzy.ui.theme.screens.register.registerscreen
import com.michobioo.drizzy.ui.theme.screens.splash.Splashscreen
//import java.lang.reflect.Modifier

@Composable
fun AppNavHost(modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier,
               navController:NavHostController= rememberNavController(),
               startDestination: String= ROUTE_SPLASH){
    NavHost(navController=navController,
        modifier = modifier,
        startDestination=startDestination){
        composable(ROUTE_HOME){
            Homescreen(navController)
        }
        composable(ROUTE_LOGIN){
            loginscreen(navController)
        }
        composable(ROUTE_REGISTER){
            registerscreen(navController)
        }
        composable("splash"){
            Splashscreen(navController)
        }
        composable(ROUTE_DASHBOARD){
            DashboardScereen()
        }
    }




}