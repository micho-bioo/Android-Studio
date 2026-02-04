package com.drizzy.rentify.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.drizzy.rentify.model.ApartmentAddViewModel
import com.drizzy.rentify.model.TenantListViewModel
import com.drizzy.rentify.model.TenantViewModel
import com.drizzy.rentify.ui.theme.Apartments.AddApartmentScreen
import com.drizzy.rentify.ui.theme.Admin_home.AdminHomeScreen
import com.drizzy.rentify.ui.theme.Admin_view_tenants.TenantListScreen
import com.drizzy.rentify.ui.theme.Tenant_home.TenantHomeScreen
import com.drizzy.rentify.ui.theme.Tenant_login.LoginScreen
import com.drizzy.rentify.ui.theme.Tenant_signup.SignupScreen
import com.drizzy.rentify.ui.theme.splash.SplashSreen


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(ROUTE_SPLASH) {
            SplashSreen(navController)
        }

        composable(ROUTE_TENANT_SIGNUP) {
            SignupScreen(navController)
        }

        composable(ROUTE_TENANT_LOGIN) {
            LoginScreen(navController)
        }

        composable("tenant_home/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            val tenantViewModel: TenantViewModel = viewModel()
            TenantHomeScreen(viewModel = tenantViewModel, userId = userId)
        }

        composable(ROUTE_ADMIN_HOME) {
            AdminHomeScreen(viewModel = viewModel(), navController = navController)
        }

        composable(ROUTE_ADD_APARTMENT) {
            val viewModel: ApartmentAddViewModel = viewModel()
            AddApartmentScreen(viewModel, navController)
        }

        composable(ROUTE_ADMIN_VIEW) {
            val viewModel: TenantListViewModel = viewModel()
            TenantListScreen(viewModel, navController)
        }
    }
}








