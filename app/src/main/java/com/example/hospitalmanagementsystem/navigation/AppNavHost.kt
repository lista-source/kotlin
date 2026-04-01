package com.example.hospitalmanagementsystem.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.hospitalmanagementsystem.ui.theme.screens.register.RegisterScreen


@Composable
fun  AppNavHost(navController: NavHostController = rememberNavController(),
                startDestination: String = ROUTE_REGISTER){
    NavHost(navController =  navController, startDestination = startDestination){
        composable(ROUTE_REGISTER){RegisterScreen(navController)}
        composable(ROUTE_LOGIN){RegisterScreen(navController)}
    }
}