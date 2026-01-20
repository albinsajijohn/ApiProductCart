package com.example.apiproductcart.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.apiproductcart.ui.screens.DetailScreen
import com.example.apiproductcart.ui.screens.HomeScreen
import com.example.apiproductcart.ui.screens.SplashScreen
import com.example.apiproductcart.viewmodel.ProductsVm

@Composable
fun AppNavGraph(viewModel: ProductsVm) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME_SCREEN) {
        composable (Routes.SPLASH_SCREEN){
            SplashScreen(navController)
        }
        composable (Routes.HOME_SCREEN){
            HomeScreen(viewModel,navController)
        }
        composable (Routes.DETAIL_SCREEN){
            DetailScreen(viewModel,navController)
        }
    }

}
