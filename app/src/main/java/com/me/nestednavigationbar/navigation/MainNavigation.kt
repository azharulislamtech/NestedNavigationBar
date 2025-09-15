package com.me.nestednavigationbar.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.me.nestednavigationbar.data.local.PreferencesHelper
import com.me.nestednavigationbar.presentation.components.BottomNavigationBar
import com.me.nestednavigationbar.presentation.navigation.authNavGraph
import com.me.nestednavigationbar.presentation.navigation.homeNavGraph
import com.me.nestednavigationbar.presentation.navigation.onboardingNavGraph


@Composable
fun MainNavigation(preferencesHelper: PreferencesHelper) {
    val navController = rememberNavController()
    var showBottomNav by remember { mutableStateOf(false) }

    // Observe navigation changes to show/hide bottom navigation
    navController.addOnDestinationChangedListener { _, destination, _ ->
        showBottomNav = when (destination.route) {
            Screen.Home.route,
            Screen.Sale.route,
            Screen.Buy.route,
            Screen.Customer.route,
            Screen.Report.route -> true
            else -> false
        }
    }

    // Determine start destination based on user state
    val startDestination = when {
        preferencesHelper.isFirstTimeLaunch() -> NavGraphs.ONBOARDING
        preferencesHelper.isUserLoggedIn() -> NavGraphs.HOME
        else -> NavGraphs.AUTH
    }

    Scaffold(
        bottomBar = {
            if (showBottomNav) {
                BottomNavigationBar(
                    navController = navController,
                    items = bottomNavItems
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(paddingValues)
        ) {
            // Onboarding Navigation Graph
            onboardingNavGraph(
                navController = navController,
                preferencesHelper = preferencesHelper
            )

            // Auth Navigation Graph
            authNavGraph(
                navController = navController,
                preferencesHelper = preferencesHelper
            )

            // Home Navigation Graph
            homeNavGraph(navController = navController)
        }
    }
}
