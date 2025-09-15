package com.me.nestednavigationbar.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.me.nestednavigationbar.data.local.PreferencesHelper

import com.me.nestednavigationbar.navigation.NavGraphs
import com.me.nestednavigationbar.navigation.Screen
import com.me.nestednavigationbar.presentation.screens.onboarding.OnboardingScreen
import com.me.nestednavigationbar.presentation.screens.splash.SplashScreen

fun NavGraphBuilder.onboardingNavGraph(
    navController: NavController,
    preferencesHelper: PreferencesHelper
) {
    navigation(
        startDestination = Screen.Splash.route,
        route = NavGraphs.ONBOARDING
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateNext = {
                    if (preferencesHelper.isFirstTimeLaunch()) {
                        navController.navigate(Screen.Onboarding.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    } else if (preferencesHelper.isUserLoggedIn()) {
                        navController.navigate(NavGraphs.HOME) {
                            popUpTo(NavGraphs.ONBOARDING) { inclusive = true }
                        }
                    } else {
                        navController.navigate(NavGraphs.AUTH) {
                            popUpTo(NavGraphs.ONBOARDING) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onSignInClick = {
                    navController.navigate(NavGraphs.AUTH) {
                        popUpTo(NavGraphs.ONBOARDING) { inclusive = true }
                    }
                },
                onSignUpClick = {
                    navController.navigate(Screen.SignUp.route) {
                        popUpTo(NavGraphs.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }
    }
}