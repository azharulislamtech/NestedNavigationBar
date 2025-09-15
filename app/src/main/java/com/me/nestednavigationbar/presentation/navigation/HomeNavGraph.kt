package com.me.nestednavigationbar.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.me.nestednavigationbar.navigation.NavGraphs
import com.me.nestednavigationbar.navigation.Screen
import com.me.nestednavigationbar.presentation.screens.dashboard.BuyScreen
import com.me.nestednavigationbar.presentation.screens.dashboard.CustomerScreen
import com.me.nestednavigationbar.presentation.screens.dashboard.HomeScreen
import com.me.nestednavigationbar.presentation.screens.dashboard.ReportScreen
import com.me.nestednavigationbar.presentation.screens.dashboard.SaleScreen

fun NavGraphBuilder.homeNavGraph(navController: NavController) {
    navigation(
        startDestination = Screen.Home.route,
        route = NavGraphs.HOME
    ) {
        composable(Screen.Home.route) {
            HomeScreen()
        }

        composable(Screen.Sale.route) {
            SaleScreen()
        }

        composable(Screen.Buy.route) {
            BuyScreen()
        }

        composable(Screen.Customer.route) {
            CustomerScreen()
        }

        composable(Screen.Report.route) {
            ReportScreen()
        }
    }
}